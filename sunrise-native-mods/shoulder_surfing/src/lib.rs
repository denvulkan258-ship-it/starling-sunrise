//! Shoulder Surfing para Sunrise (build 8eb271b3).
use mod_api::{
    CameraDistanceEvent, CameraPositionEvent, ClientHost, ClientPlayerLoggingOutEvent,
    ComputeCameraAnglesEvent, Hooks, InputKeyEvent, KeyAction, KeyRegistration, PlayerTurnEvent,
    RegistrationContext, Registrar, Text,
};
use std::sync::Mutex;

const ID: &str = "shoulder_surfing";
/// Deslocamento lateral e vertical, em blocos.
const SIDE: f64 = 0.65;
const UP: f64 = 0.10;
/// Distância a que a mira da câmara e a do personagem se cruzam.
const CONVERGE: f32 = 6.0;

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

struct State {
    on: bool,
    side: f64,
    freelook: bool,
    look_yaw: f32,
    look_pitch: f32,
    third: bool,
    saw: bool,
    mirrored: bool,
    distance: f32,
    body_yaw: f32,
}

impl Default for State {
    fn default() -> Self {
        Self {
            on: true,
            side: 1.0,
            freelook: false,
            look_yaw: 0.0,
            look_pitch: 0.0,
            third: false,
            saw: false,
            mirrored: false,
            distance: 3.0,
            body_yaw: 0.0,
        }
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
            KeyRegistration::new("toggle", "key.keyboard.b").label("key.shoulder_surfing.toggle"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("swap", "key.keyboard.n").label("key.shoulder_surfing.swap"),
        );
        let _ = r.register_key_mapping(
            KeyRegistration::new("freelook", "key.keyboard.left.alt")
                .label("key.shoulder_surfing.freelook"),
        );
    }

    fn input_key(&self, host: &mut dyn ClientHost, event: &mut InputKeyEvent<'_>) {
        if is_key(&*host, "freelook", event.key) {
            let playing = host.playing();
            let mut s = self.state();
            match event.action {
                KeyAction::Press => s.freelook = playing,
                KeyAction::Release => {
                    s.freelook = false;
                    s.look_yaw = 0.0;
                    s.look_pitch = 0.0;
                }
                KeyAction::Repeat => {}
                _ => {}
            }
            return;
        }
        if !matches!(event.action, KeyAction::Press) || !host.playing() {
            return;
        }
        if is_key(&*host, "toggle", event.key) {
            let on = {
                let mut s = self.state();
                s.on = !s.on;
                s.on
            };
            say(host, if on { "Câmara no ombro: ligada" } else { "Câmara no ombro: desligada" });
        } else if is_key(&*host, "swap", event.key) {
            let side = {
                let mut s = self.state();
                s.side = -s.side;
                s.side
            };
            say(host, if side > 0.0 { "Ombro direito" } else { "Ombro esquerdo" });
        }
    }

    fn player_turn(&self, _host: &dyn ClientHost, event: &mut PlayerTurnEvent) {
        let mut s = self.state();
        if !(s.on && s.third && s.freelook) {
            return;
        }
        s.look_yaw += (event.x * 0.15) as f32;
        s.look_pitch = (s.look_pitch + (event.y * 0.15) as f32).clamp(-90.0, 90.0);
        event.x = 0.0;
        event.y = 0.0;
    }

    fn compute_camera_angles(&self, _host: &dyn ClientHost, event: &mut ComputeCameraAnglesEvent) {
        let mut s = self.state();
        s.third = s.saw;
        s.saw = false;
        s.body_yaw = event.yaw;
        if !(s.on && s.third && !s.mirrored) {
            return;
        }
        // Roda ligeiramente a câmara para a mira coincidir a CONVERGE blocos.
        let correction = (SIDE as f32 / (s.distance + CONVERGE)).atan().to_degrees();
        event.yaw += s.look_yaw - correction * s.side as f32;
        event.pitch = (event.pitch + s.look_pitch).clamp(-90.0, 90.0);
    }

    fn camera_distance(&self, _host: &dyn ClientHost, event: &mut CameraDistanceEvent<'_>) {
        let mut s = self.state();
        s.saw = true;
        s.mirrored = event.mirrored;
        if s.on && !event.mirrored {
            event.distance *= 0.75;
        }
        s.distance = event.distance.max(0.0);
    }

    fn camera_position(&self, _host: &dyn ClientHost, event: &mut CameraPositionEvent<'_>) {
        let s = self.state();
        if !(s.on && s.saw && !s.mirrored) {
            return;
        }
        let yaw = f64::from(s.body_yaw + s.look_yaw).to_radians();
        let [x, y, z] = event.position.coordinates();
        let offset = SIDE * s.side;
        let _ = event.position.set([
            Some(x - yaw.cos() * offset),
            Some(y + UP),
            Some(z - yaw.sin() * offset),
        ]);
    }

    fn client_player_logging_out(&self, _host: &mut dyn ClientHost, _event: &mut ClientPlayerLoggingOutEvent) {
        let mut s = self.state();
        s.freelook = false;
        s.look_yaw = 0.0;
        s.look_pitch = 0.0;
    }
}
