//! Better Third Person para Sunrise (build 8eb271b3).
use mod_api::{
    CameraDistanceEvent, ClientHost, ClientPlayerLoggingOutEvent, ClientTickPreEvent,
    ComputeCameraAnglesEvent, Flow, Hooks, InputKeyEvent, KeyAction, KeyMappingPreEvent,
    KeyRegistration, PlayerTurnEvent, RegistrationContext, Registrar, Text,
};
use std::sync::Mutex;

const ID: &str = "better_third_person";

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

fn is_airborne(host: &dyn ClientHost) -> bool {
    let Some(e) = host.camera_entity() else { return false };
    let (Some(a), Some(b)) = (e.position(host), e.previous_position(host)) else { return false };
    (a[1] - b[1]).abs() > 0.05 || (a[0] - b[0]).hypot(a[2] - b[2]) > 0.4
}

#[derive(Default)]
struct State {
    on: bool,
    /// Terceira pessoa no último quadro (só então `camera_distance` é chamado).
    third: bool,
    saw_distance: bool,
    yaw: f32,
    pitch: f32,
    /// frente, trás, esquerda, direita
    moving: [bool; 4],
    attack: bool,
    using: bool,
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
            KeyRegistration::new("toggle", "key.keyboard.v").label("key.better_third_person.toggle"),
        );
    }

    fn input_key(&self, host: &mut dyn ClientHost, event: &mut InputKeyEvent<'_>) {
        if !matches!(event.action, KeyAction::Press) || !host.playing() {
            return;
        }
        if !is_key(&*host, "toggle", event.key) {
            return;
        }
        let rot = view_rotation(&*host);
        let on = {
            let mut s = self.state();
            s.on = !s.on;
            if let Some([yaw, pitch]) = rot {
                s.yaw = yaw;
                s.pitch = pitch;
            }
            s.on
        };
        say(host, if on { "Câmara livre: ligada (usa F5)" } else { "Câmara livre: desligada" });
    }

    fn player_turn(&self, _host: &dyn ClientHost, event: &mut PlayerTurnEvent) {
        let mut s = self.state();
        if !(s.on && s.third) {
            return;
        }
        s.yaw += (event.x * 0.15) as f32;
        s.pitch = (s.pitch + (event.y * 0.15) as f32).clamp(-90.0, 90.0);
        event.x = 0.0;
        event.y = 0.0;
    }

    fn compute_camera_angles(&self, _host: &dyn ClientHost, event: &mut ComputeCameraAnglesEvent) {
        let mut s = self.state();
        s.third = s.saw_distance;
        s.saw_distance = false;
        if s.on && s.third {
            event.yaw = s.yaw;
            event.pitch = s.pitch;
        } else {
            s.yaw = event.yaw;
            s.pitch = event.pitch;
        }
    }

    fn camera_distance(&self, _host: &dyn ClientHost, _event: &mut CameraDistanceEvent<'_>) {
        self.state().saw_distance = true;
    }

    fn key_mapping_pre(&self, host: &mut dyn ClientHost, event: &mut KeyMappingPreEvent<'_>) -> Flow {
        let aim = {
            let mut s = self.state();
            match event.mapping {
                "key.forward" => s.moving[0] = event.pressed,
                "key.back" => s.moving[1] = event.pressed,
                "key.left" => s.moving[2] = event.pressed,
                "key.right" => s.moving[3] = event.pressed,
                "key.attack" => s.attack = event.pressed,
                "key.use" => s.using = event.pressed,
                _ => {}
            }
            let click = event.pressed && matches!(event.mapping, "key.attack" | "key.use");
            if s.on && s.third && click { Some((s.yaw, s.pitch)) } else { None }
        };
        // Ao clicar, o personagem vira logo para onde a câmara aponta.
        if let Some((yaw, pitch)) = aim {
            let _ = host.set_local_rotation(yaw, pitch);
        }
        Flow::Continue
    }

    fn client_tick_pre(&self, host: &mut dyn ClientHost, _event: &mut ClientTickPreEvent) {
        if !host.playing() {
            let mut s = self.state();
            s.moving = [false; 4];
            s.attack = false;
            s.using = false;
            return;
        }
        let gliding = is_airborne(&*host);
        let (yaw, pitch, instant) = {
            let s = self.state();
            let act = s.attack || s.using;
            let walk = s.moving.iter().any(|m| *m);
            if !(s.on && s.third && (act || walk || gliding)) {
                return;
            }
            (s.yaw, s.pitch, act || gliding)
        };
        let Some([player_yaw, _]) = view_rotation(&*host) else { return };
        let mut delta = (yaw - player_yaw + 180.0).rem_euclid(360.0) - 180.0;
        if !instant {
            delta = delta.clamp(-45.0, 45.0);
        }
        let _ = host.set_local_rotation(player_yaw + delta, pitch);
    }

    fn client_player_logging_out(&self, _host: &mut dyn ClientHost, _event: &mut ClientPlayerLoggingOutEvent) {
        *self.state() = State::default();
    }
}
