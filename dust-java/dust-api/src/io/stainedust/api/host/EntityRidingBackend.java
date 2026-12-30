package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityRidingBackend (13 methods).
 */
public interface EntityRidingBackend {
    /** Side: both | Area: entity_riding | Rust: {@code fn entity_vehicle(&self, entity: EntityRef) -> Option<EntityRef>;} */
    Object entity_vehicle(Object... args);

    /** Side: both | Area: entity_riding | Rust: {@code fn entity_is_passenger(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_passenger(Object... args);

    /** Side: both | Area: entity_riding | Rust: {@code fn entity_root_vehicle(&self, entity: EntityRef) -> Option<EntityRef>;} */
    Object entity_root_vehicle(Object... args);

    /** Side: both | Area: entity_riding | Rust: {@code fn entity_visit_passengers( &self, entity: EntityRef, visit: &mut dyn FnMut(EntityRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object entity_visit_passengers(Object... args);

    /** Side: both | Area: entity_riding | Rust: {@code fn entity_is_vehicle(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_vehicle(Object... args);

    /** Side: both | Area: entity_riding | Rust: {@code fn entity_shows_vehicle_health(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_shows_vehicle_health(Object... args);

    /** Side: server | Area: entity_riding | Rust: {@code fn entity_visit_indirect_passengers( &self, entity: EntityRef, visit: &mut dyn FnMut(EntityRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object entity_visit_indirect_passengers(Object... args);

    /** Side: server | Area: entity_riding | Rust: {@code fn entity_controlling_passenger(&self, entity: EntityRef) -> Option<LivingRef>;} */
    Object entity_controlling_passenger(Object... args);

    /** Side: server | Area: entity_riding | Rust: {@code fn entity_is_passenger_of_same_vehicle( &self, entity: EntityRef, other: EntityRef, ) -> Option<bool>;} */
    Object entity_is_passenger_of_same_vehicle(Object... args);

    /** Side: server | Area: entity_riding | Rust: {@code fn entity_dismount_location( &self, vehicle: EntityRef, passenger: LivingRef, ) -> Option<[f64; 3]>; } /// The handles' writes of the `entity_riding` area, implemented by the game and reached through [`BackendMut`]. // hidden: a handle's backend, reached through `Backend`; mods call the handle, never this trait #[doc(hidden)] #[sunrise_mod_api_macros::host_area] pub trait EntityRidingBackendMut { /// Side: server. /// Attempts to board a vehicle through the shared server mount path, and names the cause of /// a refusal (`StartRidingRefusal`). /// /// Players, mobs and declared general entities can ride a mob, boat, minecart, declared /// general vehicle or generic seat (such as an armor stand or display). A general type with /// `NoSave` can ride but cannot carry a passenger, even when forced. A successful mob mount /// drops its lead as an item without a sound and emits `entity_unleash`; a refused mount /// leaves the lead alone. Mob capacity follows its species. Boats and minecarts keep their /// vehicle limits even when forced; other seats admit one passenger unless forced. /// Player boarding cooldown and the strider's /// eye-in-lava admission check are not represented by the game. /// A player vehicle is refused as `StartRidingRefusal::PlayerVehicle`, forced or not: /// vanilla's `Entity.startRiding` refuses a vehicle whose entity type is not saved with the /// level before it reads `force`, and the player type is one, as a player's save keeps no /// passengers. `entity_mount` fires only after every other check passed, and its cancel is /// `StartRidingRefusal::Canceled`. Only `entity_ride_player` seats a mob on a player. fn entity_start_riding( &mut self, entity: EntityRef, vehicle: EntityRef, force: bool, ) -> Result<(), StartRidingRefusal>;} */
    Object entity_dismount_location(Object... args);

    /** Side: server | Area: entity_riding | Rust: {@code fn entity_ride_player( &mut self, entity: EntityRef, player: EntityRef, force: bool, ) -> Result<(), RidePlayerRefusal>;} */
    Object entity_ride_player(Object... args);

    /** Side: server | Area: entity_riding | Rust: {@code fn entity_stop_riding(&mut self, entity: EntityRef) -> bool;} */
    Object entity_stop_riding(Object... args);

    /** Side: server | Area: entity_riding | Rust: {@code fn entity_eject_passengers(&mut self, entity: EntityRef) -> bool;} */
    Object entity_eject_passengers(Object... args);
}
