//! Flashback Camera para Sunrise (build 8eb271b3).
use mod_api::{
    CameraPositionEvent, ClientHost, ClientLevelUnloadEvent, ClientPlayerLoggingOutEvent,
    ClientTickPostEvent, ComputeCameraAnglesEvent, ComputeFovEvent, Flow, GuiLayerPreEvent, Hooks,
    InputKeyEvent, KeyAction, KeyMappingPreEvent, KeyRegistration, MouseScrollingEvent,
    PlayerTurnEvent, RegistrationContext, Registrar, RenderFramePreEvent, RenderHandEvent, Text,
};
use std::sync::Mutex;

const ID: &str = "flashback_camera";

#[allow(unused_imports)]
use mod_api::prelude::*;

/// Verdadeiro se `key` é a tecla atualmente ligada ao atalho `name` deste mod.
fn is_key(host: &dyn ClientHost, name: &str, key: &str) -> bool {
    match host.mod_key_mapping(ID, name) {
        Ok(mapping) => mapping.binding(host).map(|(bound, _)| bound == key).unwrap_or(false),
        Err(_) => false,
    }
}

fn say(host: &mut dyn ClientHost, text: &str) {
    let _ = host.set_overlay_message(Text::literal(text), false);
}

fn view_rotation(host: &dyn ClientHost) -> Option<[f32; 2]> {
    host.camera_entity().and_then(|e| e.rotation(host))
}

#[derive(Clone, Copy)]
struct Shot {
    pos: [f64; 3],
    yaw: f32,
    pitch: f32,
    fov: f32,
}

struct State {
    on: bool,
    pos: [f64; 3],
    yaw: f32,
    pitch: f32,
    /// última posição e rotação desenhadas pelo jogo
    seen_pos: Option<[f64; 3]>,
    seen_rot: [f32; 2],
    /// frente, trás, esquerda, direita, subir, descer, rápido
    keys: [bool; 7],
    fov: f32,
    shots: Vec<Shot>,
    /// Some(tempo em segmentos) enquanto reproduz.
    playing: Option<f64>,
    seconds: f64,
}

impl Default for State {
    fn default() -> Self {
        Self {
            on: false,
            pos: [0.0; 3],
            yaw: 0.0,
            pitch: 0.0,
            seen_pos: None,
            seen_rot: [0.0; 2],
            keys: [false; 7],
            fov: 70.0,
            shots: Vec::new(),
            playing: None,
            seconds: 3.0,
        }
    }
}

impl State {
    fn takes_camera(&self) -> bool {
        self.on || self.playing.is_some()
    }
}

const MOVE_KEYS: [&str; 7] = [
    "key.forward", "key.back", "key.left", "key.right", "key.jump", "key.sneak", "key.sprint",
];

fn fly(s: &mut State, dt: f64) {
    let speed = if s.keys[6] { 30.0 } else { 10.0 } * dt;
    let axis = |a: bool, b: bool| f64::from(u8::from(a)) - f64::from(u8::from(b));
    let forward = axis(s.keys[0], s.keys[1]) * speed;
    let strafe = axis(s.keys[3], s.keys[2]) * speed;
    let up = axis(s.keys[4], s.keys[5]) * speed;
    let (sin, cos) = f64::from(s.yaw).to_radians().sin_cos();
    s.pos[0] += -sin * forward - cos * strafe;
    s.pos[2] += cos * forward - sin * strafe;
    s.pos[1] += up;
}

fn start_flying(s: &mut State) -> bool {
    let Some(pos) = s.seen_pos else { return false };
    s.pos = pos;
    s.yaw = s.seen_rot[0];
    s.pitch = s.seen_rot[1];
    s.keys = [false; 7];
    s.on = true;
    true
}

/// Devolve `true` quando a tecla deve ser retida (o personagem fica parado).
fn capture(s: &mut State, mapping: &str, pressed: bool) -> bool {
    if let Some(i) = MOVE_KEYS.iter().position(|k| *k == mapping) {
        s.keys[i] = pressed;
        return s.on && pressed;
    }
    s.on && pressed && matches!(mapping, "key.attack" | "key.use" | "key.drop" | "key.swapOffhand")
}

