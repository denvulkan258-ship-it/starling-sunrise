//! Camera Overhaul para Sunrise (build 8eb271b3).
use mod_api::{
    ClientHost, ClientPlayerLoggingOutEvent, ClientTickPostEvent, ComputeCameraAnglesEvent, Hooks,
    InputKeyEvent, KeyAction, KeyRegistration, RegistrationContext, Registrar, RenderFramePreEvent,
    Text,
};
use std::sync::Mutex;

const ID: &str = "camera_overhaul";
/// 1.0 = intensidade normal. Sobe ou desce a gosto.
const STRENGTH: f32 = 1.0;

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
    last_pos: Option<[f64; 3]>,
    last_yaw: f32,
    last_vy: f32,
    /// alvo e valor atual: [inclinação vertical, inclinação lateral]
    target: [f32; 2],
    current: [f32; 2],
    landing: f32,
    idle: f32,
    clock: f32,
}

impl Default for State {
    fn default() -> Self {
        Self {
            on: true,
            last_pos: None,
            last_yaw: 0.0,
            last_vy: 0.0,
            target: [0.0; 2],
            current: [0.0; 2],
            landing: 0.0,
            idle: 0.0,
            clock: 0.0,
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
            KeyRegistration::new("toggle", "key.keyboard.h").label("key.camera_overhaul.toggle"),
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
        say(host, if on { "Camera Overhaul: ligado" } else { "Camera Overhaul: desligado" });
    }

    fn client_tick_post(&self, host: &mut dyn ClientHost, _event: &mut ClientTickPostEvent) {
        let Some(entity) = host.camera_entity() else {
            self.state().last_pos = None;
            return;
        };
        let (Some(pos), Some([yaw, _])) = (entity.position(&*host), entity.rotation(&*host)) else {
            return;
        };

        let mut s = self.state();
        let Some(last) = s.last_pos.replace(pos) else {
            s.last_yaw = yaw;
            return;
        };
        let mut v = [
            (pos[0] - last[0]) as f32,
            (pos[1] - last[1]) as f32,
            (pos[2] - last[2]) as f32,
        ];
        // Teleporte: ignora o salto de posição.
        if v.iter().any(|c| c.abs() > 8.0) {
            v = [0.0; 3];
        }
        let (sin, cos) = yaw.to_radians().sin_cos();
        let strafe = -cos * v[0] - sin * v[2];
        let forward = -sin * v[0] + cos * v[2];
        let turn = (yaw - s.last_yaw + 180.0).rem_euclid(360.0) - 180.0;
        s.last_yaw = yaw;

        let roll = (strafe * 12.0).clamp(-3.0, 3.0) + (turn * 0.12).clamp(-2.5, 2.5);
        let pitch = (-v[1] * 5.0).clamp(-3.0, 4.0) + (forward * 3.0).clamp(-0.8, 1.2);
        s.target = [pitch, roll];

        if s.last_vy < -0.35 && v[1] > -0.05 {
            s.landing = (-s.last_vy * 5.0).min(6.0);
        }
        s.last_vy = v[1];

        let still = v.iter().all(|c| c.abs() < 0.001) && turn.abs() < 0.05;
        s.idle = if still { s.idle + 0.05 } else { 0.0 };
    }

    fn render_frame_pre(&self, _host: &mut dyn ClientHost, event: &mut RenderFramePreEvent) {
        let dt = event.elapsed.as_secs_f32().min(0.1);
        let mut s = self.state();
        let k = 1.0 - (-dt * 7.0).exp();
        for i in 0..2 {
            s.current[i] += (s.target[i] - s.current[i]) * k;
        }
        s.landing *= (-dt * 6.0).exp();
        s.clock += dt;
    }

    fn compute_camera_angles(&self, _host: &dyn ClientHost, event: &mut ComputeCameraAnglesEvent) {
        let s = self.state();
        if !s.on {
            return;
        }
        // Balanço suave depois de 8 segundos parado.
        let sway = ((s.idle - 8.0) / 3.0).clamp(0.0, 1.0);
        event.yaw += (s.clock * 0.55).sin() * 0.45 * sway * STRENGTH;
        event.pitch += (s.current[0] + s.landing + (s.clock * 0.8).sin() * 0.35 * sway) * STRENGTH;
        event.roll += s.current[1] * STRENGTH;
    }

    fn client_player_logging_out(&self, _host: &mut dyn ClientHost, _event: &mut ClientPlayerLoggingOutEvent) {
        let on = self.state().on;
        *self.state() = State { on, ..State::default() };
    }
}
