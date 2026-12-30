package io.stainedust.api.host;

/**
 * Sunrise host area interface: ItemsBackendMut (14 methods).
 */
public interface ItemsBackendMut {
    /** Side: server | Area: items | Rust: {@code fn container_set_stack_limit( &mut self, at: BlockSide, limit: u32, tx: &TransactionContext, ) -> bool;} */
    Object container_set_stack_limit(Object... args);

    /** Side: server | Area: items | Rust: {@code fn item_stack_hurt_and_break( &mut self, stack: &ItemStack, level: LevelRef, amount: i32, player: Option<PlayerRef>, ) -> Result<Option<ItemStack>, StackWriteError>;} */
    Object item_stack_hurt_and_break(Object... args);

    /** Side: server | Area: items | Rust: {@code fn item_resource_enchant_randomly( &mut self, stack: &ItemStack, level: LevelRef, power: i32, pool: &Identifier, ) -> Result<Option<ItemStack>, StackWriteError>;} */
    Object item_resource_enchant_randomly(Object... args);

    /** Side: server | Area: items | Rust: {@code fn item_resource_durability_to_repair_from_xp(&mut self, stack: &ItemStack, points: i32) -> u32; /// Side: server. /// Puts up to `amount` of `resource` into slot `slot` of those `at`'s side reaches, as a hopper /// would (`canPlaceItem`, the slot's limit, the same item and components), in transaction /// `tx`; what didn't fit. fn container_insert( &mut self, at: BlockSide, slot: usize, resource: &ItemResource, amount: u32, tx: &TransactionContext, ) -> Result<Option<ItemStack>, StackWriteError>;} */
    Object item_resource_durability_to_repair_from_xp(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_extract( &mut self, at: BlockSide, slot: usize, max: u32, tx: &TransactionContext, ) -> Option<ItemStack>;} */
    Object container_extract(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_insert_kind( &mut self, at: BlockSide, resource: &ItemResource, amount: u64, tx: &TransactionContext, ) -> u64;} */
    Object container_insert_kind(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_extract_kind( &mut self, at: BlockSide, resource: &ItemResource, amount: u64, tx: &TransactionContext, ) -> u64;} */
    Object container_extract_kind(Object... args);

    /** Side: server | Area: items | Rust: {@code fn game_stack( &mut self, place: &ItemPlace, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), ) -> Option<()>;} */
    Object game_stack(Object... args);

    /** Side: server | Area: items | Rust: {@code fn game_edit_stack( &mut self, place: &ItemPlace, tx: &TransactionContext, edit: &mut dyn for<'a> FnMut(&mut ItemComponentEditor<'a>), ) -> Result<(), ItemPlaceEditError>;} */
    Object game_edit_stack(Object... args);

    /** Side: server | Area: items | Rust: {@code fn game_on_crafted_by( &mut self, place: &ItemPlace, tx: &TransactionContext, amount: i32, ) -> Result<(), CraftedByError>;} */
    Object game_on_crafted_by(Object... args);

    /** Side: server | Area: items | Rust: {@code fn game_insert( &mut self, place: &ItemPlace, resource: &ItemResource, amount: u32, tx: &TransactionContext, ) -> Result<u32, StackWriteError>;} */
    Object game_insert(Object... args);

    /** Side: server | Area: items | Rust: {@code fn game_extract( &mut self, place: &ItemPlace, resource: &ItemResource, amount: u32, tx: &TransactionContext, ) -> Result<u32, StackWriteError>;} */
    Object game_extract(Object... args);

    /** Side: server | Area: items | Rust: {@code fn drop_at(&mut self, pos: [i32; 3], stack: ItemStack) -> Result<(), StackWriteError>;} */
    Object drop_at(Object... args);

    /** Side: server | Area: items | Rust: {@code fn dispense_add_remainder( &mut self, dimension: &str, pos: [i32; 3], facing: Direction, remainder: ItemStack, ) -> Result<(), LevelWriteError>;} */
    Object dispense_add_remainder(Object... args);
}
