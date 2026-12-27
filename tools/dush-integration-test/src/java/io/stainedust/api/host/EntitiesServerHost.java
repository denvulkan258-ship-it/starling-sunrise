package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntitiesServerHost do Sunrise (espelho DUSH).
 * Side: server. Narrows `entity` to an [`ExperienceOrbRef`] across the active and parked server levels. Returns `Ok(None)` when the handle is stale, removed, held out, or names a non-orb entity; returns
 * Metodo: experience_orb  |  assinatura: fn experience_orb(&self, entity: EntityRef) -> Result<Option<ExperienceOrbRef>, LevelReadError>; } /// The handles' reads of the `entities` area, implemented by the game and reached through [`Backend`]. // hidden: a handle's backend, reached through `Backend`; mods call the handle, never this trait #[doc(hidden)] #[sunrise_mod_api_macros::host_area] pub trait EntitiesBackend { /// Side: server. /// The orb's signed points value (`ExperienceOrb.getValue()`, `DATA_VALUE` int). /// Works across active and parked server levels. Returns /// `Err(LevelReadError::Stale)` for a stale, removed, or held-out orb, and /// `Err(LevelReadError::Unavailable)` on a client or outside the world phase. fn experience_orb_value(&self, orb: ExperienceOrbRef) -> Result<i32, LevelReadError>;
 */
@SideAnnotation(Side.SERVER)
public interface EntitiesServerHost extends Host {
    // experience_orb fn experience_orb(&self, entity: EntityRef) -> Result<Option<ExperienceOrbRef>, LevelReadError>; } /// The handles' reads of the `entities` area, implemented by the game and reached through [`Backend`]. // hidden: a handle's backend, reached through `Backend`; mods call the handle, never this trait #[doc(hidden)] #[sunrise_mod_api_macros::host_area] pub trait EntitiesBackend { /// Side: server. /// The orb's signed points value (`ExperienceOrb.getValue()`, `DATA_VALUE` int). /// Works across active and parked server levels. Returns /// `Err(LevelReadError::Stale)` for a stale, removed, or held-out orb, and /// `Err(LevelReadError::Unavailable)` on a client or outside the world phase. fn experience_orb_value(&self, orb: ExperienceOrbRef) -> Result<i32, LevelReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}