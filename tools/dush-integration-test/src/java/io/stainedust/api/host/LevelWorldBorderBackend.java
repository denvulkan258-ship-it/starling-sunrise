package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelWorldBorderBackend do Sunrise (espelho DUSH).
 * Side: server. The named level's world border as `[min_x, min_z, max_x, max_z]`, using the previous size while it moves. Reads a resident level without switching to it. `None` for a stale handle, a clo
 * Metodo: level_world_border  |  assinatura: fn level_world_border(&self, level: LevelRef) -> Option<[f64; 4]>; } /// The handles' writes of the `level_world_border` area, implemented by the game and reached through [`BackendMut`]. // hidden: a handle's backend, reached through `Backend`; mods call the handle, never this trait #[doc(hidden)] #[sunrise_mod_api_macros::host_area] pub trait LevelWorldBorderBackendMut { /// Side: server. /// Sets the named level's border center (`WorldBorder.setCenter`). Finite centers /// aren't subject to `/worldborder center`'s argument range: the extent itself clips /// its edges to the absolute bounds. Every successful write notifies the level's /// watchers and fires `world_border_center_changed`, including equal-value writes. /// A nested write skips callbacks for this hook already running on this thread. /// Returns `false` and logs the refusal for invalid geometry, a stale handle, /// a closed level or a client. fn level_set_world_border_center(&mut self, level: LevelRef, center: [f64; 2]) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelWorldBorderBackend extends Host {
    // level_world_border fn level_world_border(&self, level: LevelRef) -> Option<[f64; 4]>; } /// The handles' writes of the `level_world_border` area, implemented by the game and reached through [`BackendMut`]. // hidden: a handle's backend, reached through `Backend`; mods call the handle, never this trait #[doc(hidden)] #[sunrise_mod_api_macros::host_area] pub trait LevelWorldBorderBackendMut { /// Side: server. /// Sets the named level's border center (`WorldBorder.setCenter`). Finite centers /// aren't subject to `/worldborder center`'s argument range: the extent itself clips /// its edges to the absolute bounds. Every successful write notifies the level's /// watchers and fires `world_border_center_changed`, including equal-value writes. /// A nested write skips callbacks for this hook already running on this thread. /// Returns `false` and logs the refusal for invalid geometry, a stale handle, /// a closed level or a client. fn level_set_world_border_center(&mut self, level: LevelRef, center: [f64; 2]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}