/// Curva Catmull-Rom: passa por todos os pontos sem cantos bruscos.
fn spline(p0: f64, p1: f64, p2: f64, p3: f64, t: f64) -> f64 {
    let t2 = t * t;
    let t3 = t2 * t;
    0.5 * (2.0 * p1
        + (p2 - p0) * t
        + (2.0 * p0 - 5.0 * p1 + 4.0 * p2 - p3) * t2
        + (3.0 * p1 - p0 - 3.0 * p2 + p3) * t3)
}

fn sample(shots: &[Shot], time: f64) -> Shot {
    let last = shots.len() - 1;
    let i = (time.floor() as usize).min(last - 1);
    let t = (time - i as f64).clamp(0.0, 1.0);
    let (a, b, c, d) = (
        shots[i.saturating_sub(1)],
        shots[i],
        shots[i + 1],
        shots[(i + 2).min(last)],
    );
    let mix = |f: fn(&Shot) -> f64| spline(f(&a), f(&b), f(&c), f(&d), t);
    Shot {
        pos: [mix(|s| s.pos[0]), mix(|s| s.pos[1]), mix(|s| s.pos[2])],
        yaw: mix(|s| f64::from(s.yaw)) as f32,
        pitch: (mix(|s| f64::from(s.pitch)) as f32).clamp(-90.0, 90.0),
        fov: (mix(|s| f64::from(s.fov)) as f32).clamp(5.0, 150.0),
    }
}

#[derive(Default)]
struct Mod {
    state: Mutex<State>,
}

impl Mod {
    fn state(&self) -> std::sync::MutexGuard<'_, State> {
        self.state.lock().unwrap_or_else(|e| e.into_inner())
    }
}

