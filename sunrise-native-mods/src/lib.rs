//! Do a Barrel Roll para Sunrise (build 8eb271b3).
use mod_api::{
    CameraDistanceEvent, CameraPositionEvent, ClientHost, ClientPlayerLoggingOutEvent, ClientTickPostEvent, ComputeCameraAnglesEvent, Flow,
    Hooks, InputKeyEvent, KeyAction, KeyMappingPreEvent, KeyRegistration, PlayerTurnEvent,
    RegistrationContext, Registrar, RenderFramePreEvent, Text,
};
use std::sync::Mutex;

const ID: &str = "barrel_roll";
/// Graus por segundo ao manter A ou D.
const ROLL_SPEED: f32 = 140.0;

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
    gliding: bool,
    left: bool,
    right: bool,
    roll: f32,
    bank: f32,
    bank_target: f32,
    turned: f32,
    third: bool,
    mirrored: bool,
    distance: f32,
    pitch: f32,
    /// olhos baixos = corpo na horizontal (voo ou nado)
    low: bool,
}

impl Default for State {
    fn default() -> Self {
        Self {
            on: true,
            gliding: false,
            left: false,
            right: false,
            roll: 0.0,
            bank: 0.0,
            bank_target: 0.0,
            turned: 0.0,
            third: false,
            mirrored: false,
            distance: 0.0,
            pitch: 0.0,
            low: false,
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
            KeyRegistration::new("toggle", "key.keyboard.j").label("key.barrel_roll.toggle"),
        );
    }

    fn input_key(&self, host: &mut dyn ClientHost, event: &mut InputKeyEvent<'_>) {
        if !matches!(event.action, KeyAction::Press) || !host.playing() {
            return;
        }
        if !is_key(&*host, "toggle", event.key) {
            return;
        }
        let on = {
            let mut s = self.state();
            s.on = !s.on;
            s.on
        };
        say(host, if on { "Barrel Roll: ligado" } else { "Barrel Roll: desligado" });
    }

    fn key_mapping_pre(&self, _host: &mut dyn ClientHost, event: &mut KeyMappingPreEvent<'_>) -> Flow {
        let mut s = self.state();
        match event.mapping {
            "key.left" => s.left = event.pressed,
            "key.right" => s.right = event.pressed,
            _ => {}
        }
        Flow::Continue
    }

    fn client_tick_post(&self, host: &mut dyn ClientHost, _event: &mut ClientTickPostEvent) {
        let speed = host
            .camera_entity()
            .and_then(|e| {
                let a = e.position(&*host)?;
                let b = e.previous_position(&*host)?;
                Some((a[0] - b[0]).hypot(a[2] - b[2]).hypot(a[1] - b[1]))
            })
            .unwrap_or(0.0);
        let playing = host.playing();
        let mut s = self.state();
        let gliding = s.low && (s.gliding || speed > 0.35);
        s.gliding = gliding;
        if !playing {
            s.left = false;
            s.right = false;
        }
        s.bank_target = if gliding { (s.turned * 4.0).clamp(-45.0, 45.0) } else { 0.0 };
        s.turned = 0.0;
    }

    fn player_turn(&self, _host: &dyn ClientHost, event: &mut PlayerTurnEvent) {
        let mut s = self.state();
        if !(s.on && s.gliding) {
            return;
        }
        // Com as asas inclinadas, o rato move-se relativamente ao avião.
        let (sin, cos) = f64::from(s.roll).to_radians().sin_cos();
        let (x, y) = (event.x, event.y);
        event.x = x * cos - y * sin;
        event.y = x * sin + y * cos;
        s.turned += (event.x * 0.15) as f32;
    }

    fn render_frame_pre(&self, _host: &mut dyn ClientHost, event: &mut RenderFramePreEvent) {
        let dt = event.elapsed.as_secs_f32().min(0.1);
        let mut s = self.state();
        if s.gliding {
            let dir = f32::from(u8::from(s.right)) - f32::from(u8::from(s.left));
            s.roll = (s.roll + dir * ROLL_SPEED * dt + 180.0).rem_euclid(360.0) - 180.0;
        } else {
            s.roll *= (-dt * 6.0).exp();
        }
        s.bank += (s.bank_target - s.bank) * (1.0 - (-dt * 5.0).exp());
    }

    fn compute_camera_angles(&self, _host: &dyn ClientHost, event: &mut ComputeCameraAnglesEvent) {
        let mut s = self.state();
        s.third = false;
        s.pitch = event.pitch;
        if s.on {
            event.roll += s.roll + s.bank;
        }
    }

    fn camera_distance(&self, _host: &dyn ClientHost, event: &mut CameraDistanceEvent<'_>) {
        let mut s = self.state();
        s.third = true;
        s.mirrored = event.mirrored;
        s.distance = event.distance;
    }

    fn camera_position(&self, host: &dyn ClientHost, event: &mut CameraPositionEvent<'_>) {
        let feet = host.camera_entity().and_then(|e| e.position_at(host, event.partial));
        let Some(feet) = feet else { return };
        let mut eye = event.position.coordinates()[1];
        let mut s = self.state();
        if s.third {
            // Em 3.ª pessoa, desfaz o recuo da câmara para achar os olhos.
            let back = f64::from(s.distance) * f64::from(s.pitch).to_radians().sin();
            eye += if s.mirrored { back } else { -back };
        }
        s.low = eye - feet[1] < 0.8;
    }

    fn client_player_logging_out(&self, _host: &mut dyn ClientHost, _event: &mut ClientPlayerLoggingOutEvent) {
        let on = self.state().on;
        *self.state() = State { on, ..State::default() };
    }
}
