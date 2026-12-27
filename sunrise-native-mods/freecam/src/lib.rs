//! Freecam para Sunrise (build 8eb271b3).
use mod_api::{
    CameraPositionEvent, ClientHost, ClientLevelUnloadEvent, ClientPlayerLoggingOutEvent,
    ClientTickPostEvent, ComputeCameraAnglesEvent, Flow, Hooks, InputKeyEvent, KeyAction,
    KeyMappingPreEvent, KeyRegistration, PlayerTurnEvent, RegistrationContext, Registrar,
    RenderFramePreEvent, RenderHandEvent, Text,
};
use std::sync::Mutex;

const ID: &str = "freecam";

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

#[derive(Default)]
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
    tripods: Vec<([f64; 3], f32, f32)>,
    selected: usize,
}

impl State {
    fn takes_camera(&self) -> bool {
        self.on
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
            KeyRegistration::new("toggle", "key.keyboard.z").label("key.freecam.toggle"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("save", "key.keyboard.u").label("key.freecam.save"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("next", "key.keyboard.i").label("key.freecam.next"),
        );
    }

    fn input_key(&self, host: &mut dyn ClientHost, event: &mut InputKeyEvent<'_>) {
        if !matches!(event.action, KeyAction::Press) || !host.playing() {
            return;
        }
        let message = if is_key(&*host, "toggle", event.key) {
            let mut s = self.state();
            if s.on {
                s.on = false;
                "Freecam: desligada".to_string()
            } else if start_flying(&mut s) {
                "Freecam: ligada (F5 para ver o personagem)".to_string()
            } else {
                return;
            }
        } else if is_key(&*host, "save", event.key) {
            let mut s = self.state();
            if !s.on {
                return;
            }
            let shot = (s.pos, s.yaw, s.pitch);
            s.tripods.push(shot);
            format!("Tripé {} guardado", s.tripods.len())
        } else if is_key(&*host, "next", event.key) {
            let mut s = self.state();
            if !s.on || s.tripods.is_empty() {
                return;
            }
            s.selected = (s.selected + 1) % s.tripods.len();
            let (pos, yaw, pitch) = s.tripods[s.selected];
            s.pos = pos;
            s.yaw = yaw;
            s.pitch = pitch;
            format!("Tripé {}", s.selected + 1)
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
        if s.on {
            fly(&mut s, dt);
        }
    }

    fn compute_camera_angles(&self, _host: &dyn ClientHost, event: &mut ComputeCameraAnglesEvent) {
        let mut s = self.state();
        if s.on {
            event.yaw = s.yaw;
            event.pitch = s.pitch;
        } else {
            s.seen_rot = [event.yaw, event.pitch];
        }
    }

    fn camera_position(&self, _host: &dyn ClientHost, event: &mut CameraPositionEvent<'_>) {
        let mut s = self.state();
        if s.on {
            let [x, y, z] = s.pos;
            let _ = event.position.set([Some(x), Some(y), Some(z)]);
        } else {
            s.seen_pos = Some(event.position.coordinates());
        }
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