#[mod_api::sunrise_mod]
impl Hooks for Mod {
    fn register(&self, r: &mut dyn Registrar, _: &RegistrationContext) {
        let _ = r.register_key_mapping(
            KeyRegistration::new("editor", "key.keyboard.r").label("key.flashback_camera.editor"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("add", "key.keyboard.k").label("key.flashback_camera.add"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("play", "key.keyboard.y").label("key.flashback_camera.play"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("clear", "key.keyboard.delete").label("key.flashback_camera.clear"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("slower", "key.keyboard.left.bracket")
                .label("key.flashback_camera.slower"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("faster", "key.keyboard.right.bracket")
                .label("key.flashback_camera.faster"),
        );
    }

    fn input_key(&self, host: &mut dyn ClientHost, event: &mut InputKeyEvent<'_>) {
        if !matches!(event.action, KeyAction::Press) || !host.playing() {
            return;
        }
        let message = if is_key(&*host, "editor", event.key) {
            let mut s = self.state();
            if s.on {
                s.on = false;
                s.playing = None;
                "Editor: desligado".to_string()
            } else if start_flying(&mut s) {
                "Editor: K ponto, Y reproduzir, roda = zoom".to_string()
            } else {
                return;
            }
        } else if is_key(&*host, "add", event.key) {
            let mut s = self.state();
            if !s.on || s.playing.is_some() {
                return;
            }
            let shot = Shot { pos: s.pos, yaw: s.yaw, pitch: s.pitch, fov: s.fov };
            s.shots.push(shot);
            format!("Ponto {} adicionado", s.shots.len())
        } else if is_key(&*host, "play", event.key) {
            let mut s = self.state();
            if s.playing.take().is_some() {
                "Reprodução parada".to_string()
            } else if s.shots.len() < 2 {
                "São precisos pelo menos 2 pontos".to_string()
            } else {
                // Sem mensagem, para não aparecer na gravação.
                s.playing = Some(0.0);
                return;
            }
        } else if is_key(&*host, "clear", event.key) {
            let mut s = self.state();
            s.shots.clear();
            s.playing = None;
            "Pontos apagados".to_string()
        } else if is_key(&*host, "slower", event.key) {
            let mut s = self.state();
            s.seconds = (s.seconds + 0.5).min(30.0);
            format!("{:.1} s por trecho", s.seconds)
        } else if is_key(&*host, "faster", event.key) {
            let mut s = self.state();
            s.seconds = (s.seconds - 0.5).max(0.5);
            format!("{:.1} s por trecho", s.seconds)
        } else {
            return;
        };
        say(host, &message);
    }

    fn client_tick_post(&self, host: &mut dyn ClientHost, _event: &mut ClientTickPostEvent) {
        if !host.playing() {
            self.state().keys = [false; 7];
        }
    }

    fn render_frame_pre(&self, _host: &mut dyn ClientHost, event: &mut RenderFramePreEvent) {
        let dt = event.elapsed.as_secs_f64().min(0.1);
        let mut s = self.state();
        match s.playing {
            Some(time) if s.shots.len() >= 2 => {
                let next = time + dt / s.seconds;
                let end = (s.shots.len() - 1) as f64;
                s.playing = if next >= end { None } else { Some(next) };
                let shot = sample(&s.shots, next.min(end));
                s.pos = shot.pos;
                s.yaw = shot.yaw;
                s.pitch = shot.pitch;
                s.fov = shot.fov;
            }
            _ if s.on => fly(&mut s, dt),
            _ => {}
        }
    }

    fn compute_camera_angles(&self, _host: &dyn ClientHost, event: &mut ComputeCameraAnglesEvent) {
        let mut s = self.state();
        if s.takes_camera() {
            event.yaw = s.yaw;
            event.pitch = s.pitch;
        } else {
            s.seen_rot = [event.yaw, event.pitch];
        }
    }

    fn camera_position(&self, _host: &dyn ClientHost, event: &mut CameraPositionEvent<'_>) {
        let mut s = self.state();
        if s.takes_camera() {
            let [x, y, z] = s.pos;
            let _ = event.position.set([Some(x), Some(y), Some(z)]);
        } else {
            s.seen_pos = Some(event.position.coordinates());
        }
    }

    fn compute_fov(&self, _host: &dyn ClientHost, event: &mut ComputeFovEvent) {
        let s = self.state();
        if s.takes_camera() {
            event.degrees = s.fov;
        }
    }

    fn mouse_scrolling(&self, _host: &mut dyn ClientHost, event: &mut MouseScrollingEvent) -> Flow {
        let mut s = self.state();
        if !s.on {
            return Flow::Continue;
        }
        s.fov = (s.fov - event.scroll[1] as f32 * 3.0).clamp(5.0, 150.0);
        Flow::Cancel
    }

    /// Esconde o HUD durante a reprodução, para gravar o ecrã limpo.
    fn gui_layer_pre(&self, _host: &dyn ClientHost, _event: &mut GuiLayerPreEvent<'_>) -> Flow {
        if self.state().playing.is_some() { Flow::Cancel } else { Flow::Continue }
    }

    fn player_turn(&self, _host: &dyn ClientHost, event: &mut PlayerTurnEvent) {
        let mut s = self.state();
        if !s.on {
            return;
        }
        s.yaw += (event.x * 0.15) as f32;
        s.pitch = (s.pitch + (event.y * 0.15) as f32).clamp(-90.0, 90.0);
        event.x = 0.0;
        event.y = 0.0;
    }

    fn key_mapping_pre(&self, _host: &mut dyn ClientHost, event: &mut KeyMappingPreEvent<'_>) -> Flow {
        if capture(&mut self.state(), event.mapping, event.pressed) {
            Flow::Cancel
        } else {
            Flow::Continue
        }
    }

    fn render_hand(&self, _host: &dyn ClientHost, _event: &mut RenderHandEvent<'_, '_>) -> Flow {
        if self.state().takes_camera() { Flow::Cancel } else { Flow::Continue }
    }

    fn client_level_unload(&self, _host: &mut dyn ClientHost, _event: &mut ClientLevelUnloadEvent<'_>) {
        *self.state() = State::default();
    }

    fn client_player_logging_out(&self, _host: &mut dyn ClientHost, _event: &mut ClientPlayerLoggingOutEvent) {
        *self.state() = State::default();
    }
}
