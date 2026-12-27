//! Oritech slice 1's game glue: the two machines' Parts, their declarations, the
//! saved state, the right-click, the adjacent energy move and the `/oritech`
//! command bodies.
//!
//! Every rule lives in [`crate::runtime`] (the retired bundle's `runtime.rs`,
//! byte-identical); this module reads the game, calls it and writes the result
//! back. Its tests pin what it *declares* (the containers and the two buffers),
//! that the state it writes reads back, and the exact lines the readout prints,
//! so the retired in-game assertions still match.
use std::sync::Mutex;
use std::sync::atomic::{AtomicU64, Ordering};

use mod_api::{
    BlockUpdateFlags, Component, ComponentId, Compound, Direction, ENERGY, FLUIDS, Flow,
    FluidResource, FluidStack, Host, HostBlockStates, HostSide, HostTransaction, Identifier,
    Ingredient, InteractionResult, ItemPlace, ItemResource, ItemStack, LevelRef, MobCategory,
    ModContainer, ModEnergyBuffer, ModFluidTanks, RightClickBlockEvent, ServerHost, Tag, Text,
    UseOnEvent, fluid_util, move_energy,
};

use crate::runtime::{
    ADDON_BLOCKS, ADDON_MODE, ASSEMBLER_CAPACITY, ASSEMBLER_CORE_OFFSETS,
    ASSEMBLER_ENERGY_PER_TICK, ASSEMBLER_INPUTS, ASSEMBLER_MAX_INSERT, ASSEMBLER_SLOTS,
    ATOMIC_ACTIVE_CHARGE, ATOMIC_CORE_OFFSETS, ATOMIC_INPUTS, ATOMIC_MAX_INSERT, ATOMIC_SLOTS,
    Addons, Assembler, AssemblerRecipe, AtomicForge, AtomicForgeRecipe, Burst, CENTRIFUGE_CAPACITY,
    CENTRIFUGE_CORE_OFFSET, CENTRIFUGE_ENERGY_PER_TICK, CENTRIFUGE_MAX_INSERT, CENTRIFUGE_SLOTS,
    CENTRIFUGE_TANK, COMBI_ADDON, COOLER_CAPACITY, COOLER_CORE_OFFSET, COOLER_ENERGY_PER_TICK,
    COOLER_MAX_INSERT, COOLER_TANK, CORE_OFFSET, CROP_FILTER_ADDON, Centrifuge, CentrifugeInstall,
    CentrifugeRecipe, CombiBase, Cooler, CoolerRecipe, DEEP_DRILL_CAPACITY,
    DEEP_DRILL_CORE_OFFSETS, DEEP_DRILL_ENERGY_PER_STEP, DEEP_DRILL_MAX_INSERT, DEEP_DRILL_SLOTS,
    DEEP_DRILL_STEPS_PER_ORE, DeepDrill, DeepDrillRecipe, DesignatorAction, EnergyTarget,
    FLUID_ADDON, FOUNDRY_CAPACITY, FOUNDRY_CORE_OFFSETS, FOUNDRY_ENERGY_PER_TICK, FOUNDRY_INPUTS,
    FOUNDRY_MAX_INSERT, FOUNDRY_SLOTS, FURNACE_CAPACITY, FURNACE_ENERGY_PER_TICK,
    FURNACE_MAX_INSERT, FURNACE_SPEED, FluidInput, Foundry, FoundryRecipe, Furnace,
    GENERATOR_CAPACITY, GENERATOR_MAX_EXTRACT, GRINDER_CAPACITY, GRINDER_CORE_OFFSETS,
    GRINDER_ENERGY_PER_TICK, GRINDER_MAX_INSERT, GRINDER_OUTPUTS, GRINDER_SLOTS, Generator,
    Grinder, GrinderInstall, GrinderRecipe, HUNTER_ADDON, LASER_ARM_CAPACITY,
    LASER_ARM_CORE_OFFSET, LASER_ARM_MAX_INSERT, LASER_ARM_RANGE, LASER_ARM_SLOTS, LAVA_CAPACITY,
    LAVA_CORE_OFFSET, LAVA_ENERGY_PER_TICK, LAVA_MAX_EXTRACT, LAVA_TANK, LaserFeed, LavaGenRecipe,
    LavaGenerator, MACHINE_ENERGY_PER_TICK, PULVERIZER_CAPACITY, PULVERIZER_MAX_INSERT, Pulverizer,
    PulverizerRecipe, QUARRY_ADDON, REDSTONE_ADDON, REFINERY_CAPACITY, REFINERY_CORE_OFFSETS,
    REFINERY_ENERGY_PER_TICK, REFINERY_MAX_INSERT, REFINERY_MODULE_CORE_OFFSETS, REFINERY_SLOTS,
    REFINERY_TANK_CAPACITIES, RecipeResult, Refinery, RefineryRecipe, SILK_ADDON, ShrunkAddonData,
    SmeltingRecipe, Step, TankAfter, Work, YIELD_ADDON, addon_names, addon_settings, addon_slots,
    after_consuming, after_draining, atomic_forge_charge, can_output, centrifuge_can_run_where,
    centrifuge_install_where, centrifuge_output_fits, clamp_energy, cooler_output_fits,
    core_quality, craft_plan, designator_click, efficiency_multiplier, energy_usage,
    first_node_in_column, generator_burn_ticks, generator_output, grinder_install,
    grinder_output_fits, insert_slot, is_fuel, laser_accelerated, laser_area_offsets,
    laser_counters, laser_crop_skips, laser_drop_enchant, laser_energize_due, laser_firing_energy,
    laser_hunter_damage_due, laser_hunter_damage_tick, laser_hunter_range, laser_in_range,
    laser_minable, laser_mining_step, laser_redstone_disables, laser_scan_distance, laser_transfer,
    lava_output_targets, output_fits, processing_ticks, redstone_disables, refinery_add_outputs,
    refinery_can_output, refinery_item_multiplier, refinery_outputs, speed_multiplier,
    tank_matches_where,
};

use crate::json::Value;

/// The furnace block and item (`BlockContent.POWERED_FURNACE_BLOCK`).
pub(crate) const FURNACE: &str = "oritech:powered_furnace_block";
/// The Industrial Chiller (`BlockContent.COOLER_BLOCK`) — slice 3.
pub(crate) const COOLER: &str = "oritech:cooler_block";
/// The tank-only fluids this package declares (0.2.20): the jar's `snow` and
/// `sheolfire` inputs. Paths only — the registrar prefixes the namespace.
#[allow(
    dead_code,
    reason = "the registrar takes paths; the tests pin the full ids"
)]
pub(crate) const STILL_STEAM: &str = "oritech:still_steam";
#[allow(
    dead_code,
    reason = "the registrar takes paths; the tests pin the full ids"
)]
pub(crate) const STILL_SHEOL_FIRE: &str = "oritech:still_sheol_fire";

/// The fluid paths `Hooks::register` declares for this package, as the paths
/// `declare_fluid` takes.
pub(crate) fn declared_fluids() -> &'static [&'static str] {
    // All seventeen of the jar's `still_*` fluids (`FluidContent`): the two
    // the cooler/lavagen consume (0.2.20) and the fifteen the refinery makes.
    &[
        "still_biofuel",
        "still_diesel",
        "still_fuel",
        "still_heavy_oil",
        "still_mineral_slurry",
        "still_molten_adamant",
        "still_molten_biosteel",
        "still_molten_duratium",
        "still_molten_energite",
        "still_molten_fluxite",
        "still_naphtha",
        "still_oil",
        "still_sheol_fire",
        "still_silicon_wash",
        "still_steam",
        "still_strange_matter",
        "still_sulfuric_acid",
    ]
}
/// The Lava Generator (`BlockContent.LAVA_GENERATOR_BLOCK`) — slice 4.
pub(crate) const LAVA: &str = "oritech:lava_generator_block";
/// The Assembler (`BlockContent.ASSEMBLER_BLOCK`) — slice 8.
pub(crate) const ASSEMBLER: &str = "oritech:assembler_block";
/// The Centrifuge (`BlockContent.CENTRIFUGE_BLOCK`) — slice 9.
pub(crate) const CENTRIFUGE: &str = "oritech:centrifuge_block";
/// The Foundry (`BlockContent.FOUNDRY_BLOCK`) — slice 10.
pub(crate) const FOUNDRY: &str = "oritech:foundry_block";
/// The Fragment Forge (`BlockContent.FRAGMENT_FORGE_BLOCK`), the jar's "grinder"
/// — slice 11. The jar's block id is `fragment_forge_block`; `oritech:grinder`
/// is its *recipe type*, not a block.
pub(crate) const GRINDER: &str = "oritech:fragment_forge_block";
/// The recipe type the jar's `data/oritech/recipe/assembler/*.json` names.
pub(crate) const ASSEMBLER_RECIPE: &str = "oritech:assembler";
/// The recipe type the jar's `data/oritech/recipe/foundry/**` files name.
pub(crate) const FOUNDRY_RECIPE: &str = "oritech:foundry";
/// The recipe type the jar's `data/oritech/recipe/centrifuge/**` item files name.
pub(crate) const CENTRIFUGE_RECIPE: &str = "oritech:centrifuge";
/// The recipe type its `fluid/**` files name; it runs only with the Fluid Addon.
pub(crate) const CENTRIFUGE_FLUID_RECIPE: &str = "oritech:centrifuge_fluid";
/// The recipe type the jar's `data/oritech/recipe/grinder/**` files name.
pub(crate) const GRINDER_RECIPE: &str = "oritech:grinder";
/// The vanilla recipe table the furnace reads (upstream's
/// `RecipeType.SMELTING`); nothing is registered, the game already has it.
pub(crate) const SMELTING_RECIPE: &str = "minecraft:smelting";

/// The generator block and item (`BlockContent.BASIC_GENERATOR_BLOCK`).
pub(crate) const GENERATOR: &str = "oritech:basic_generator_block";
/// The pulverizer block and item (`BlockContent.PULVERIZER_BLOCK`).
pub(crate) const PULVERIZER: &str = "oritech:pulverizer_block";
/// The recipe type the jar's `data/oritech/recipe/pulverizer/*.json` names.
pub(crate) const PULVERIZER_RECIPE: &str = "oritech:pulverizer";
/// The recipe type the jar's `data/oritech/recipe/cooler/*.json` names.
pub(crate) const COOLER_RECIPE: &str = "oritech:cooler";
/// The recipe type the jar's `data/oritech/recipe/lavagen/*.json` names.
pub(crate) const LAVA_RECIPE: &str = "oritech:lava_generator";

/// The block entity type names, in this mod's namespace; the block ids are the
/// types' own `.blocks(…)` lists.
pub(crate) const GENERATOR_TYPE: &str = "basic_generator";
pub(crate) const PULVERIZER_TYPE: &str = "pulverizer";
pub(crate) const FURNACE_TYPE: &str = "powered_furnace";
pub(crate) const COOLER_TYPE: &str = "cooler";
pub(crate) const LAVA_TYPE: &str = "lava_generator";
pub(crate) const ASSEMBLER_TYPE: &str = "assembler";
pub(crate) const CENTRIFUGE_TYPE: &str = "centrifuge";
pub(crate) const FOUNDRY_TYPE: &str = "foundry";
/// `BlockEntitiesContent.FRAGMENT_FORGE_ENTITY` (the block entity type, not the block).
pub(crate) const GRINDER_TYPE: &str = "fragment_forge";
/// The Atomic Forge (`BlockContent.ATOMIC_FORGE_BLOCK`) — slice 12. Its
/// `hasEnoughEnergy()` needs a *full* recipe-sized buffer before a craft runs.
pub(crate) const ATOMIC: &str = "oritech:atomic_forge_block";
/// The recipe type the jar's `data/oritech/recipe/atomicforge/**` files name.
pub(crate) const ATOMIC_RECIPE: &str = "oritech:atomic_forge";
/// `BlockEntitiesContent.ATOMIC_FORGE_ENTITY` (the block entity type).
pub(crate) const ATOMIC_TYPE: &str = "atomic_forge";
/// The Refinery (`BlockContent.REFINERY_BLOCK`) — slice 13. Its two chamber
/// modules (`BlockContent.REFINERY_MODULE_BLOCK`) are plain blocks here: the
/// refinery derives their assembly from their cores each tick.
pub(crate) const REFINERY: &str = "oritech:refinery_block";
/// The Refinery Chamber Module block.
pub(crate) const REFINERY_MODULE: &str = "oritech:refinery_module_block";
/// The recipe type the jar's `data/oritech/recipe/refinery/**` files name.
pub(crate) const REFINERY_RECIPE: &str = "oritech:refinery";
/// `BlockEntitiesContent.REFINERY_ENTITY` (the block entity type).
pub(crate) const REFINERY_TYPE: &str = "refinery";
/// The Deep Drill (`BlockContent.DEEP_DRILL_BLOCK`, jar lang "Bedrock
/// Extractor") — slice 15. Its input is the world below it, not a slot.
pub(crate) const DEEP_DRILL: &str = "oritech:deep_drill_block";
/// The recipe type the jar's `data/oritech/recipe/deepdrill/*.json` files name.
pub(crate) const DEEP_DRILL_RECIPE: &str = "oritech:deep_drill";
/// `BlockEntitiesContent.DEEP_DRILL_ENTITY` (the block entity type).
pub(crate) const DEEP_DRILL_TYPE: &str = "deep_drill";
/// The Enderic Laser arm (`BlockContent.LASER_ARM_BLOCK`) — slice 16. Its
/// firing cost is the config's `energyPerTick`, and it feeds the Deep Drill
/// (and the Atomic Forge) past their insert limits.
pub(crate) const LASER_ARM: &str = "oritech:laser_arm_block";
/// `BlockEntitiesContent.LASER_ARM_ENTITY` (the block entity type).
pub(crate) const LASER_ARM_TYPE: &str = "laser_arm";
/// The Target Designator (`ItemContent.TARGET_DESIGNATOR`, stacks to 1) —
/// slice 17. Its jar lang id is `item.oritech.target_designator`.
pub(crate) const TARGET_DESIGNATOR: &str = "oritech:target_designator";
/// `ComponentContent.TARGET_POSITION` (`ComponentContent.java:23-24`): the
/// BlockPos the designator stores on its own stack, registered by
/// `Hooks::component_types` in `lib.rs`.
pub(crate) const TARGET_POSITION: &str = "oritech:target_position";
/// `ComponentContent.ADDON_DATA` (`ComponentContent.java:29-33`): the spliced
/// tally a combi stack carries, registered by `Hooks::component_types`.
pub(crate) const ADDON_DATA: &str = "oritech:addon_data";
/// The combi block entity type (`BlockEntitiesContent.COMBI_ADDON_ENTITY`):
/// it stores the shrunk tally and never ticks.
pub(crate) const COMBI_TYPE: &str = "combi_addon";

/// The refinery's four tanks from its saved `fluids` list: entry `i` is tank
/// `i`, clamped to that tank's capacity, `None` when empty or absent. This is
/// the shape `native_fluids.rs` reads and writes, so a pipe's insert into
/// tank 0 and this tick's output writes land in the same list.
pub(crate) fn tanks_state(nbt: &Compound) -> [Option<(String, i32)>; 4] {
    let entries: &[Tag] = match nbt.get(&"fluids".into()) {
        Some(Tag::List(entries)) => entries,
        _ => &[],
    };
    std::array::from_fn(|index| {
        let Tag::Compound(entry) = entries.get(index)? else {
            return None;
        };
        let fluid = match entry.get(&"Fluid".into()) {
            Some(Tag::String(fluid)) if fluid.to_string_lossy() != "minecraft:empty" => {
                fluid.to_string_lossy()
            }
            _ => return None,
        };
        let amount = match entry.get(&"Amount".into()) {
            Some(Tag::Int(amount)) => *amount,
            _ => 0,
        }
        .clamp(0, REFINERY_TANK_CAPACITIES[index]);
        (amount > 0).then_some((fluid, amount))
    })
}

/// Write the refinery's four tanks back in the game's shape, keeping every
/// tank's numbered entry (an empty tank as `minecraft:empty` with 0).
pub(crate) fn store_tanks(nbt: &mut Compound, tanks: &[Option<(String, i32)>; 4]) {
    let entries = tanks
        .iter()
        .enumerate()
        .map(|(index, tank)| {
            let (fluid, amount) = match tank {
                Some((fluid, amount)) if *amount > 0 => (
                    fluid.as_str(),
                    (*amount).clamp(0, REFINERY_TANK_CAPACITIES[index]),
                ),
                _ => ("minecraft:empty", 0),
            };
            Tag::compound([
                ("Fluid", Tag::String(fluid.into())),
                ("Amount", Tag::Int(amount)),
            ])
        })
        .collect();
    nbt.insert("fluids".into(), Tag::List(entries));
}

/// Upstream slot order: the generator's fuel, the pulverizer's input and its
/// two outputs, the furnace's input and its one output, the cooler's one output
/// (`InventorySlotAssignment`).
const FUEL_SLOT: usize = 0;
const INPUT_SLOT: usize = 0;
const OUTPUT_ONE: usize = 1;
const OUTPUT_TWO: usize = 2;
/// The cooler's `InventorySlotAssignment(0, 0, 0, 1)` counts its slots from 0:
/// one output and no input, so its result slot is the first one.
const COOLER_OUTPUT: usize = 0;
/// The assembler's `InventorySlotAssignment(0, 4, 4, 1)`: slots 0–3 are inputs,
/// slot 4 is the one output.
const ASSEMBLER_OUTPUT: usize = ASSEMBLER_INPUTS;
/// The centrifuge's `InventorySlotAssignment(0, 1, 1, 2)`: slot 0 in, slots 1–2 out.
const CENTRIFUGE_OUTPUT: usize = 1;
/// The foundry's `InventorySlotAssignment(0, 2, 2, 1)`: slots 0–1 in, slot 2 out.
const FOUNDRY_OUTPUT: usize = FOUNDRY_INPUTS;
/// The Fragment Forge's `InventorySlotAssignment(0, 1, 1, 3)`: one input at 0,
/// three outputs at 1, 2 and 3.
const GRINDER_OUTPUT: usize = 1;
/// The Atomic Forge's `InventorySlotAssignment(0, 3, 3, 1)`: slots 0–2 are inputs,
/// slot 3 is the one output.
const ATOMIC_OUTPUT: usize = ATOMIC_INPUTS;
const GENERATOR_SLOTS: usize = 1;
const PULVERIZER_SLOTS: usize = 3;
const FURNACE_SLOTS: usize = 2;
const COOLER_SLOTS: usize = 1;

/// Saved keys: the API 142 buffer's own `energy`, upstream's machine progress,
/// the generator's `storedBurn`, the recipe an operation belongs to, and the
/// multiblock facts upstream keeps in `connectedCores` / `coreQuality` plus the
/// assembled flag (`machine_assembled` upstream, which is a blockstate there).
const KEY_ENERGY: &str = "energy";
const KEY_PROGRESS: &str = "oritech.machine_progress";
const KEY_STORED_BURN: &str = "storedBurn";
const KEY_RECIPE: &str = "oritech.machine_recipe";
const KEY_ASSEMBLED: &str = "oritech.multiblock.assembled";
const KEY_CORES: &str = "connectedCores";
const KEY_QUALITY: &str = "coreQuality";
/// `UpgradableMachineBlockEntity.remainingBurstTicks`, a sync field upstream and
/// a saved int here so a reload does not lose a charged burst.
const KEY_BURST: &str = "oritech.addon_burst";
/// `MachineBlockEntity.disabledViaRedstone`'s own key (`saveAdditional`'s
/// `nbt.putBoolean("oritech.redstone", …)`); a vanilla boolean is a `Byte`.
const KEY_REDSTONE: &str = "oritech.redstone";
/// The laser arm's aim (`LaserArmBlockEntity.saveAdditional`'s
/// `target_position` long upstream; a three-int list here, the port's saved
/// shape for a position).
const KEY_TARGET: &str = "target_position";
/// The laser arm's break progress (`getBlockBreakProgress` upstream, a
/// transient field there; saved here so a reload does not lose a half-mined
/// block — deviation recorded in notes.md slice 18).
const KEY_MINING_PROGRESS: &str = "blockBreakProgress";
/// The laser arm's quarry queue (`LaserArmBlockEntity`'s `pendingPositions`
/// long array, `:579-610`): saved here as a flat int list, three per cell,
/// the port's saved shape for a position list as for `KEY_TARGET`.
const KEY_PENDING: &str = "pendingPositions";
/// Whether the arm's queue for its current aim was built (upstream's
/// `pendingArea != null`; see [`LaserArmSaved::area_built`]).
const KEY_AREA_BUILT: &str = "areaBuilt";

/// The flat int list a saved queue reads back from.
fn read_pending(nbt: &Compound) -> Vec<[i32; 3]> {
    let Some(Tag::List(entries)) = nbt.get(&KEY_PENDING.into()) else {
        return Vec::new();
    };
    let mut cells = Vec::new();
    let mut cell = [0; 3];
    for (index, entry) in entries.iter().enumerate() {
        match entry {
            Tag::Int(value) => cell[index % 3] = *value,
            _ => return Vec::new(),
        }
        if index % 3 == 2 {
            cells.push(cell);
        }
    }
    cells
}

/// The saved shape of a quarry queue (see [`read_pending`]).
fn pending_tag(cells: &[[i32; 3]]) -> Tag {
    Tag::List(
        cells
            .iter()
            .flat_map(|cell| cell.iter().map(|value| Tag::Int(*value)))
            .collect(),
    )
}

/// Write the queue and its built marker into a merge patch.
fn write_area_patch(patch: &mut Compound, saved: &LaserArmSaved) {
    patch.insert(KEY_PENDING.into(), pending_tag(&saved.pending_area));
    write_bool(patch, KEY_AREA_BUILT, saved.area_built);
}

/// Rebuild the parsed recipe cache this often (ticks); a `/reload` lands within
/// two seconds, and the pure parser cost is paid once.
const RECIPE_CACHE_TICKS: u64 = 40;

// ---------------------------------------------------------------------------
// Saved-compound reads and writes
// ---------------------------------------------------------------------------

/// A saved int, 0 when absent or of another type.
fn read_int(nbt: &Compound, key: &str) -> i32 {
    match nbt.get(&key.into()) {
        Some(Tag::Int(value)) => *value,
        _ => 0,
    }
}

fn write_int(nbt: &mut Compound, key: &str, value: i32) {
    nbt.insert(key.into(), Tag::Int(value));
}

/// A saved string, empty when absent or of another type.
fn read_string(nbt: &Compound, key: &str) -> String {
    match nbt.get(&key.into()) {
        Some(Tag::String(value)) => value.to_string_lossy(),
        _ => String::new(),
    }
}

fn write_string(nbt: &mut Compound, key: &str, value: &str) {
    nbt.insert(key.into(), Tag::String(value.into()));
}

/// A saved boolean: vanilla's `putBoolean` writes a `Byte` of 0 or 1.
fn read_bool(nbt: &Compound, key: &str) -> bool {
    matches!(nbt.get(&key.into()), Some(Tag::Byte(value)) if *value != 0)
}

fn write_bool(nbt: &mut Compound, key: &str, value: bool) {
    nbt.insert(key.into(), Tag::Byte(if value { 1 } else { 0 }));
}

// ---------------------------------------------------------------------------
// The world reads
// ---------------------------------------------------------------------------

/// The block at `pos` in `level`, as its id: the retired bundle's
/// `game.res.facts().get(state).name`.
fn block_at(host: &mut dyn Host, level: LevelRef, pos: [i32; 3]) -> Option<String> {
    level.block(host, pos)?.id(host).map(str::to_owned)
}

/// The level the server ticks now, for a block-entity tick that is not told its
/// level: a tick always runs in the level in place.
pub(crate) fn in_place_level(host: &mut dyn Host) -> Option<LevelRef> {
    host.level(host.dimension())
}

/// `BlockPos.offset(offset)`.
fn offset_pos(pos: [i32; 3], offset: [i32; 3]) -> [i32; 3] {
    [pos[0] + offset[0], pos[1] + offset[1], pos[2] + offset[2]]
}

/// The engine's fuel value (`minecraft:cooking_fuel.burn_time`), 0 if none.
fn burn_time(host: &mut dyn Host, stack: &ItemStack) -> u32 {
    host.item_burn_time(stack.item()).unwrap_or(0).max(0) as u32
}

/// `ItemInfo::max_stack`, 64 when unknown (vanilla's default).
fn max_stack(host: &dyn Host, item: &str) -> i32 {
    Identifier::parse(item)
        .ok()
        .and_then(|id| host.item_key(&id))
        .and_then(|key| host.max_stack_size(key))
        .map_or(64, |size| i32::try_from(size).unwrap_or(64))
}

/// `ItemStack.shrink(1)` with the crafting remainder: one item is consumed and a
/// remainder (a lava bucket's bucket) takes the last item's place.
fn consume(host: &mut dyn Host, stack: &ItemStack) -> Option<ItemStack> {
    stack
        .clone()
        .shrink(1)
        .or_else(|| host.item_crafting_remainder(stack))
}

// ---------------------------------------------------------------------------
// Declarations (the retired `block_entity_container` / `block_entity_energy`)
// ---------------------------------------------------------------------------

/// The generator's fuel slot, or the pulverizer's input and two outputs:
/// upstream's `InventorySlotAssignment(0, 1, 1, 0)` / `(0, 1, 1, 2)`. A
/// declaration keyed by the block, not a hook's shared output, so a foreign
/// block's container cannot be touched.
pub(crate) fn container(block: &str) -> Option<ModContainer> {
    let (slots, inputs, outputs) = match block {
        GENERATOR => (GENERATOR_SLOTS, vec![FUEL_SLOT], vec![]),
        PULVERIZER => (
            PULVERIZER_SLOTS,
            vec![INPUT_SLOT],
            vec![OUTPUT_ONE, OUTPUT_TWO],
        ),
        // `InventorySlotAssignment(0, 1, 1, 1)`: one input, one output.
        FURNACE => (FURNACE_SLOTS, vec![INPUT_SLOT], vec![OUTPUT_ONE]),
        // `InventorySlotAssignment(0, 0, 0, 1)`: no input, one output — the
        // chiller's input is the fluid tank below, not a slot.
        COOLER => (COOLER_SLOTS, vec![], vec![COOLER_OUTPUT]),
        // `InventorySlotAssignment(0, 4, 4, 1)`: four inputs, one output.
        ASSEMBLER => (
            ASSEMBLER_SLOTS,
            (0..ASSEMBLER_INPUTS).collect(),
            vec![ASSEMBLER_OUTPUT],
        ),
        // `InventorySlotAssignment(0, 1, 1, 2)`: one input, two outputs.
        CENTRIFUGE => (
            CENTRIFUGE_SLOTS,
            vec![INPUT_SLOT],
            vec![CENTRIFUGE_OUTPUT, CENTRIFUGE_OUTPUT + 1],
        ),
        // `InventorySlotAssignment(0, 2, 2, 1)`: two inputs, one output.
        FOUNDRY => (
            FOUNDRY_SLOTS,
            (0..FOUNDRY_INPUTS).collect(),
            vec![FOUNDRY_OUTPUT],
        ),
        // `InventorySlotAssignment(0, 1, 1, 3)`: one input, three outputs.
        GRINDER => (
            GRINDER_SLOTS,
            vec![INPUT_SLOT],
            vec![GRINDER_OUTPUT, GRINDER_OUTPUT + 1, GRINDER_OUTPUT + 2],
        ),
        // `InventorySlotAssignment(0, 3, 3, 1)`: three inputs, one output.
        ATOMIC => (
            ATOMIC_SLOTS,
            (0..ATOMIC_INPUTS).collect(),
            vec![ATOMIC_OUTPUT],
        ),
        // `InventorySlotAssignment(0, 1, 1, 1)`: one input, one output.
        REFINERY => (REFINERY_SLOTS, vec![INPUT_SLOT], vec![OUTPUT_ONE]),
        // `DeepDrillEntity.createInventoryStorage` (`new SimpleInventoryStorage(1, …)`):
        // one slot, the output only — the node block below is the input.
        DEEP_DRILL => (DEEP_DRILL_SLOTS, vec![], vec![0]),
        // `LaserArmBlockEntity.inventory` (`new SimpleInventoryStorage(3, …)`):
        // three slots holding what the arm mines; this slice's mined-block
        // behaviour is not ported, so no slot takes an insert on a click.
        LASER_ARM => (LASER_ARM_SLOTS, vec![], vec![0, 1, 2]),
        _ => return None,
    };
    Some(ModContainer {
        insert_rules: Vec::new(),
        slots,
        faces: std::array::from_fn(|_| (0..slots).collect()),
        inputs,
        outputs,
        menu: None,
    })
}

/// The FE buffers: the generator's `BasicMachineConfig(50_000, 0, 256, 32)`,
/// the pulverizer's `(25_000, 256, 0, 32)`, the furnace's
/// `FurnaceConfig(10_000, 256, —, 32)`, the cooler's
/// `BasicMachineConfig(50_000, 256, 0, 32)`, the lava generator's
/// `(100_000, 0, 512, 64)` and the assembler's `(50_000, 1024, 0, 128)`.
pub(crate) fn battery(block: &str) -> Option<ModEnergyBuffer> {
    let (capacity, max_insert, max_extract) = match block {
        GENERATOR => (GENERATOR_CAPACITY, 0, GENERATOR_MAX_EXTRACT),
        PULVERIZER => (PULVERIZER_CAPACITY, PULVERIZER_MAX_INSERT, 0),
        FURNACE => (FURNACE_CAPACITY, FURNACE_MAX_INSERT, 0),
        COOLER => (COOLER_CAPACITY, COOLER_MAX_INSERT, 0),
        LAVA => (LAVA_CAPACITY, 0, LAVA_MAX_EXTRACT),
        ASSEMBLER => (ASSEMBLER_CAPACITY, ASSEMBLER_MAX_INSERT, 0),
        CENTRIFUGE => (CENTRIFUGE_CAPACITY, CENTRIFUGE_MAX_INSERT, 0),
        FOUNDRY => (FOUNDRY_CAPACITY, FOUNDRY_MAX_INSERT, 0),
        // `fragmentForgeData`: 50,000 / 2,048 (`256 * 8`) / 0.
        GRINDER => (GRINDER_CAPACITY, GRINDER_MAX_INSERT, 0),
        // `atomicForgeData`: 1,024 default / 0 insert / 0 extract. Upstream
        // resizes the storage to `energyPerTick × time` while a recipe is loaded
        // (the wafer's 1,024 × 5 = 5,120); the SDK declaration is static, so the
        // package declares that active capacity. The 1,024 default is kept as a
        // constant and tested — a 5,119 prime must not fire the wafer.
        ATOMIC => (ATOMIC_ACTIVE_CHARGE, ATOMIC_MAX_INSERT, 0),
        // `refineryData`: 50,000 / 512 (`64 * 8`) / 0.
        REFINERY => (REFINERY_CAPACITY, REFINERY_MAX_INSERT, 0),
        // `DeepDrillConfig` + `getMaxRfInput()`: 20,000 capacity, 0 insert (the
        // laser arm feeds it past the limit), 0 extract.
        DEEP_DRILL => (DEEP_DRILL_CAPACITY, DEEP_DRILL_MAX_INSERT, 0),
        // `LaserArmConfig`: 20,000 capacity, 1,024 (`128 * 8`) insert, 0
        // extract (`DynamicEnergyStorage(capacity, insertRate, 0, …)`,
        // `LaserArmBlockEntity.java:90`).
        LASER_ARM => (LASER_ARM_CAPACITY, LASER_ARM_MAX_INSERT, 0),
        _ => return None,
    };
    Some(ModEnergyBuffer {
        capacity,
        max_insert,
        max_extract,
        insert_faces: [max_insert > 0; 6],
        extract_faces: [max_extract > 0; 6],
    })
}

/// The capacity of the one tank a block declares, in millibuckets. For the
/// refinery this is its *input* tank (tank 0, the one `/oritech fluid` fills).
pub(crate) fn tank_capacity(block: &str) -> Option<i32> {
    match block {
        COOLER => Some(COOLER_TANK),
        LAVA => Some(LAVA_TANK),
        CENTRIFUGE => Some(CENTRIFUGE_TANK),
        REFINERY => Some(REFINERY_TANK_CAPACITIES[0]),
        _ => None,
    }
}

/// The fluid tanks a block declares through `Registrar::block_fluids`: the
/// chiller's and the lava generator's one four-bucket tank, and the centrifuge's
/// eight-bucket one — reachable from every face, fillable and not drainable
/// (upstream's `SimpleFluidStorage` the machine only takes from). The amount lives
/// in the entity's saved `fluids` list, in the shape the game reads (`Fluid` +
/// `Amount`, millibuckets).
pub(crate) fn fluids(block: &str) -> Option<ModFluidTanks> {
    // The refinery is the port's first machine with an output side: tank 0 is
    // filled from outside, tanks 1..3 (its own output and the two module
    // nodes) are drainable by pipes and filled only by the machine itself.
    if block == REFINERY {
        let all: Vec<usize> = (0..REFINERY_TANK_CAPACITIES.len()).collect();
        let mut tanks = ModFluidTanks::default();
        tanks.tanks = REFINERY_TANK_CAPACITIES.to_vec();
        tanks.faces = std::array::from_fn(|_| all.clone());
        tanks.inputs = vec![0];
        tanks.outputs = vec![1, 2, 3];
        return Some(tanks);
    }
    let capacity = tank_capacity(block)?;
    let all = vec![0usize];
    // `ModFluidTanks` is `#[non_exhaustive]`: it is built from its default and
    // filled in, the way `rangedpumps` declares its tank.
    let mut tanks = ModFluidTanks::default();
    tanks.tanks = vec![capacity];
    tanks.faces = [
        all.clone(),
        all.clone(),
        all.clone(),
        all.clone(),
        all.clone(),
        all,
    ];
    tanks.inputs = vec![0];
    tanks.outputs = Vec::new();
    Some(tanks)
}

// ---------------------------------------------------------------------------
// The machine addon system (slice 5)
// ---------------------------------------------------------------------------

/// The most addon slots any delivered machine has (the assembler's three; the
/// lava generator has two).
const MAX_ADDON_SLOTS: usize = 3;

/// The addon block ids at a machine's own `getAddonSlots`, in slot order.
/// Upstream keeps the connected list in the block entity and fills it on a
/// click or an addon's placement; this port reads the world each tick, so an
/// addon that is broken stops applying at the next tick without a click. The
/// offsets are world offsets, not rotated by a facing this port does not model
/// (PLAN-slice5.md, deviation 1).
fn connected_addons(
    host: &mut dyn Host,
    level: LevelRef,
    block: &str,
    pos: [i32; 3],
) -> [Option<&'static str>; MAX_ADDON_SLOTS] {
    let mut found = [None; MAX_ADDON_SLOTS];
    for (slot, offset) in addon_slots(block).iter().take(MAX_ADDON_SLOTS).enumerate() {
        let Some(id) = block_at(host, level, offset_pos(pos, *offset)) else {
            continue;
        };
        found[slot] = ADDON_BLOCKS.iter().find(|addon| **addon == id).copied();
    }
    found
}

/// The block ids this machine gathered, packed for [`Addons::gather`].
fn addon_ids(found: &[Option<&'static str>]) -> [&'static str; MAX_ADDON_SLOTS] {
    let mut ids = [""; MAX_ADDON_SLOTS];
    for (slot, id) in found.iter().flatten().enumerate() {
        ids[slot] = id;
    }
    ids
}

/// How many Hunter Addons the arm's slots hold (`hunterAddons`,
/// `LaserArmBlockEntity.java:488-489`): each one widens the scan
/// (`hunterRange`, `:323-327`).
/// How many of one addon block the arm's slots hold (the counters upstream
/// gathers in `getAdditionalStatFromAddon`, `LaserArmBlockEntity.java:486-495`).
fn addon_count(found: &[Option<&'static str>], block: &str) -> i32 {
    found
        .iter()
        .filter(|candidate| **candidate == Some(block))
        .count()
        .try_into()
        .unwrap_or(i32::MAX)
}

fn hunter_addons(found: &[Option<&'static str>]) -> i32 {
    addon_count(found, HUNTER_ADDON)
}

/// `MachineAddonController.gatherAddonStats` over the blocks in the slots.
fn gathered(found: &[Option<&'static str>]) -> Addons {
    let ids = addon_ids(found);
    let connected = found.iter().flatten().count();
    Addons::gather(&ids[..connected], ADDON_MODE)
}

/// What a readout prints about a machine's addons: their names, the burst
/// counter against the addons' own maximum, and — only while a Control Unit
/// Addon is connected — the saved redstone gate.
pub(crate) struct AddonView {
    pub(crate) names: String,
    pub(crate) burst: i32,
    pub(crate) burst_max: i32,
    pub(crate) redstone: Option<bool>,
}

impl AddonView {
    /// A machine with no addon at all: what every line printed before this slice.
    
#[cfg(test)]
    pub(crate) fn none() -> Self {
        Self {
            names: addon_names(&[]),
            burst: 0,
            burst_max: 0,
            redstone: None,
        }
    }

    /// The view for one machine's connected blocks, saved counter and redstone
    /// flag. The gate is printed only when a Control Unit Addon is connected: a
    /// machine without one has no redstone state to report.
    pub(crate) fn of(
        found: &[Option<&'static str>],
        burst: Burst,
        max: i32,
        disabled: bool,
    ) -> Self {
        let ids = addon_ids(found);
        let connected = found.iter().flatten().count();
        Self {
            names: addon_names(&ids[..connected]),
            burst: burst.remaining,
            burst_max: max,
            redstone: found.contains(&Some(REDSTONE_ADDON)).then_some(disabled),
        }
    }

    /// The laser arm's view. Upstream also gates the arm on a direct neighbour
    /// signal at its own position (`LaserArmBlock.neighborChanged`), so the
    /// field shows whenever the arm is disabled or a Control Unit Addon is
    /// connected — the speed-addon-with-direct-signal case included.
    pub(crate) fn of_laser(found: &[Option<&'static str>], disabled: bool) -> Self {
        let ids = addon_ids(found);
        let connected = found.iter().flatten().count();
        Self {
            names: addon_names(&ids[..connected]),
            burst: 0,
            burst_max: 0,
            redstone: (disabled || found.contains(&Some(REDSTONE_ADDON))).then_some(disabled),
        }
    }

    /// The field every machine line carries: `addons speed+capacitor`, plus
    /// `burst <n>/<max>` only when a burst addon sets a maximum, plus
    /// `redstone <enabled|disabled>` only while a control unit is connected.
    fn text(&self) -> String {
        let mut text = if self.burst_max > 0 {
            format!(
                "addons {} burst {}/{}",
                self.names, self.burst, self.burst_max
            )
        } else {
            format!("addons {}", self.names)
        };
        if let Some(disabled) = self.redstone {
            text.push_str(if disabled {
                " redstone disabled"
            } else {
                " redstone enabled"
            });
        }
        text
    }
}

/// The burst counter saved in a machine's compound.
pub(crate) fn burst_state(nbt: &Compound) -> Burst {
    Burst {
        remaining: read_int(nbt, KEY_BURST),
    }
}

/// Write the burst counter back.
fn store_burst(nbt: &mut Compound, burst: Burst) {
    write_int(nbt, KEY_BURST, burst.remaining);
}

/// `MachineBlockEntity.disabledViaRedstone`, as it was last saved.
pub(crate) fn redstone_state(nbt: &Compound) -> bool {
    read_bool(nbt, KEY_REDSTONE)
}

/// Write the redstone flag back, under upstream's own key.
fn store_redstone(nbt: &mut Compound, disabled: bool) {
    write_bool(nbt, KEY_REDSTONE, disabled);
}

/// The redstone gate of one tick. `RedstoneAddonBlock.neighborChanged` reads
/// `world.hasNeighborSignal(pos)` at the addon's own position and pushes the
/// answer to its controller; this port reads the same signal from the machine's
/// addon slot every tick (the scan above), so a signal that goes away releases
/// the machine at the next tick instead of waiting for another neighbour change.
/// The flag is saved (upstream's `oritech.redstone`, and the readout prints it),
/// so a machine that is not ticking still says what it was.
///
/// Answers whether the machine is disabled now, and whether the saved flag moved
/// (a moved flag is a payload write even when the machine does nothing).
fn redstone_gate(
    host: &mut dyn Host,
    level: LevelRef,
    block: &str,
    pos: [i32; 3],
    nbt: &mut Compound,
) -> (bool, bool) {
    let mut connected = false;
    let mut powered = false;
    for offset in addon_slots(block).iter().take(MAX_ADDON_SLOTS) {
        let at = offset_pos(pos, *offset);
        if block_at(host, level, at).as_deref() != Some(REDSTONE_ADDON) {
            continue;
        }
        connected = true;
        powered |= level.has_neighbor_signal(host, at);
    }
    let disabled = redstone_disables(connected, powered);
    let moved = redstone_state(nbt) != disabled;
    if moved {
        store_redstone(nbt, disabled);
    }
    (disabled, moved)
}

// ---------------------------------------------------------------------------
// Saved state
// ---------------------------------------------------------------------------

/// The generator saved in a block entity's compound; a fresh one is empty.
pub(crate) fn generator_state(nbt: &Compound) -> Generator {
    Generator {
        energy: clamp_energy(read_int(nbt, KEY_ENERGY), GENERATOR_CAPACITY),
        progress: read_int(nbt, KEY_PROGRESS).max(0),
        max_burn: read_int(nbt, KEY_STORED_BURN).max(0),
    }
}

/// Write the generator's tick result back.
pub(crate) fn store_generator(nbt: &mut Compound, state: &Generator) {
    write_int(nbt, KEY_ENERGY, state.energy);
    write_int(nbt, KEY_PROGRESS, state.progress);
    write_int(nbt, KEY_STORED_BURN, state.max_burn);
}

/// The pulverizer saved in a block entity's compound; a fresh one is empty. The
/// capacity is the machine's own plus its addons' (`energyBonusCapacity`).
pub(crate) fn pulverizer_state(nbt: &Compound, capacity: i32) -> Pulverizer {
    Pulverizer {
        energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
        progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
        recipe: read_string(nbt, KEY_RECIPE),
    }
}

/// Write the pulverizer's tick result back.
pub(crate) fn store_pulverizer(nbt: &mut Compound, state: &Pulverizer) {
    write_int(nbt, KEY_ENERGY, state.energy);
    write_int(nbt, KEY_PROGRESS, state.progress as i32);
    write_string(nbt, KEY_RECIPE, &state.recipe);
}

/// A float saved the way a vanilla compound saves one (`Float` holds its bits).
fn read_float(nbt: &Compound, key: &str) -> f32 {
    match nbt.get(&key.into()) {
        Some(Tag::Float(bits)) => f32::from_bits(*bits),
        _ => 0.0,
    }
}

fn write_float(nbt: &mut Compound, key: &str, value: f32) {
    nbt.insert(key.into(), Tag::Float(value.to_bits()));
}

/// The multiblock facts upstream keeps on the block (`MultiblockMachine`'s
/// `machine_assembled` state) and on the cores: their offsets
/// (`connectedCores`) and their average tier (`coreQuality`).
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct Assembly {
    /// `MultiblockMachine.ASSEMBLED` — a blockstate upstream, saved here.
    pub(crate) assembled: bool,
    /// The connected cores' offsets from the controller (`connectedCores`): the
    /// furnace's, chiller's and lava generator's one, the assembler's three.
    pub(crate) cores: Vec<[i32; 3]>,
    /// `coreQuality`: the average of the connected cores' tiers.
    pub(crate) quality: f32,
}

/// The Powered Furnace saved in a block entity's compound: the machine's three
/// values plus the multiblock facts (upstream's `connectedCores`, saved as the
/// one core's offset, and `coreQuality`).
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct FurnaceSaved {
    /// The buffer, progress and recipe the pure state machine keeps.
    pub(crate) machine: Furnace,
    /// The assembly: assembled flag, core offset, core quality.
    pub(crate) assembly: Assembly,
}

/// The multiblock facts in a compound: the assembled byte, the connected cores'
/// offsets and their average quality.
fn multiblock_state(nbt: &Compound) -> Assembly {
    let cores = match nbt.get(&KEY_CORES.into()) {
        Some(Tag::List(entries)) => entries.as_slice(),
        _ => &[],
    };
    Assembly {
        assembled: matches!(nbt.get(&KEY_ASSEMBLED.into()), Some(Tag::Byte(1))),
        cores: cores.iter().filter_map(core_offset).collect(),
        quality: read_float(nbt, KEY_QUALITY),
    }
}

/// Write the multiblock facts back: the assembled byte, `connectedCores` as a
/// list of offsets, and `coreQuality`.
fn store_multiblock(nbt: &mut Compound, assembly: &Assembly) {
    let assembled = i8::from(assembly.assembled);
    nbt.insert(KEY_ASSEMBLED.into(), Tag::Byte(assembled));
    let cores = assembly
        .cores
        .iter()
        .map(|[x, y, z]| {
            Tag::compound([
                ("x", Tag::Int(*x)),
                ("y", Tag::Int(*y)),
                ("z", Tag::Int(*z)),
            ])
        })
        .collect();
    nbt.insert(KEY_CORES.into(), Tag::List(cores));
    write_float(nbt, KEY_QUALITY, assembly.quality);
}

/// The furnace saved in a block entity's compound; a fresh one is unassembled.
pub(crate) fn furnace_state(nbt: &Compound, capacity: i32) -> FurnaceSaved {
    FurnaceSaved {
        machine: Furnace {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
    }
}

/// One `connectedCores` entry (`RelativePosition.toOffset`) as an offset.
fn core_offset(entry: &Tag) -> Option<[i32; 3]> {
    let Tag::Compound(compound) = entry else {
        return None;
    };
    let mut offset = [0; 3];
    for (axis, slot) in offset.iter_mut().enumerate() {
        let key = ["x", "y", "z"][axis];
        match compound.get(&key.into()) {
            Some(Tag::Int(value)) => *slot = *value,
            _ => return None,
        }
    }
    Some(offset)
}

/// The cores a controller is assembled with, as the readout prints them: their
/// block ids joined with `+` and a whole-number quality. One core reports that
/// block's own tier (the line every earlier slice printed); several report the
/// average of their tiers, upstream's `sumCoreQuality / coreBlocks.size()`,
/// rounded down because the field is an integer. Resolved from the world, so a
/// line cannot name a core that is gone.
fn core_view(
    host: &mut dyn Host,
    level: LevelRef,
    pos: [i32; 3],
    assembly: &Assembly,
) -> Option<(String, i32)> {
    let mut ids = Vec::with_capacity(assembly.cores.len());
    let mut total = 0;
    for offset in &assembly.cores {
        let id = block_at(host, level, offset_pos(pos, *offset))?;
        total += core_quality(&id)?;
        ids.push(id);
    }
    let count = i32::try_from(ids.len()).ok()?;
    (count > 0).then(|| (ids.join("+"), total / count))
}

/// Write the furnace's tick result back.
pub(crate) fn store_furnace(nbt: &mut Compound, saved: &FurnaceSaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
}

/// What the readout prints about a furnace: its saved state plus what the world
/// says about its core and its slots (the core is resolved from the block, so
/// the line cannot claim a core that is gone).
pub(crate) struct FurnaceView<'a> {
    pub(crate) saved: &'a FurnaceSaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) input: Option<(&'a str, u32)>,
    pub(crate) output: Option<(&'a str, u32)>,
}

/// The Industrial Chiller saved in a block entity's compound: the machine's
/// three values, the multiblock facts, and the one tank.
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct CoolerSaved {
    /// The buffer, progress and recipe the pure state machine keeps.
    pub(crate) machine: Cooler,
    /// The assembly: assembled flag, core offset, core quality.
    pub(crate) assembly: Assembly,
    /// The tank: its fluid and its amount in millibuckets; `None` when empty.
    pub(crate) tank: Option<(String, i32)>,
}

/// The chiller saved in a block entity's compound; a fresh one is empty.
pub(crate) fn cooler_state(nbt: &Compound, capacity: i32) -> CoolerSaved {
    CoolerSaved {
        machine: Cooler {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
        tank: tank_state(nbt, COOLER_TANK),
    }
}

/// Write the chiller's tick result back.
pub(crate) fn store_cooler(nbt: &mut Compound, saved: &CoolerSaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
    store_tank(
        nbt,
        saved
            .tank
            .as_ref()
            .map(|(fluid, amount)| (fluid.as_str(), *amount)),
        COOLER_TANK,
    );
}

/// The Lava Generator saved in a block entity's compound: the machine's four
/// values, the multiblock facts, and the one tank.
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct LavaSaved {
    /// The buffer, burn and recipe the pure state machine keeps.
    pub(crate) machine: LavaGenerator,
    /// The assembly: assembled flag, core offset, core quality.
    pub(crate) assembly: Assembly,
    /// The tank: its fluid and its amount in millibuckets; `None` when empty.
    pub(crate) tank: Option<(String, i32)>,
}

/// The lava generator saved in a block entity's compound; a fresh one is empty.
pub(crate) fn lava_state(nbt: &Compound, capacity: i32) -> LavaSaved {
    LavaSaved {
        machine: LavaGenerator {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0),
            max_burn: read_int(nbt, KEY_STORED_BURN).max(0),
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
        tank: tank_state(nbt, LAVA_TANK),
    }
}

/// Write the lava generator's tick result back: the same keys the basic
/// generator and the multiblocks use.
pub(crate) fn store_lava(nbt: &mut Compound, saved: &LavaSaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress);
    write_int(nbt, KEY_STORED_BURN, saved.machine.max_burn);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
    store_tank(
        nbt,
        saved
            .tank
            .as_ref()
            .map(|(fluid, amount)| (fluid.as_str(), *amount)),
        LAVA_TANK,
    );
}

/// The entity's first (only) tank, as the game keeps it under `fluids`: a list
/// of `{Fluid, Amount}` compounds, an empty tank `minecraft:empty` with 0. This
/// is the shape `native_fluids.rs` reads and writes, so a foreign insert lands
/// where this reads it.
pub(crate) fn tank_state(nbt: &Compound, capacity: i32) -> Option<(String, i32)> {
    let Some(Tag::List(entries)) = nbt.get(&"fluids".into()) else {
        return None;
    };
    let Some(Tag::Compound(entry)) = entries.first() else {
        return None;
    };
    let fluid = match entry.get(&"Fluid".into()) {
        Some(Tag::String(fluid)) if fluid.to_string_lossy() != "minecraft:empty" => {
            fluid.to_string_lossy()
        }
        _ => return None,
    };
    let amount = match entry.get(&"Amount".into()) {
        Some(Tag::Int(amount)) => *amount,
        _ => 0,
    };
    let amount = amount.clamp(0, capacity);
    (amount > 0).then_some((fluid, amount))
}

/// Write the tank back in the game's shape, keeping the one entry so the tank
/// number stays in place.
fn store_tank(nbt: &mut Compound, tank: Option<(&str, i32)>, capacity: i32) {
    let (fluid, amount) = match tank {
        Some((fluid, amount)) if amount > 0 => (fluid, amount.clamp(0, capacity)),
        _ => ("minecraft:empty", 0),
    };
    let entry = Tag::compound([
        ("Fluid", Tag::String(fluid.into())),
        ("Amount", Tag::Int(amount)),
    ]);
    nbt.insert("fluids".into(), Tag::List(vec![entry]));
}

/// What the readout prints about a chiller: its saved state plus what the world
/// says about its core and its output slot.
pub(crate) struct CoolerView<'a> {
    pub(crate) saved: &'a CoolerSaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) output: Option<(&'a str, u32)>,
}

/// What the readout prints about a lava generator: its saved state plus what the
/// world says about its core (resolved from the block, so the line cannot name a
/// core that is gone).
pub(crate) struct LavaView<'a> {
    pub(crate) saved: &'a LavaSaved,
    pub(crate) core: Option<(&'a str, i32)>,
}

/// The Assembler saved in a block entity's compound: the machine's three values
/// and the multiblock facts (three cores).
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct AssemblerSaved {
    /// The buffer, progress and recipe the pure state machine keeps.
    pub(crate) machine: Assembler,
    /// The assembly: assembled flag, the cores' offsets, their average quality.
    pub(crate) assembly: Assembly,
}

/// The assembler saved in a block entity's compound; a fresh one is unassembled.
pub(crate) fn assembler_state(nbt: &Compound, capacity: i32) -> AssemblerSaved {
    AssemblerSaved {
        machine: Assembler {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
    }
}

/// Write the assembler's tick result back: the same keys every machine uses.
pub(crate) fn store_assembler(nbt: &mut Compound, saved: &AssemblerSaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
}

/// What the readout prints about an assembler: its saved state, its three cores
/// and its five slots.
pub(crate) struct AssemblerView<'a> {
    pub(crate) saved: &'a AssemblerSaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) inputs: [Option<(&'a str, u32)>; ASSEMBLER_INPUTS],
    pub(crate) output: Option<(&'a str, u32)>,
}

/// The Foundry saved in a block entity's compound: the machine's three values
/// and the multiblock facts (three cores).
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct FoundrySaved {
    /// The buffer, progress and recipe the pure state machine keeps.
    pub(crate) machine: Foundry,
    /// The assembly: assembled flag, the cores' offsets, their average quality.
    pub(crate) assembly: Assembly,
}

/// The foundry saved in a block entity's compound; a fresh one is unassembled.
pub(crate) fn foundry_state(nbt: &Compound, capacity: i32) -> FoundrySaved {
    FoundrySaved {
        machine: Foundry {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
    }
}

/// Write the foundry's tick result back: the same keys every machine uses.
pub(crate) fn store_foundry(nbt: &mut Compound, saved: &FoundrySaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
}

/// What the readout prints about a foundry: its saved state, its three cores
/// and its three slots.
pub(crate) struct FoundryView<'a> {
    pub(crate) saved: &'a FoundrySaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) inputs: [Option<(&'a str, u32)>; FOUNDRY_INPUTS],
    pub(crate) output: Option<(&'a str, u32)>,
}

/// The Fragment Forge saved in a block entity's compound: the machine's three
/// values and the multiblock facts (seven cores).
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct GrinderSaved {
    /// The buffer, progress and recipe the pure state machine keeps.
    pub(crate) machine: Grinder,
    /// The assembly: assembled flag, the cores' offsets, their average quality.
    pub(crate) assembly: Assembly,
}

/// The Fragment Forge saved in a block entity's compound; a fresh one is unassembled.
pub(crate) fn grinder_state(nbt: &Compound, capacity: i32) -> GrinderSaved {
    GrinderSaved {
        machine: Grinder {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
    }
}

/// Write the grinder's tick result back: the same keys every machine uses.
pub(crate) fn store_grinder(nbt: &mut Compound, saved: &GrinderSaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
}

/// What the readout prints about a Fragment Forge: its saved state, its seven
/// cores, its one input and its three output slots.
pub(crate) struct GrinderView<'a> {
    pub(crate) saved: &'a GrinderSaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) input: Option<(&'a str, u32)>,
    pub(crate) outputs: [Option<(&'a str, u32)>; GRINDER_OUTPUTS],
}

/// The Deep Drill saved in a block entity's compound: the machine's three
/// values and the multiblock facts (26 cores).
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct DeepDrillSaved {
    /// The buffer, progress and recipe the pure state machine keeps.
    pub(crate) machine: DeepDrill,
    /// The assembly: assembled flag, the cores' offsets, their average quality.
    pub(crate) assembly: Assembly,
}

/// The Deep Drill saved in a block entity's compound; a fresh one is unassembled.
pub(crate) fn deep_drill_state(nbt: &Compound, capacity: i32) -> DeepDrillSaved {
    DeepDrillSaved {
        machine: DeepDrill {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
    }
}

/// Write the drill's tick result back: the same keys every machine uses.
pub(crate) fn store_deep_drill(nbt: &mut Compound, saved: &DeepDrillSaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
}

/// What the readout prints about a Deep Drill: its saved state, its 26 cores,
/// the node block it currently targets and its one output slot.
pub(crate) struct DeepDrillView<'a> {
    pub(crate) saved: &'a DeepDrillSaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) node: Option<&'a str>,
    pub(crate) output: Option<(&'a str, u32)>,
}

/// The Enderic Laser arm saved in a block entity's compound: its buffer, the
/// block position it aims at and the one-core multiblock facts.
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct LaserArmSaved {
    /// The buffer the arm fires from (the API 142 `energy` int).
    pub(crate) energy: i32,
    /// `currentTarget` upstream: the aimed block position, if any.
    pub(crate) target: Option<[i32; 3]>,
    /// `progress` upstream (`LaserArmBlockEntity.java:142`): FE of break
    /// progress toward the aimed block. Transient upstream, saved here.
    pub(crate) mining_progress: i32,
    /// `redstonePowered` upstream (`LaserArmBlockEntity.java:141`, saved as
    /// `redstone`, `:566`): while true the arm does not fire (`serverTick`,
    /// `:161`). Saved here under the shared `oritech.redstone` key (slice 6).
    pub(crate) redstone_disabled: bool,
    /// `pendingArea` upstream (`LaserArmBlockEntity.java:579-610`, saved as
    /// `pendingPositions`): the quarry queue behind the current aim, nearest
    /// the arm first. Empty until a quarry scan builds it.
    pub(crate) pending_area: Vec<[i32; 3]>,
    /// Whether the queue for the current aim was already built. Upstream
    /// reads `pendingArea != null` for this; the port's saved list cannot
    /// tell "not built" from "built and drained", so the marker is saved
    /// beside it (slice 21 deviation).
    pub(crate) area_built: bool,
    /// The assembly: assembled flag, core offset, core quality.
    pub(crate) assembly: Assembly,
}

/// The laser arm saved in a block entity's compound; a fresh one is empty,
/// unassembled and aiming nowhere.
pub(crate) fn laser_arm_state(nbt: &Compound, capacity: i32) -> LaserArmSaved {
    let target = match nbt.get(&KEY_TARGET.into()) {
        Some(Tag::List(entries)) if entries.len() == 3 => entries
            .iter()
            .map(|entry| match entry {
                Tag::Int(value) => Some(*value),
                _ => None,
            })
            .collect::<Option<Vec<i32>>>()
            .map(|ints| [ints[0], ints[1], ints[2]]),
        _ => None,
    };
    LaserArmSaved {
        energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
        target,
        mining_progress: read_int(nbt, KEY_MINING_PROGRESS).max(0),
        redstone_disabled: redstone_state(nbt),
        pending_area: read_pending(nbt),
        area_built: read_bool(nbt, KEY_AREA_BUILT),
        assembly: multiblock_state(nbt),
    }
}

/// Write the laser arm's tick result back.
pub(crate) fn store_laser_arm(nbt: &mut Compound, saved: &LaserArmSaved) {
    write_int(nbt, KEY_ENERGY, saved.energy);
    write_int(nbt, KEY_MINING_PROGRESS, saved.mining_progress.max(0));
    store_redstone(nbt, saved.redstone_disabled);
    write_area_patch(nbt, saved);
    match saved.target {
        Some(pos) => {
            nbt.insert(
                KEY_TARGET.into(),
                Tag::List(pos.iter().map(|value| Tag::Int(*value)).collect()),
            );
        }
        None => {
            nbt.remove(&KEY_TARGET.into());
        }
    }
    store_multiblock(nbt, &saved.assembly);
}

/// What the readout prints about a laser arm: its saved state, its core and
/// the position it aims at.
pub(crate) struct LaserArmView<'a> {
    pub(crate) saved: &'a LaserArmSaved,
    pub(crate) core: Option<(&'a str, i32)>,
    /// The three inventory slots upstream holds its mined blocks in.
    pub(crate) slots: [Option<(&'a str, u32)>; LASER_ARM_SLOTS],
}

/// The Atomic Forge saved in a block entity's compound: the charge-gated machine
/// plus the eight-core multiblock facts.
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct AtomicSaved {
    pub(crate) machine: AtomicForge,
    pub(crate) assembly: Assembly,
}

/// Read the Atomic Forge from its saved compound. The energy is clamped to the
/// *active* capacity (5,120 for the wafer), not the 1,024 config default.
pub(crate) fn atomic_state(nbt: &Compound, capacity: i32) -> AtomicSaved {
    AtomicSaved {
        machine: AtomicForge {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
    }
}

/// Write the Atomic Forge's tick result back, with the same keys every machine uses.
pub(crate) fn store_atomic(nbt: &mut Compound, saved: &AtomicSaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
}

/// What the readout prints about an Atomic Forge: its saved state, its eight
/// cores, its three inputs and its one output.
pub(crate) struct AtomicView<'a> {
    pub(crate) saved: &'a AtomicSaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) inputs: [Option<(&'a str, u32)>; ATOMIC_INPUTS],
    pub(crate) output: Option<(&'a str, u32)>,
}

/// The Centrifuge saved in a block entity's compound: the machine's three values,
/// the multiblock facts (one core) and the Fluid Addon's one tank.
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct CentrifugeSaved {
    /// The buffer, progress and recipe the pure state machine keeps.
    pub(crate) machine: Centrifuge,
    /// The assembly: assembled flag, core offset, core quality.
    pub(crate) assembly: Assembly,
    /// The tank: its fluid and its amount in millibuckets; `None` when empty.
    pub(crate) tank: Option<(String, i32)>,
}

/// The centrifuge saved in a block entity's compound; a fresh one is empty.
pub(crate) fn centrifuge_state(nbt: &Compound, capacity: i32) -> CentrifugeSaved {
    CentrifugeSaved {
        machine: Centrifuge {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
        tank: tank_state(nbt, CENTRIFUGE_TANK),
    }
}

/// Write the centrifuge's tick result back: the same keys every machine uses, and
/// the tank in the game's `fluids` shape.
pub(crate) fn store_centrifuge(nbt: &mut Compound, saved: &CentrifugeSaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
    store_tank(
        nbt,
        saved
            .tank
            .as_ref()
            .map(|(fluid, amount)| (fluid.as_str(), *amount)),
        CENTRIFUGE_TANK,
    );
}

/// What the readout prints about a centrifuge: its saved state, its core, its one
/// input and its two output slots.
pub(crate) struct CentrifugeView<'a> {
    pub(crate) saved: &'a CentrifugeSaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) input: Option<(&'a str, u32)>,
    pub(crate) outputs: [Option<(&'a str, u32)>; 2],
}

/// The Refinery saved in a block entity's compound: the machine's three values,
/// the multiblock facts (nine cores) and its four tanks.
#[derive(Debug, Clone, Default, PartialEq)]
pub(crate) struct RefinerySaved {
    /// The buffer, progress and recipe the pure state machine keeps.
    pub(crate) machine: Refinery,
    /// The assembly: assembled flag, the cores' offsets, their average quality.
    pub(crate) assembly: Assembly,
    /// The four tanks: input, own output, and the two module nodes.
    pub(crate) tanks: [Option<(String, i32)>; 4],
}

/// The refinery saved in a block entity's compound; a fresh one is empty.
pub(crate) fn refinery_state(nbt: &Compound, capacity: i32) -> RefinerySaved {
    RefinerySaved {
        machine: Refinery {
            energy: clamp_energy(read_int(nbt, KEY_ENERGY), capacity),
            progress: read_int(nbt, KEY_PROGRESS).max(0) as u32,
            recipe: read_string(nbt, KEY_RECIPE),
        },
        assembly: multiblock_state(nbt),
        tanks: tanks_state(nbt),
    }
}

/// Write the refinery's tick result back: the same keys every machine uses, and
/// the four tanks in the game's `fluids` shape.
pub(crate) fn store_refinery(nbt: &mut Compound, saved: &RefinerySaved) {
    write_int(nbt, KEY_ENERGY, saved.machine.energy);
    write_int(nbt, KEY_PROGRESS, saved.machine.progress as i32);
    write_string(nbt, KEY_RECIPE, &saved.machine.recipe);
    store_multiblock(nbt, &saved.assembly);
    store_tanks(nbt, &saved.tanks);
}

/// What the readout prints about a refinery: its saved state, its cores, its
/// module count, its one input and its one output slot (the tanks are in the
/// saved state).
pub(crate) struct RefineryView<'a> {
    pub(crate) saved: &'a RefinerySaved,
    pub(crate) core: Option<(&'a str, i32)>,
    pub(crate) modules: usize,
    pub(crate) input: Option<(&'a str, u32)>,
    pub(crate) output: Option<(&'a str, u32)>,
}

// ---------------------------------------------------------------------------
// The machine ticks
// ---------------------------------------------------------------------------

/// One server tick of the generator: load one fuel item when upstream would,
/// burn one tick for 32 FE, then queue the adjacent transfer for
/// `level_tick_post`, where the block entity is back in the world. True when
/// anything changed, so an idle machine does not dirty its chunk.
pub(crate) fn tick_generator(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != GENERATOR_SLOTS;
    if resized {
        items.resize(GENERATOR_SLOTS, None);
    }
    let before = generator_state(nbt);
    let mut state = before;
    let mut fuel_used = false;
    if state.wants_fuel()
        && let Some(stack) = items[FUEL_SLOT].clone()
        && state.load_fuel(burn_time(host, &stack))
    {
        items[FUEL_SLOT] = consume(host, &stack);
        fuel_used = true;
    }
    state.tick();
    store_generator(nbt, &state);
    if state.energy > 0 {
        queue_push(level, pos);
    }
    resized || fuel_used || state != before
}

/// One server tick of the pulverizer: find the matching recipe, check the
/// output room, and let the pure state machine spend FE and advance. A finished
/// operation adds the results, shrinks one input and marks the chunk.
pub(crate) fn tick_pulverizer(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != PULVERIZER_SLOTS;
    if resized {
        items.resize(PULVERIZER_SLOTS, None);
    }
    let (addons, speed, cost, mut burst) =
        addon_tick(host, level, PULVERIZER, pos, nbt, PULVERIZER_PROFILE);
    let (disabled, flag_moved) = redstone_gate(host, level, PULVERIZER, pos, nbt);
    let capacity = addons.capacity(PULVERIZER_CAPACITY);
    let before = pulverizer_state(nbt, capacity);
    let before_burst = burst;
    let mut state = before.clone();
    let mut step = Step::Idle;
    // `MachineBlockEntity.serverTick`'s first line: `disabledViaRedstone` returns
    // before the recipe lookup, so a gated machine resolves no recipe, spends
    // nothing and keeps whatever progress it had.
    if !disabled {
        let input = items[INPUT_SLOT].clone();
        let recipe = input.as_ref().and_then(|stack| find_recipe(host, stack));
        let work = recipe.as_ref().and_then(|recipe| {
            let outputs = pulverizer_outputs(host, items);
            can_output(recipe, output_refs(&outputs), |item| {
                max_stack(&*host, item)
            })
            .then_some(Work {
                id: &recipe.id,
                time: processing_ticks(recipe.time, speed),
            })
        });
        step = state.tick_with(work, cost);
        if step == Step::Finished
            && let Some(recipe) = recipe.as_ref()
        {
            finish_operation(host, items, recipe);
            // `supportExtraChambersAuto`: the processing addon repeats the craft
            // while another matching input and its output room remain.
            for _ in 0..addons.chambers {
                let Some(stack) = items[INPUT_SLOT].clone() else {
                    break;
                };
                let Some(next) = find_recipe(host, &stack) else {
                    break;
                };
                let outputs = pulverizer_outputs(host, items);
                if next.id != recipe.id
                    || !can_output(&next, output_refs(&outputs), |item| max_stack(&*host, item))
                {
                    break;
                }
                finish_operation(host, items, &next);
            }
        }
    }
    if matches!(step, Step::Working | Step::Finished) {
        burst.spend(addons.burst_ticks);
    }
    burst.recharge(addons.burst_ticks);
    store_pulverizer(nbt, &state);
    store_burst(nbt, burst);
    resized || flag_moved || step != Step::Idle || state != before || burst != before_burst
}

/// The pulverizer's two output slots, as `can_output` reads them.
fn pulverizer_outputs(host: &mut dyn Host, items: &[Option<ItemStack>]) -> [Option<(String, i32)>; 2] {
    let slot = |index: usize| {
        items
            .get(index)
            .and_then(Option::as_ref)
            .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))))
    };
    [slot(OUTPUT_ONE), slot(OUTPUT_TWO)]
}

/// The borrowed form of an output list.
fn output_refs(outputs: &[Option<(String, i32)>; 2]) -> [Option<(&str, i32)>; 2] {
    [
        outputs[0].as_ref().map(|(id, count)| (id.as_str(), *count)),
        outputs[1].as_ref().map(|(id, count)| (id.as_str(), *count)),
    ]
}

/// A machine's own numbers, which its addons modulate: the FE one working tick
/// spends, the speed its base tick uses (only the furnace's is not 1), and the
/// factor its `calculateEnergyUsage` divides by (only the furnace's is not 1).
#[derive(Debug, Clone, Copy)]
struct MachineProfile {
    base_energy: i32,
    base_speed: f32,
    divisor: f64,
}

/// `OritechConfig.processingMachines.pulverizerData`.
const PULVERIZER_PROFILE: MachineProfile = MachineProfile {
    base_energy: MACHINE_ENERGY_PER_TICK,
    base_speed: 1.0,
    divisor: 1.0,
};
/// `FurnaceConfig`: 32 FE a tick, `speedMultiplier` 0.5, and the `/ 2` its own
/// `calculateEnergyUsage` adds.
const FURNACE_PROFILE: MachineProfile = MachineProfile {
    base_energy: FURNACE_ENERGY_PER_TICK,
    base_speed: FURNACE_SPEED as f32,
    divisor: 2.0,
};
/// `coolerData`.
const COOLER_PROFILE: MachineProfile = MachineProfile {
    base_energy: COOLER_ENERGY_PER_TICK,
    base_speed: 1.0,
    divisor: 1.0,
};
/// `assemblerData`: 128 FE a tick, no speed multiplier and no divisor.
const ASSEMBLER_PROFILE: MachineProfile = MachineProfile {
    base_energy: ASSEMBLER_ENERGY_PER_TICK,
    base_speed: 1.0,
    divisor: 1.0,
};
/// `centrifugeData`: 64 FE a tick, no speed multiplier and no divisor.
const CENTRIFUGE_PROFILE: MachineProfile = MachineProfile {
    base_energy: CENTRIFUGE_ENERGY_PER_TICK,
    base_speed: 1.0,
    divisor: 1.0,
};
/// `foundryData`: 128 FE a tick, no speed multiplier and no divisor.
const FOUNDRY_PROFILE: MachineProfile = MachineProfile {
    base_energy: FOUNDRY_ENERGY_PER_TICK,
    base_speed: 1.0,
    divisor: 1.0,
};
/// `fragmentForgeData`: 256 FE a tick, no speed multiplier and no divisor.
const GRINDER_PROFILE: MachineProfile = MachineProfile {
    base_energy: GRINDER_ENERGY_PER_TICK,
    base_speed: 1.0,
    divisor: 1.0,
};
/// `refineryData`: 64 FE a tick, no speed multiplier and no divisor. The
/// refinery has no addon slots upstream (`getAddonSlots` is empty), so the
/// addon side of its tick always gathers nothing.
const REFINERY_PROFILE: MachineProfile = MachineProfile {
    base_energy: REFINERY_ENERGY_PER_TICK,
    base_speed: 1.0,
    divisor: 1.0,
};

/// The addon side of one tick: the machine's gathered addons, its effective
/// speed (base, addons and the current burst bonus), its per-tick cost, and its
/// saved burst counter brought inside the addons' range.
fn addon_tick(
    host: &mut dyn Host,
    level: LevelRef,
    block: &str,
    pos: [i32; 3],
    nbt: &Compound,
    profile: MachineProfile,
) -> (Addons, f32, i32, Burst) {
    let found = connected_addons(host, level, block, pos);
    let addons = gathered(&found);
    let burst = burst_state(nbt).clamped(addons.burst_ticks);
    let bonus = burst.bonus();
    let speed = speed_multiplier(&addons, profile.base_speed, bonus);
    let cost = energy_usage(
        profile.base_energy,
        profile.divisor,
        speed,
        efficiency_multiplier(&addons, bonus),
    );
    (addons, speed, cost, burst)
}

/// One server tick of the Powered Furnace: a machine whose core is gone is
/// disassembled (`MultiblockMachineController.onCoreBroken`), an unassembled one
/// does nothing (`PoweredFurnaceBlockEntity.serverTick`'s `isActive` gate, which
/// keeps the progress), and an assembled one runs one vanilla smelting recipe.
pub(crate) fn tick_furnace(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != FURNACE_SLOTS;
    if resized {
        items.resize(FURNACE_SLOTS, None);
    }
    // The furnace's own 0.5 speed is the base the addons multiply, and its
    // `calculateEnergyUsage` halves the result of the same formula.
    let (addons, speed, cost, mut burst) =
        addon_tick(host, level, FURNACE, pos, nbt, FURNACE_PROFILE);
    let (disabled, flag_moved) = redstone_gate(host, level, FURNACE, pos, nbt);
    let capacity = addons.capacity(FURNACE_CAPACITY);
    let before = furnace_state(nbt, capacity);
    let before_burst = burst;
    let mut saved = before.clone();
    // The core is the assembly: a controller whose core block is gone (broken,
    // replaced, or never there) is not assembled, and its progress is kept —
    // upstream's `onCoreBroken` clears the assembly, not the operation.
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut step = Step::Idle;
    // `MachineBlockEntity.serverTick`: a redstone-disabled machine returns before
    // its recipe, so the core's assembly is the other gate on the same tick.
    if saved.assembly.assembled && !disabled {
        let input = items[INPUT_SLOT].clone();
        let recipe = input
            .as_ref()
            .and_then(|stack| find_smelting(host, stack));
        let work = recipe.as_ref().and_then(|recipe| {
            let output = items
                .get(OUTPUT_ONE)
                .and_then(Option::as_ref)
                .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
            let fits = output_fits(
                output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                &recipe.result,
                max_stack(host, &recipe.result.item),
            );
            fits.then_some(Work {
                id: &recipe.id,
                time: processing_ticks(recipe.cooking_time, speed),
            })
        });
        step = saved.machine.tick_with(work, cost);
        if step == Step::Finished
            && let Some(recipe) = recipe.as_ref()
        {
            finish_furnace(host, items, &recipe.result);
            // `PoweredFurnaceBlockEntity.serverTick`'s chamber loop.
            for _ in 0..addons.chambers {
                let Some(stack) = items[INPUT_SLOT].clone() else {
                    break;
                };
                let Some(next) = find_smelting(host, &stack) else {
                    break;
                };
                let output = items
                    .get(OUTPUT_ONE)
                    .and_then(Option::as_ref)
                    .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
                if next.id != recipe.id
                    || !output_fits(
                        output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                        &next.result,
                        max_stack(host, &next.result.item),
                    )
                {
                    break;
                }
                finish_furnace(host, items, &next.result);
            }
        }
    }
    if matches!(step, Step::Working | Step::Finished) {
        burst.spend(addons.burst_ticks);
    }
    burst.recharge(addons.burst_ticks);
    store_furnace(nbt, &saved);
    store_burst(nbt, burst);
    resized || flag_moved || step != Step::Idle || saved != before || burst != before_burst
}

/// `ItemStack.getCount` as an `i32`.
fn count_of(stack: &ItemStack) -> i32 {
    i32::try_from(stack.count()).unwrap_or(i32::MAX)
}

/// `MultiblockMachineController.onCoreBroken`: a controller whose core block is
/// gone (broken, replaced, or never there) is no longer assembled, and its
/// operation's progress is kept. A machine with several cores (the assembler's
/// three) loses the whole assembly when any one of them goes, exactly as
/// upstream clears `ASSEMBLED` and every entry of `connectedCores`.
fn recheck_cores(host: &mut dyn Host, level: LevelRef, pos: [i32; 3], assembly: &mut Assembly) {
    if !assembly.assembled {
        return;
    }
    let all_alive = !assembly.cores.is_empty()
        && assembly.cores.iter().all(|offset| {
            block_at(host, level, offset_pos(pos, *offset))
                .is_some_and(|id| core_quality(&id).is_some())
        });
    if !all_alive {
        *assembly = Assembly::default();
    }
}

/// One server tick of the Industrial Chiller: the same assembly gate as the
/// furnace, then one `oritech:cooler` craft from the fluid in the tank. A
/// finished craft takes the recipe's millibuckets out of the tank and grants its
/// one result.
pub(crate) fn tick_cooler(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != COOLER_SLOTS;
    if resized {
        items.resize(COOLER_SLOTS, None);
    }
    let (addons, speed, cost, mut burst) =
        addon_tick(host, level, COOLER, pos, nbt, COOLER_PROFILE);
    let (disabled, flag_moved) = redstone_gate(host, level, COOLER, pos, nbt);
    let capacity = addons.capacity(COOLER_CAPACITY);
    let before = cooler_state(nbt, capacity);
    let before_burst = burst;
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut step = Step::Idle;
    if saved.assembly.assembled && !disabled {
        // `getRecipe()` picks a recipe whose fluid the tank holds
        // (`recipeInputMatchesTank`); `canOutputRecipe` is the 64 rule.
        let recipe = saved
            .tank
            .as_ref()
            .and_then(|(fluid, amount)| find_cooler(host, fluid, *amount));
        let work = recipe.as_ref().and_then(|recipe| {
            let output = items
                .get(COOLER_OUTPUT)
                .and_then(Option::as_ref)
                .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
            cooler_output_fits(
                output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                &recipe.result,
            )
            .then_some(Work {
                id: &recipe.id,
                time: processing_ticks(recipe.time, speed),
            })
        });
        step = saved.machine.tick_with(work, cost);
        if step == Step::Finished
            && let Some(recipe) = recipe.as_ref()
        {
            finish_cooler(host, &mut saved, items, recipe);
            // `CoolerBlockEntity.craftItem`'s chamber loop: another bucket of the
            // same fluid and the 64 rule, then one more craft.
            for _ in 0..addons.chambers {
                let Some((fluid, amount)) = saved.tank.clone() else {
                    break;
                };
                if !tank_matches_where(
                    Some((fluid.as_str(), amount)),
                    &recipe.fluid,
                    |fluid, tag| fluid_in_tag(host, fluid, tag),
                ) {
                    break;
                }
                let output = items
                    .get(COOLER_OUTPUT)
                    .and_then(Option::as_ref)
                    .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
                if !cooler_output_fits(
                    output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                    &recipe.result,
                ) {
                    break;
                }
                finish_cooler(host, &mut saved, items, recipe);
            }
        }
    }
    if matches!(step, Step::Working | Step::Finished) {
        burst.spend(addons.burst_ticks);
    }
    burst.recharge(addons.burst_ticks);
    store_cooler(nbt, &saved);
    store_burst(nbt, burst);
    resized || flag_moved || step != Step::Idle || saved != before || burst != before_burst
}

/// `CoolerBlockEntity.processCraftInstance`: take the recipe's millibuckets out
/// of the tank and grant its one result into the output slot.
fn finish_cooler(
    host: &mut dyn Host,
    saved: &mut CoolerSaved,
    items: &mut [Option<ItemStack>],
    recipe: &CoolerRecipe,
) {
    // The recipe was chosen because the tank holds it, so this is a re-check of
    // the same rule, not a second one — through the same tag service.
    let Some((fluid, amount)) = saved.tank.clone() else {
        return;
    };
    if !tank_matches_where(
        Some((fluid.as_str(), amount)),
        &recipe.fluid,
        |fluid, tag| fluid_in_tag(host, fluid, tag),
    ) {
        return;
    }
    grow_output(host, items, COOLER_OUTPUT, &recipe.result);
    saved.tank = after_draining(amount, recipe.fluid.amount).map(|left| (fluid, left));
}

/// One server tick of the Lava Generator: the same assembly gate as the other
/// multiblocks, then one `oritech:lava_generator` burn from the fluid in the
/// tank. A loaded recipe takes its millibuckets out of the tank immediately
/// (`consumeFluidRecipeInput`) and its `time` becomes the burn left; each
/// burning tick makes 64 FE until the buffer has no room for one.
pub(crate) fn tick_lava_generator(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
) -> bool {
    let found = connected_addons(host, level, LAVA, pos);
    let addons = gathered(&found);
    let (disabled, flag_moved) = redstone_gate(host, level, LAVA, pos, nbt);
    let mut burst = burst_state(nbt).clamped(addons.burst_ticks);
    let before_burst = burst;
    let bonus = burst.bonus();
    let speed = speed_multiplier(&addons, 1.0, bonus);
    let efficiency = efficiency_multiplier(&addons, bonus);
    let output = generator_output(LAVA_ENERGY_PER_TICK, speed, efficiency);
    let capacity = addons.capacity(LAVA_CAPACITY);
    let before = lava_state(nbt, capacity);
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut produced = 0;
    if saved.assembly.assembled && !disabled {
        // `UpgradableGeneratorBlockEntity.serverTick`: `tryConsumeInput` runs
        // only while no burn is left and the buffer has room for one tick; the
        // recipe comes from the tank and its fluid leaves it at load time.
        if saved.machine.wants_recipe_for(output) {
            let recipe = saved
                .tank
                .as_ref()
                .and_then(|(fluid, amount)| find_lavagen(host, fluid, *amount));
            if let Some(recipe) = recipe {
                let ticks = generator_burn_ticks(recipe.time, speed, efficiency);
                if saved.machine.load_recipe_for(ticks, &recipe.id, output) {
                    drain_tank(host, &mut saved.tank, &recipe.fluid);
                }
            } else {
                // `currentRecipe = OritechRecipe.DUMMY`: with no matching
                // recipe there is nothing to burn, and the readout says so.
                saved.machine.recipe.clear();
            }
        }
        produced = saved.machine.tick_with(output);
        // `outputEnergy()` runs at the end of `serverTick`, burning or not, but
        // only while the machine is assembled: an inactive machine returns at
        // `isActive(state)` before it, so a controller whose core is gone stops
        // pushing its stored FE.
        if saved.machine.energy > 0 {
            queue_push(level, pos);
        }
    }
    // A generator never calls `useEnergy`, so upstream never drains its burst
    // counter: a charged burst addon keeps a generator at 8x speed. Preserved.
    burst.recharge(addons.burst_ticks);
    store_lava(nbt, &saved);
    store_burst(nbt, burst);
    produced > 0 || flag_moved || saved != before || burst != before_burst
}

/// `FluidMultiblockGeneratorBlockEntity.consumeFluidRecipeInput`: the recipe's
/// millibuckets leave the tank when the burn starts, `minecraft:empty` when the
/// last of it goes. The recipe was chosen because the tank holds it, so the
/// match is a re-check of the same rule, not a second one.
fn drain_tank(host: &mut dyn Host, tank: &mut Option<(String, i32)>, input: &FluidInput) {
    let Some((fluid, amount)) = tank.clone() else {
        return;
    };
    if !tank_matches_where(Some((fluid.as_str(), amount)), input, |fluid, tag| {
        fluid_in_tag(host, fluid, tag)
    }) {
        return;
    }
    *tank = after_draining(amount, input.amount).map(|left| (fluid, left));
}

/// One server tick of the Assembler: the same assembly gate as the other
/// multiblocks (three cores), then one `oritech:assembler` craft from the four
/// input slots. A finished craft takes one item per ingredient and grants the
/// recipe's result into the one output slot.
pub(crate) fn tick_assembler(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != ASSEMBLER_SLOTS;
    if resized {
        items.resize(ASSEMBLER_SLOTS, None);
    }
    let (addons, speed, cost, mut burst) =
        addon_tick(host, level, ASSEMBLER, pos, nbt, ASSEMBLER_PROFILE);
    let (disabled, flag_moved) = redstone_gate(host, level, ASSEMBLER, pos, nbt);
    let capacity = addons.capacity(ASSEMBLER_CAPACITY);
    let before = assembler_state(nbt, capacity);
    let before_burst = burst;
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut step = Step::Idle;
    if saved.assembly.assembled && !disabled {
        // `getRecipe()` → `complexMatch`: the first recipe the four slots can
        // pay for, then `canOutputRecipe` for the one output slot.
        let candidate = assembler_plan(host, items);
        let work = candidate.as_ref().and_then(|(recipe, _)| {
            assembler_output_fits(host, items, &recipe.result).then_some(Work {
                id: &recipe.id,
                time: processing_ticks(recipe.time, speed),
            })
        });
        step = saved.machine.tick_with(work, cost);
        if step == Step::Finished
            && let Some((recipe, plan)) = candidate.as_ref()
        {
            finish_assembler(host, items, plan, recipe);
            // `UpgradableMachineBlockEntity.craftItem`'s chamber loop: another
            // matching grid and output room means one more craft.
            for _ in 0..addons.chambers {
                let Some((next, next_plan)) = assembler_plan(host, items) else {
                    break;
                };
                if next.id != recipe.id || !assembler_output_fits(host, items, &next.result) {
                    break;
                }
                finish_assembler(host, items, &next_plan, &next);
            }
        }
    }
    if matches!(step, Step::Working | Step::Finished) {
        burst.spend(addons.burst_ticks);
    }
    burst.recharge(addons.burst_ticks);
    store_assembler(nbt, &saved);
    store_burst(nbt, burst);
    resized || flag_moved || step != Step::Idle || saved != before || burst != before_burst
}

/// Whether an assembler recipe's result still fits the one output slot
/// (`canOutputRecipe` over a one-slot output view).
fn assembler_output_fits(
    host: &mut dyn Host,
    items: &[Option<ItemStack>],
    result: &RecipeResult,
) -> bool {
    let output = items
        .get(ASSEMBLER_OUTPUT)
        .and_then(Option::as_ref)
        .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
    output_fits(
        output.as_ref().map(|(id, count)| (id.as_str(), *count)),
        result,
        max_stack(host, &result.item),
    )
}

/// `MachineBlockEntity.craftItem` for the assembler: one item out of each slot
/// the plan names, then the result into the one output slot. The input leaves
/// before the output is granted, the order every machine in this port uses, so a
/// slot the SDK refuses cannot leave the output granted from an unconsumed item.
fn finish_assembler(
    host: &mut dyn Host,
    items: &mut [Option<ItemStack>],
    plan: &[usize],
    recipe: &AssemblerRecipe,
) {
    for slot in plan {
        if !consume_one(items, *slot) {
            return;
        }
    }
    grow_output(host, items, ASSEMBLER_OUTPUT, &recipe.result);
}

/// One server tick of the Centrifuge: the furnace's assembly gate (one core above),
/// then one `oritech:centrifuge` craft from the one input slot — or, with a Fluid
/// Addon in one of its two addon slots, the first `oritech:centrifuge_fluid`
/// recipe whose fluid the tank holds (`CentrifugeBlockEntity.getOwnRecipeType`
/// and `getRecipe`).
pub(crate) fn tick_centrifuge(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != CENTRIFUGE_SLOTS;
    if resized {
        items.resize(CENTRIFUGE_SLOTS, None);
    }
    let (addons, speed, cost, mut burst) =
        addon_tick(host, level, CENTRIFUGE, pos, nbt, CENTRIFUGE_PROFILE);
    let (disabled, flag_moved) = redstone_gate(host, level, CENTRIFUGE, pos, nbt);
    // `hasFluidAddon`: a Fluid Addon (or a combi with one) in a machine's own
    // slot switches `getOwnRecipeType()` to the fluid table.
    let fluid_addon = connected_addons(host, level, CENTRIFUGE, pos).contains(&Some(FLUID_ADDON));
    let capacity = addons.capacity(CENTRIFUGE_CAPACITY);
    let before = centrifuge_state(nbt, capacity);
    let before_burst = burst;
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut step = Step::Idle;
    if saved.assembly.assembled && !disabled {
        let input = items[INPUT_SLOT].clone();
        let recipe = input.as_ref().and_then(|stack| {
            let tank = saved
                .tank
                .as_ref()
                .map(|(fluid, amount)| (fluid.as_str(), *amount));
            // A fluid recipe wins while the addon is there; otherwise (or when no
            // fluid recipe matches) the normal table answers — upstream's order.
            if fluid_addon
                && let Some(recipe) = find_centrifuge_fluid(host, stack, tank, fluid_addon)
            {
                return Some(recipe);
            }
            find_centrifuge(host, stack)
        });
        let work = recipe.as_ref().and_then(|recipe| {
            let outputs = centrifuge_outputs(host, items);
            centrifuge_output_fits(&recipe.results, centrifuge_output_refs(&outputs), |item| {
                max_stack(host, item)
            })
            .then_some(Work {
                id: &recipe.id,
                time: processing_ticks(recipe.time, speed),
            })
        });
        step = saved.machine.tick_with(work, cost);
        if step == Step::Finished
            && let Some(recipe) = recipe.as_ref()
        {
            finish_centrifuge(host, &mut saved, items, recipe, fluid_addon);
            // `CentrifugeBlockEntity.craftItem`'s chamber loop: the same recipe,
            // another matching input and room for its results (and, for a fluid
            // recipe, another measure in the tank).
            for _ in 0..addons.chambers {
                let Some(stack) = items[INPUT_SLOT].clone() else {
                    break;
                };
                let tank = saved
                    .tank
                    .as_ref()
                    .map(|(fluid, amount)| (fluid.as_str(), *amount));
                let next = if fluid_addon {
                    find_centrifuge_fluid(host, &stack, tank, fluid_addon)
                } else {
                    None
                }
                .or_else(|| find_centrifuge(host, &stack));
                let Some(next) = next else {
                    break;
                };
                let outputs = centrifuge_outputs(host, items);
                if next.id != recipe.id
                    || !centrifuge_output_fits(
                        &next.results,
                        centrifuge_output_refs(&outputs),
                        |item| max_stack(host, item),
                    )
                {
                    break;
                }
                finish_centrifuge(host, &mut saved, items, &next, fluid_addon);
            }
        }
    }
    if matches!(step, Step::Working | Step::Finished) {
        burst.spend(addons.burst_ticks);
    }
    burst.recharge(addons.burst_ticks);
    store_centrifuge(nbt, &saved);
    store_burst(nbt, burst);
    resized || flag_moved || step != Step::Idle || saved != before || burst != before_burst
}

/// The centrifuge's two output slots, as `centrifuge_output_fits` reads them.
fn centrifuge_outputs(host: &mut dyn Host, items: &[Option<ItemStack>]) -> [Option<(String, i32)>; 2] {
    let slot = |index: usize| {
        items
            .get(index)
            .and_then(Option::as_ref)
            .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))))
    };
    [slot(CENTRIFUGE_OUTPUT), slot(CENTRIFUGE_OUTPUT + 1)]
}

/// The borrowed form of the centrifuge's output list.
fn centrifuge_output_refs(outputs: &[Option<(String, i32)>; 2]) -> [Option<(&str, i32)>; 2] {
    [
        outputs[0].as_ref().map(|(id, count)| (id.as_str(), *count)),
        outputs[1].as_ref().map(|(id, count)| (id.as_str(), *count)),
    ]
}

/// `MachineBlockEntity.craftItem` for the centrifuge: the whole completion is
/// planned first ([`centrifuge_install`] — the item, the Fluid Addon and tank
/// rule, and every result in its own output slot), and only then does the input
/// leave its slot, the fluid recipe take its millibuckets and each result go
/// into its own slot. A craft whose result cannot be installed takes nothing.
fn finish_centrifuge(
    host: &mut dyn Host,
    saved: &mut CentrifugeSaved,
    items: &mut [Option<ItemStack>],
    recipe: &CentrifugeRecipe,
    fluid_addon: bool,
) {
    let tank = saved
        .tank
        .as_ref()
        .map(|(fluid, amount)| (fluid.as_str(), *amount));
    let input = items
        .get(INPUT_SLOT)
        .and_then(Option::as_ref)
        .map_or(0, count_of);
    let input = u32::try_from(input).unwrap_or(0);
    let outputs = centrifuge_outputs(host, items);
    let Some(install) = centrifuge_install_where(
        recipe,
        input,
        centrifuge_output_refs(&outputs),
        tank,
        fluid_addon,
        |fluid, tag| fluid_in_tag(host, fluid, tag),
        |item| max_stack(host, item),
    ) else {
        // Nothing fits, so nothing is taken: the input slot and the tank stay
        // exactly as they were.
        return;
    };
    if !apply_install(items, INPUT_SLOT, &install) {
        return;
    }
    if let TankAfter::Left(left) = install.tank
        && let Some((fluid, _)) = saved.tank.clone()
    {
        saved.tank = left.map(|left| (fluid, left));
    }
    for (index, result) in recipe.results.iter().enumerate() {
        grow_output(host, items, CENTRIFUGE_OUTPUT + index, result);
    }
}

/// Write a [`CentrifugeInstall`]'s input count back: the last item empties the
/// slot (the SDK represents an empty slot as `None` and refuses a stack of
/// zero), a surviving stack keeps its count. False — and the slot unchanged —
/// when the count cannot be written.
fn apply_install(
    items: &mut [Option<ItemStack>],
    slot: usize,
    install: &CentrifugeInstall,
) -> bool {
    let Some(left) = install.input_left else {
        items[slot] = None;
        return true;
    };
    let Some(mut stack) = items.get_mut(slot).and_then(Option::take) else {
        return false;
    };
    if stack.set_count(left).is_err() {
        items[slot] = Some(stack);
        return false;
    }
    items[slot] = Some(stack);
    true
}

/// `LavaGeneratorEntity.outputEnergy`'s plan for a generator block: the most one
/// call may take out of it (`maxEnergyExtraction`) and the positions it pushes
/// to, each with the face the target's handler is queried from. The basic
/// generator walks its six neighbours; the lava generator has its own ten;
/// anything else is not a generator.
fn push_plan(block: &str) -> Option<(i32, Vec<EnergyTarget>)> {
    match block {
        GENERATOR => Some((
            GENERATOR_MAX_EXTRACT,
            Direction::ALL
                .iter()
                .map(|side| {
                    let [x, y, z] = side.normal();
                    ([x, y, z], [-x, -y, -z])
                })
                .collect(),
        )),
        LAVA => Some((LAVA_MAX_EXTRACT, lava_output_targets().to_vec())),
        _ => None,
    }
}

/// `MachineBlockEntity.craftItem`: every result into its own output slot, then
/// one item out of the input slot.
fn finish_operation(host: &mut dyn Host, items: &mut [Option<ItemStack>], recipe: &PulverizerRecipe) {
    if !consume_one(items, INPUT_SLOT) {
        return;
    }
    for (index, result) in recipe.results.iter().enumerate() {
        grow_output(host, items, OUTPUT_ONE + index, result);
    }
}

/// `PoweredFurnaceBlockEntity.craftFurnaceItem`: one item out of the input, then
/// the result into the one output slot.
fn finish_furnace(host: &mut dyn Host, items: &mut [Option<ItemStack>], result: &RecipeResult) {
    if !consume_one(items, INPUT_SLOT) {
        return;
    }
    grow_output(host, items, OUTPUT_ONE, result);
}

/// Take one item out of `slot`, with the crafting remainder: false, and the slot
/// unchanged, when it is empty or the stack refuses the new count.
///
/// Consume before granting the output: the SDK represents an empty slot as
/// `None` and refuses a stack of zero, so the last item must leave the slot
/// rather than be written back. A write-back would keep the item beside the
/// output it made, and the machine would produce from the same item again on
/// every operation (the 0.2.1 review's defect).
fn consume_one(items: &mut [Option<ItemStack>], slot: usize) -> bool {
    let Some(mut input) = items.get_mut(slot).and_then(Option::take) else {
        return false;
    };
    if let Some(left) = after_consuming(input.count()) {
        if input.set_count(left).is_err() {
            // A count the stack refuses cannot be consumed, so nothing is granted.
            items[slot] = Some(input);
            return false;
        }
        items[slot] = Some(input);
    }
    true
}

fn grow_output(
    host: &mut dyn Host,
    items: &mut [Option<ItemStack>],
    slot: usize,
    result: &RecipeResult,
) {
    let limit = u32::try_from(max_stack(host, &result.item).max(0)).unwrap_or(0);
    let count = u32::try_from(result.count.max(0)).unwrap_or(0);
    let merged = match items.get(slot).and_then(Option::as_ref) {
        Some(stack) if stack.item().id(host) == Some(result.item.as_str()) => {
            let mut stack = stack.clone();
            stack
                .set_count(stack.count().saturating_add(count).min(limit))
                .ok();
            stack
        }
        Some(_) => return,
        None => {
            let item = Identifier::parse(&result.item)
                .ok()
                .and_then(|id| host.item_key(&id));
            let Some(item) = item else {
                return;
            };
            let Some(stack) = ItemStack::new(item, count.min(limit)) else {
                return;
            };
            stack
        }
    };
    if let Some(cell) = items.get_mut(slot) {
        *cell = Some(merged);
    }
}

// ---------------------------------------------------------------------------
// The recipe caches
// ---------------------------------------------------------------------------

/// A parsed recipe and its engine-resolved ingredient.
struct Resolved<T> {
    ingredient: Ingredient,
    recipe: T,
}

static PULVERIZER_RECIPES: Mutex<Option<Vec<Resolved<PulverizerRecipe>>>> = Mutex::new(None);
static SMELTING_RECIPES: Mutex<Option<Vec<Resolved<SmeltingRecipe>>>> = Mutex::new(None);
/// The cooler's recipes have no item ingredient, so they match a tank rather
/// than an `Ingredient` and are cached as parsed recipes only. So are the lava
/// generator's.
static COOLER_RECIPES: Mutex<Option<Vec<CoolerRecipe>>> = Mutex::new(None);
static LAVA_RECIPES: Mutex<Option<Vec<LavaGenRecipe>>> = Mutex::new(None);
/// The assembler's recipes keep *four* resolved ingredients each, so they have
/// their own cache entry shape: [`cached_recipe`] resolves exactly one.
static ASSEMBLER_RECIPES: Mutex<Option<Vec<MultiResolved<AssemblerRecipe>>>> = Mutex::new(None);
/// The foundry's recipes keep *two* resolved ingredients each — the same shape.
static FOUNDRY_RECIPES: Mutex<Option<Vec<MultiResolved<FoundryRecipe>>>> = Mutex::new(None);
/// The grinder's recipes have one resolved ingredient each, like the pulverizer's.
static GRINDER_RECIPES: Mutex<Option<Vec<Resolved<GrinderRecipe>>>> = Mutex::new(None);
/// The Atomic Forge's parsed table: three resolved ingredients per recipe, cached
/// the same way the assembler's and foundry's are.
static ATOMIC_RECIPES: Mutex<Option<Vec<MultiResolved<AtomicForgeRecipe>>>> = Mutex::new(None);
/// The centrifuge's two tables: both have one resolved ingredient each, so both
/// use the [`Resolved`] shape (the item table for the click's "is this an
/// ingredient" test, not only the tick's first match).
static CENTRIFUGE_RECIPES: Mutex<Option<Vec<Resolved<CentrifugeRecipe>>>> = Mutex::new(None);
static CENTRIFUGE_FLUID_RECIPES: Mutex<Option<Vec<Resolved<CentrifugeRecipe>>>> = Mutex::new(None);
/// The refinery's table: each recipe keeps its (zero or one) resolved item
/// ingredients, like the foundry's two.
static REFINERY_RECIPES: Mutex<Option<Vec<MultiResolved<RefineryRecipe>>>> = Mutex::new(None);
/// The deep drill's table: one resolved ingredient each, like the grinder's —
/// the sample stack the tick builds is the targeted node block's own item
/// (upstream's `SimpleCraftingInventory` of one node-block item).
static DEEP_DRILL_RECIPES: Mutex<Option<Vec<Resolved<DeepDrillRecipe>>>> = Mutex::new(None);
static RECIPE_TICKS: AtomicU64 = AtomicU64::new(0);

/// One parsed recipe with several item ingredients, and every ingredient the
/// engine resolved for it (the assembler's four, the foundry's two).
struct MultiResolved<T> {
    recipe: T,
    ingredients: Vec<Ingredient>,
}

/// Every recipe of `kind` this port can parse and the engine can fully resolve,
/// in the table's own order. `parse` answers the pure recipe and its ingredient
/// JSON; a recipe with one unresolved ingredient is dropped, because the game
/// drops it too and it could never craft.
fn multi_table<T>(
    host: &dyn Host,
    kind: &str,
    parse: impl Fn(&str, &str) -> Option<(T, Vec<Value>)>,
) -> Vec<MultiResolved<T>> {
    let mut resolved = Vec::new();
    for recipe in host.recipes_of_type(kind).iter() {
        let Some((parsed, ingredients)) = parse(&recipe.id, &recipe.json.to_string()) else {
            continue;
        };
        let mut engine = Vec::with_capacity(ingredients.len());
        let mut complete = true;
        for ingredient in &ingredients {
            match host.recipe_ingredient(&ingredient.to_string()) {
                Ok(Some(one)) => engine.push(one),
                _ => {
                    complete = false;
                    break;
                }
            }
        }
        if complete {
            resolved.push(MultiResolved {
                recipe: parsed,
                ingredients: engine,
            });
        }
    }
    resolved
}

/// The first recipe of `kind` whose ingredient takes `input`: the pin's
/// recipe table, parsed by [`crate::runtime`] and matched by the engine's own
/// ingredient test, so tags match as vanilla matches them. `parse` answers the
/// recipe and the ingredient JSON text the engine resolves.
fn cached_recipe<T: Clone>(
    cache: &Mutex<Option<Vec<Resolved<T>>>>,
    host: &dyn Host,
    kind: &str,
    parse: impl Fn(&str, &str) -> Option<(T, String)>,
    input: &ItemStack,
) -> Option<T> {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = cache.lock().unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        let mut resolved = Vec::new();
        for recipe in host.recipes_of_type(kind).iter() {
            let Some((parsed, ingredient_json)) = parse(&recipe.id, &recipe.json.to_string())
            else {
                continue;
            };
            let Ok(Some(ingredient)) = host.recipe_ingredient(&ingredient_json) else {
                continue;
            };
            resolved.push(Resolved {
                ingredient,
                recipe: parsed,
            });
        }
        *cache = Some(resolved);
    }
    let recipes = cache.as_ref()?;
    recipes
        .iter()
        .find(|resolved| resolved.ingredient.test(host, input))
        .map(|resolved| resolved.recipe.clone())
}

/// The pulverizing recipe an input starts, if one matches.
fn find_recipe(host: &mut dyn Host, input: &ItemStack) -> Option<PulverizerRecipe> {
    cached_recipe(
        &PULVERIZER_RECIPES,
        host,
        PULVERIZER_RECIPE,
        |id, json| {
            let recipe = PulverizerRecipe::parse(id, json).ok()?;
            let ingredient = recipe.ingredient.to_string();
            Some((recipe, ingredient))
        },
        input,
    )
}

/// The vanilla smelting recipe an input starts, if one matches
/// (`getRecipeFor(RecipeType.SMELTING, …)`; the game's own table, nothing
/// registered).
fn find_smelting(host: &mut dyn Host, input: &ItemStack) -> Option<SmeltingRecipe> {
    cached_recipe(
        &SMELTING_RECIPES,
        host,
        SMELTING_RECIPE,
        |id, json| {
            let recipe = SmeltingRecipe::parse(id, json).ok()?;
            let ingredient = recipe.ingredient.to_string();
            Some((recipe, ingredient))
        },
        input,
    )
}

/// The `oritech:cooler` recipe a tank's contents start: the first whose fluid
/// input the tank holds (`CoolerBlockEntity.getRecipe` →
/// `recipeInputMatchesTank`). No ingredient is resolved, because a cooler recipe
/// has no item input.
fn find_cooler(host: &mut dyn Host, fluid: &str, amount: i32) -> Option<CoolerRecipe> {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = COOLER_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        let parsed = host
            .recipes_of_type(COOLER_RECIPE)
            .iter()
            .filter_map(|recipe| CoolerRecipe::parse(&recipe.id, &recipe.json.to_string()).ok())
            .collect();
        *cache = Some(parsed);
    }
    let recipes = cache.as_ref()?;
    recipes
        .iter()
        .find(|recipe| {
            tank_matches_where(Some((fluid, amount)), &recipe.fluid, |fluid, tag| {
                fluid_in_tag(host, fluid, tag)
            })
        })
        .cloned()
}

/// The `oritech:lava_generator` recipe a tank's contents start: the first whose
/// fluid input the tank holds (`FluidMultiblockGeneratorBlockEntity.getRecipe`).
/// No ingredient is resolved, because the recipe has no item input.
fn find_lavagen(host: &mut dyn Host, fluid: &str, amount: i32) -> Option<LavaGenRecipe> {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = LAVA_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        let parsed = host
            .recipes_of_type(LAVA_RECIPE)
            .iter()
            .filter_map(|recipe| LavaGenRecipe::parse(&recipe.id, &recipe.json.to_string()).ok())
            .collect();
        *cache = Some(parsed);
    }
    let recipes = cache.as_ref()?;
    recipes
        .iter()
        .find(|recipe| {
            tank_matches_where(Some((fluid, amount)), &recipe.fluid, |fluid, tag| {
                fluid_in_tag(host, fluid, tag)
            })
        })
        .cloned()
}

/// One of the centrifuge's two recipe tables, parsed and with its ingredient
/// resolved by the engine. `look` runs under the lock, so the table is loaded once
/// and read without a second copy.
fn with_centrifuge_table<R>(
    cache: &Mutex<Option<Vec<Resolved<CentrifugeRecipe>>>>,
    host: &dyn Host,
    kind: &str,
    look: impl FnOnce(&[Resolved<CentrifugeRecipe>]) -> R,
) -> R {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = cache.lock().unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        let mut resolved = Vec::new();
        for recipe in host.recipes_of_type(kind).iter() {
            let Ok(parsed) = CentrifugeRecipe::parse(&recipe.id, &recipe.json.to_string()) else {
                continue;
            };
            let Ok(Some(ingredient)) = host.recipe_ingredient(&parsed.ingredient.to_string())
            else {
                continue;
            };
            resolved.push(Resolved {
                ingredient,
                recipe: parsed,
            });
        }
        *cache = Some(resolved);
    }
    look(cache.as_deref().unwrap_or(&[]))
}

/// The `oritech:centrifuge` recipe an input starts: the first whose ingredient
/// takes it (`getRecipeFor(RecipeContent.CENTRIFUGE, …)`).
fn find_centrifuge(host: &mut dyn Host, input: &ItemStack) -> Option<CentrifugeRecipe> {
    with_centrifuge_table(&CENTRIFUGE_RECIPES, host, CENTRIFUGE_RECIPE, |recipes| {
        recipes
            .iter()
            .find(|resolved| resolved.ingredient.test(host, input))
            .map(|resolved| resolved.recipe.clone())
    })
}

/// The `oritech:centrifuge_fluid` recipe an input starts while the Fluid Addon is
/// connected: the first whose ingredient takes the stack and whose fluid the tank
/// holds (`CentrifugeBlockEntity.getRecipe` → `recipeInputMatchesTank`).
fn find_centrifuge_fluid(
    host: &mut dyn Host,
    input: &ItemStack,
    tank: Option<(&str, i32)>,
    fluid_addon: bool,
) -> Option<CentrifugeRecipe> {
    with_centrifuge_table(
        &CENTRIFUGE_FLUID_RECIPES,
        host,
        CENTRIFUGE_FLUID_RECIPE,
        |recipes| {
            recipes
                .iter()
                .find(|resolved| {
                    resolved.ingredient.test(host, input)
                        && centrifuge_can_run_where(
                            &resolved.recipe,
                            tank,
                            fluid_addon,
                            |fluid, tag| fluid_in_tag(host, fluid, tag),
                        )
                })
                .map(|resolved| resolved.recipe.clone())
        },
    )
}

/// Whether any loaded centrifuge recipe (either table) names `stack`: the click's
/// "is this an input of this machine" test, the centrifuge's version of the
/// pulverizer's `find_recipe(...).is_none()` refusal.
fn centrifuge_accepts(host: &mut dyn Host, stack: &ItemStack) -> bool {
    with_centrifuge_table(&CENTRIFUGE_RECIPES, host, CENTRIFUGE_RECIPE, |recipes| {
        recipes
            .iter()
            .any(|resolved| resolved.ingredient.test(host, stack))
    }) || with_centrifuge_table(
        &CENTRIFUGE_FLUID_RECIPES,
        host,
        CENTRIFUGE_FLUID_RECIPE,
        |recipes| {
            recipes
                .iter()
                .any(|resolved| resolved.ingredient.test(host, stack))
        },
    )
}

/// The assembler's recipe cache: every `oritech:assembler` file the pin loaded,
/// parsed and with all of its ingredients resolved by the engine. A file with an
/// ingredient the engine cannot resolve is dropped here, exactly as the recipe
/// loader would have dropped it. `look` runs under the lock, so the cache is
/// loaded once and read without a second copy.
fn with_assembler_recipes<R>(
    host: &dyn Host,
    look: impl FnOnce(&[MultiResolved<AssemblerRecipe>]) -> R,
) -> R {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = ASSEMBLER_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        let table = multi_table(host, ASSEMBLER_RECIPE, |id, json| {
            AssemblerRecipe::parse(id, json).ok().map(|recipe| {
                let ingredients = recipe.ingredients.clone();
                (recipe, ingredients)
            })
        });
        *cache = Some(table);
    }
    look(cache.as_deref().unwrap_or(&[]))
}

/// The assembler recipe the four input slots can pay for, with the slots one
/// craft drains (`OritechRecipe.complexMatch` → `MachineBlockEntity.craftItem`).
/// The first recipe in the table's order that matches wins, as `getRecipeFor`
/// answers.
fn assembler_plan(
    host: &mut dyn Host,
    items: &[Option<ItemStack>],
) -> Option<(AssemblerRecipe, Vec<usize>)> {
    let stacks: Vec<Option<ItemStack>> = (0..ASSEMBLER_INPUTS)
        .map(|slot| items.get(slot).cloned().flatten())
        .collect();
    let counts: Vec<u32> = stacks
        .iter()
        .map(|stack| stack.as_ref().map_or(0, ItemStack::count))
        .collect();
    if counts.iter().all(|count| *count == 0) {
        return None;
    }
    with_assembler_recipes(host, |recipes| {
        recipes.iter().find_map(|resolved| {
            let fits: Vec<Vec<bool>> = resolved
                .ingredients
                .iter()
                .map(|ingredient| {
                    stacks
                        .iter()
                        .map(|stack| {
                            stack
                                .as_ref()
                                .is_some_and(|stack| ingredient.test(host, stack))
                        })
                        .collect()
                })
                .collect();
            craft_plan(&counts, &fits).map(|plan| (resolved.recipe.clone(), plan))
        })
    })
}

/// Whether any loaded assembler recipe names `stack` in one of its ingredients:
/// the click's "is this an input of this machine" test, the assembler's version
/// of the pulverizer's `find_recipe(...).is_none()` refusal.
fn assembler_accepts(host: &mut dyn Host, stack: &ItemStack) -> bool {
    with_assembler_recipes(host, |recipes| {
        recipes.iter().any(|resolved| {
            resolved
                .ingredients
                .iter()
                .any(|ingredient| ingredient.test(host, stack))
        })
    })
}

// ---------------------------------------------------------------------------
// Slice 10: the Foundry (`oritech:foundry_block`)
// ---------------------------------------------------------------------------

/// The foundry's parsed table: two resolved ingredients per recipe, cached the
/// same way the assembler's is.
fn with_foundry_recipes<R>(
    host: &dyn Host,
    look: impl FnOnce(&[MultiResolved<FoundryRecipe>]) -> R,
) -> R {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = FOUNDRY_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        let table = multi_table(host, FOUNDRY_RECIPE, |id, json| {
            FoundryRecipe::parse(id, json).ok().map(|recipe| {
                let ingredients = recipe.ingredients.clone();
                (recipe, ingredients)
            })
        });
        *cache = Some(table);
    }
    look(cache.as_deref().unwrap_or(&[]))
}

/// The foundry recipe the two input slots can pay for, with the slots one craft
/// drains (`OritechRecipe.complexMatch` → `MachineBlockEntity.craftItem`). The
/// first recipe in the table's order that matches wins, as `getRecipeFor`
/// answers, and the pair is not slot-bound.
/// The `oritech:grinder` recipe an input starts: the first whose ingredient
/// takes it (`getRecipeFor(RecipeContent.GRINDER, …)`).
fn find_grinder(host: &mut dyn Host, input: &ItemStack) -> Option<GrinderRecipe> {
    cached_recipe(
        &GRINDER_RECIPES,
        host,
        GRINDER_RECIPE,
        |id, json| {
            let recipe = GrinderRecipe::parse(id, json).ok()?;
            let ingredient = recipe.ingredient.to_string();
            Some((recipe, ingredient))
        },
        input,
    )
}

/// Whether any loaded grinder recipe names `stack`: the click's refusal rule.
fn grinder_accepts(host: &mut dyn Host, stack: &ItemStack) -> bool {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = GRINDER_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        let mut resolved = Vec::new();
        for recipe in host.recipes_of_type(GRINDER_RECIPE).iter() {
            let Ok(parsed) = GrinderRecipe::parse(&recipe.id, &recipe.json.to_string()) else {
                continue;
            };
            let Ok(Some(ingredient)) = host.recipe_ingredient(&parsed.ingredient.to_string())
            else {
                continue;
            };
            resolved.push(Resolved {
                ingredient,
                recipe: parsed,
            });
        }
        *cache = Some(resolved);
    }
    cache
        .as_ref()
        .is_some_and(|recipes| recipes.iter().any(|r| r.ingredient.test(host, stack)))
}

// ---------------------------------------------------------------------------
// Slice 12: the Atomic Forge (`oritech:atomic_forge_block`)
// ---------------------------------------------------------------------------

/// The cached `oritech:atomic_forge` table. A file whose ingredient the engine
/// cannot resolve is dropped, exactly as the assembler's multi-ingredient table does.
fn with_atomic_recipes<R>(
    host: &dyn Host,
    look: impl FnOnce(&[MultiResolved<AtomicForgeRecipe>]) -> R,
) -> R {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = ATOMIC_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        *cache = Some(multi_table(host, ATOMIC_RECIPE, |id, json| {
            AtomicForgeRecipe::parse(id, json).ok().map(|recipe| {
                let ingredients = recipe.ingredients.clone();
                (recipe, ingredients)
            })
        }));
    }
    look(cache.as_deref().unwrap_or(&[]))
}

/// The Atomic Forge recipe the three input slots can pay for, with the slots one
/// craft drains (`OritechRecipe.complexMatch`, the assembler's multiset rule).
fn atomic_plan(
    host: &mut dyn Host,
    items: &[Option<ItemStack>],
) -> Option<(AtomicForgeRecipe, Vec<usize>)> {
    let stacks: Vec<Option<ItemStack>> = (0..ATOMIC_INPUTS)
        .map(|slot| items.get(slot).cloned().flatten())
        .collect();
    let counts: Vec<u32> = stacks
        .iter()
        .map(|stack| stack.as_ref().map_or(0, ItemStack::count))
        .collect();
    if counts.iter().all(|count| *count == 0) {
        return None;
    }
    with_atomic_recipes(host, |recipes| {
        recipes.iter().find_map(|resolved| {
            let fits: Vec<Vec<bool>> = resolved
                .ingredients
                .iter()
                .map(|ingredient| {
                    stacks
                        .iter()
                        .map(|stack| {
                            stack
                                .as_ref()
                                .is_some_and(|stack| ingredient.test(host, stack))
                        })
                        .collect()
                })
                .collect();
            craft_plan(&counts, &fits).map(|plan| (resolved.recipe.clone(), plan))
        })
    })
}

/// Whether any loaded atomic-forge recipe names `stack`: the right click's refusal.
fn atomic_accepts(host: &mut dyn Host, stack: &ItemStack) -> bool {
    with_atomic_recipes(host, |recipes| {
        recipes.iter().any(|resolved| {
            resolved
                .ingredients
                .iter()
                .any(|ingredient| ingredient.test(host, stack))
        })
    })
}

/// `MachineBlockEntity.canOutputRecipe` over the one output slot.
fn atomic_output_fits(host: &mut dyn Host, items: &[Option<ItemStack>], result: &RecipeResult) -> bool {
    let output = items
        .get(ATOMIC_OUTPUT)
        .and_then(Option::as_ref)
        .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
    output_fits(
        output.as_ref().map(|(id, count)| (id.as_str(), *count)),
        result,
        max_stack(host, &result.item),
    )
}

/// `MachineBlockEntity.craftItem` for the Atomic Forge: one item out of each
/// planned input slot, then the result into the one output. Inputs leave before
/// the output is granted, the order every machine in this port uses.
fn finish_atomic(
    host: &mut dyn Host,
    items: &mut [Option<ItemStack>],
    plan: &[usize],
    recipe: &AtomicForgeRecipe,
) {
    for slot in plan {
        if !consume_one(items, *slot) {
            return;
        }
    }
    grow_output(host, items, ATOMIC_OUTPUT, &recipe.result);
}

/// One server tick of the Atomic Forge. The eight-core assembly gate and the
/// recipe-sized full-buffer gate both live ahead of any input consumption: a
/// charge of `rate × time − 1` spends nothing and takes nothing.
pub(crate) fn tick_atomic(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != ATOMIC_SLOTS;
    if resized {
        items.resize(ATOMIC_SLOTS, None);
    }
    let (disabled, flag_moved) = redstone_gate(host, level, ATOMIC, pos, nbt);
    let before = atomic_state(nbt, ATOMIC_ACTIVE_CHARGE);
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut step = Step::Idle;
    if saved.assembly.assembled && !disabled {
        let plan = atomic_plan(host, items);
        let charge = plan
            .as_ref()
            .map_or(0, |(recipe, _)| atomic_forge_charge(recipe.time));
        let can_craft = plan
            .as_ref()
            .is_some_and(|(recipe, _)| atomic_output_fits(host, items, &recipe.result));
        step = saved.machine.tick(charge, can_craft);
        if let Some((recipe, _)) = plan.as_ref() {
            saved.machine.recipe = recipe.id.clone();
        }
        if step == Step::Finished
            && let Some((recipe, slots)) = plan.as_ref()
        {
            finish_atomic(host, items, slots, recipe);
        }
    }
    store_atomic(nbt, &saved);
    resized || flag_moved || step != Step::Idle || saved != before
}

fn foundry_plan(
    host: &mut dyn Host,
    items: &[Option<ItemStack>],
) -> Option<(FoundryRecipe, Vec<usize>)> {
    let stacks: Vec<Option<ItemStack>> = (0..FOUNDRY_INPUTS)
        .map(|slot| items.get(slot).cloned().flatten())
        .collect();
    let counts: Vec<u32> = stacks
        .iter()
        .map(|stack| stack.as_ref().map_or(0, ItemStack::count))
        .collect();
    if counts.iter().all(|count| *count == 0) {
        return None;
    }
    with_foundry_recipes(host, |recipes| {
        recipes.iter().find_map(|resolved| {
            let fits: Vec<Vec<bool>> = resolved
                .ingredients
                .iter()
                .map(|ingredient| {
                    stacks
                        .iter()
                        .map(|stack| {
                            stack
                                .as_ref()
                                .is_some_and(|stack| ingredient.test(host, stack))
                        })
                        .collect()
                })
                .collect();
            craft_plan(&counts, &fits).map(|plan| (resolved.recipe.clone(), plan))
        })
    })
}

/// Whether any loaded foundry recipe names `stack`: the click's "is this an
/// input of this machine" test.
fn foundry_accepts(host: &mut dyn Host, stack: &ItemStack) -> bool {
    with_foundry_recipes(host, |recipes| {
        recipes.iter().any(|resolved| {
            resolved
                .ingredients
                .iter()
                .any(|ingredient| ingredient.test(host, stack))
        })
    })
}

/// Whether a foundry recipe's result still fits the one output slot
/// (`canOutputRecipe` over a one-slot output view).
fn foundry_output_fits(
    host: &mut dyn Host,
    items: &[Option<ItemStack>],
    result: &RecipeResult,
) -> bool {
    let output = items
        .get(FOUNDRY_OUTPUT)
        .and_then(Option::as_ref)
        .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
    output_fits(
        output.as_ref().map(|(id, count)| (id.as_str(), *count)),
        result,
        max_stack(host, &result.item),
    )
}

/// `MachineBlockEntity.craftItem` for the foundry: one item out of each slot the
/// plan names, then the result into the one output slot. The items leave before
/// the output is granted, the order every machine in this port uses.
fn finish_foundry(
    host: &mut dyn Host,
    items: &mut [Option<ItemStack>],
    plan: &[usize],
    recipe: &FoundryRecipe,
) {
    for slot in plan {
        if !consume_one(items, *slot) {
            return;
        }
    }
    grow_output(host, items, FOUNDRY_OUTPUT, &recipe.result);
}

/// One server tick of the Foundry: the assembler's assembly gate (three cores at
/// the controller's own offsets), then one `oritech:foundry` alloy from the two
/// input slots. A finished craft takes one item per ingredient and grants the
/// recipe's result into the one output slot.
pub(crate) fn tick_foundry(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != FOUNDRY_SLOTS;
    if resized {
        items.resize(FOUNDRY_SLOTS, None);
    }
    let (addons, speed, cost, mut burst) =
        addon_tick(host, level, FOUNDRY, pos, nbt, FOUNDRY_PROFILE);
    let (disabled, flag_moved) = redstone_gate(host, level, FOUNDRY, pos, nbt);
    let capacity = addons.capacity(FOUNDRY_CAPACITY);
    let before = foundry_state(nbt, capacity);
    let before_burst = burst;
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut step = Step::Idle;
    if saved.assembly.assembled && !disabled {
        // `getRecipe()` → `complexMatch`: the first alloy the two slots can pay
        // for, then `canOutputRecipe` for the one output slot.
        let candidate = foundry_plan(host, items);
        let work = candidate.as_ref().and_then(|(recipe, _)| {
            foundry_output_fits(host, items, &recipe.result).then_some(Work {
                id: &recipe.id,
                time: processing_ticks(recipe.time, speed),
            })
        });
        step = saved.machine.tick_with(work, cost);
        if step == Step::Finished
            && let Some((recipe, plan)) = candidate.as_ref()
        {
            finish_foundry(host, items, plan, recipe);
            // `UpgradableMachineBlockEntity.craftItem`'s chamber loop: another
            // matching pair and output room means one more craft.
            for _ in 0..addons.chambers {
                let Some((next, next_plan)) = foundry_plan(host, items) else {
                    break;
                };
                if next.id != recipe.id || !foundry_output_fits(host, items, &next.result) {
                    break;
                }
                finish_foundry(host, items, &next_plan, &next);
            }
        }
    }
    if matches!(step, Step::Working | Step::Finished) {
        burst.spend(addons.burst_ticks);
    }
    burst.recharge(addons.burst_ticks);
    store_foundry(nbt, &saved);
    store_burst(nbt, burst);
    resized || flag_moved || step != Step::Idle || saved != before || burst != before_burst
}

// Slice 11: the Fragment Forge (`oritech:fragment_forge_block`, recipe type
// `oritech:grinder`). The last item-only processing machine: one input, three
// outputs, seven cores, 256 FE a tick — and the jar's only survival route to
// raw nickel, which the powered furnace smelts into the ingot the components need.

/// One server tick of the Fragment Forge: the seven-core assembly gate, then one
/// `oritech:grinder` craft from the one input slot into three output slots. The
/// completion is planned before anything is taken, so a result without room
/// leaves the input and the FE exactly where they were.
pub(crate) fn tick_grinder(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != GRINDER_SLOTS;
    if resized {
        items.resize(GRINDER_SLOTS, None);
    }
    let (addons, speed, cost, mut burst) =
        addon_tick(host, level, GRINDER, pos, nbt, GRINDER_PROFILE);
    let (disabled, flag_moved) = redstone_gate(host, level, GRINDER, pos, nbt);
    let capacity = addons.capacity(GRINDER_CAPACITY);
    let before = grinder_state(nbt, capacity);
    let before_burst = burst;
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut step = Step::Idle;
    if saved.assembly.assembled && !disabled {
        let input = items[INPUT_SLOT].clone();
        let recipe = input.as_ref().and_then(|stack| find_grinder(host, stack));
        let work = recipe.as_ref().and_then(|recipe| {
            let outputs = grinder_outputs(host, items);
            grinder_output_fits(&recipe.results, grinder_output_refs(&outputs), |item| {
                max_stack(&*host, item)
            })
            .then_some(Work {
                id: &recipe.id,
                time: processing_ticks(recipe.time, speed),
            })
        });
        step = saved.machine.tick_with(work, cost);
        if step == Step::Finished
            && let Some(recipe) = recipe.as_ref()
        {
            finish_grinder(host, items, recipe);
            // `UpgradableMachineBlockEntity.craftItem`'s chamber loop.
            for _ in 0..addons.chambers {
                let Some(stack) = items[INPUT_SLOT].clone() else {
                    break;
                };
                let Some(next) = find_grinder(host, &stack) else {
                    break;
                };
                let outputs = grinder_outputs(host, items);
                if next.id != recipe.id
                    || !grinder_output_fits(&next.results, grinder_output_refs(&outputs), |item| {
                        max_stack(&*host, item)
                    })
                {
                    break;
                }
                finish_grinder(host, items, &next);
            }
        }
    }
    if matches!(step, Step::Working | Step::Finished) {
        burst.spend(addons.burst_ticks);
    }
    burst.recharge(addons.burst_ticks);
    store_grinder(nbt, &saved);
    store_burst(nbt, burst);
    resized || flag_moved || step != Step::Idle || saved != before || burst != before_burst
}

// Slice 15: the Deep Drill (`oritech:deep_drill_block`, recipe type
// `oritech:deep_drill`). A controller plus 26 cores, no input slot: it drills
// the resource-node blocks below it (a 3×3 scan under its front-right cell),
// one step a tick at 1,024 FE, and grants the targeted node's recipe result.

/// `DeepDrillEntity.loadOreBlocks` (`DeepDrillEntity.java:143-160`): the scan
/// centre is one block to the drill's front and one below
/// (`getCenter(-1)` = rotate (1, −1, 0)); each of its nine columns is walked
/// top-down three cells, and the first column holding a resource node —
/// upstream collects every column's node and picks one at random
/// (`craftResult`), this port takes the first in scan order, which is the same
/// drill when only one column holds a node — is the target.
fn targeted_node(host: &mut dyn Host, level: LevelRef, pos: [i32; 3]) -> Option<String> {
    let centre = offset_pos(pos, [1, -1, 0]);
    for dx in -1..=1 {
        for dz in -1..=1 {
            let column: [Option<String>; 3] = std::array::from_fn(|step| {
                block_at(
                    host,
                    level,
                    [centre[0] + dx, centre[1] - step as i32, centre[2] + dz],
                )
            });
            let refs: [Option<&str>; 3] = std::array::from_fn(|step| column[step].as_deref());
            if let Some(node) = first_node_in_column(&refs) {
                return Some(node.to_owned());
            }
        }
    }
    None
}

/// The `oritech:deep_drill` recipe the targeted node block starts: upstream
/// builds a one-item crafting inventory from the node's item and asks the
/// recipe manager (`DeepDrillEntity.craftResult`, :162-173); here the sample
/// stack is that item and the engine's ingredient test does the asking.
fn find_deep_drill(host: &mut dyn Host, target: &str) -> Option<DeepDrillRecipe> {
    let id = Identifier::parse(target).ok()?;
    let key = host.item_key(&id)?;
    let sample = ItemStack::new(key, 1)?;
    cached_recipe(
        &DEEP_DRILL_RECIPES,
        host,
        DEEP_DRILL_RECIPE,
        |id, json| {
            let recipe = DeepDrillRecipe::parse(id, json).ok()?;
            let ingredient = recipe.ingredient.to_string();
            Some((recipe, ingredient))
        },
        &sample,
    )
}

/// One server tick of the Deep Drill: the 26-core assembly gate, then one step
/// toward the targeted node's output. The node block itself is never consumed
/// (upstream's `targetedOre` stays in the world; the recipe is only sampled).
/// There are no addon slots upstream (`DeepDrillEntity` carries no addon
/// interface), so no addon or redstone gate runs here.
pub(crate) fn tick_deep_drill(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != DEEP_DRILL_SLOTS;
    if resized {
        items.resize(DEEP_DRILL_SLOTS, None);
    }
    let before = deep_drill_state(nbt, DEEP_DRILL_CAPACITY);
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let mut step = Step::Idle;
    if saved.assembly.assembled {
        let target = targeted_node(host, level, pos);
        let recipe = target
            .as_deref()
            .and_then(|node| find_deep_drill(host, node));
        let work = recipe.as_ref().and_then(|recipe| {
            let output = items
                .first()
                .and_then(Option::as_ref)
                .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
            output_fits(
                output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                &recipe.result,
                max_stack(host, &recipe.result.item),
            )
            .then_some(Work {
                id: &recipe.id,
                // The config's steps-per-ore, not the recipe file's `time: 1`:
                // upstream's entity never reads the file's time.
                time: DEEP_DRILL_STEPS_PER_ORE,
            })
        });
        step = saved.machine.tick_with(work, DEEP_DRILL_ENERGY_PER_STEP);
        if step == Step::Finished
            && let Some(recipe) = recipe.as_ref()
        {
            grow_output(host, items, 0, &recipe.result);
        }
    }
    store_deep_drill(nbt, &saved);
    resized || step != Step::Idle || saved != before
}

/// One server tick of the Enderic Laser arm: the one-core assembly gate, then
/// queue this tick's firing for `level_tick_post` (where the target block
/// entity is in the world and its buffer can be written past its insert
/// limit, the generator push's shape). The firing itself is
/// The laser arm's redstone gate: a signal at the arm itself
/// (`LaserArmBlock.neighborChanged`, `LaserArmBlock.java:92-102`) or a powered
/// Control Unit Addon in its slot (`RedstoneAddonBlock.neighborChanged`,
/// `RedstoneAddonBlock.java:54-64`) disables it (`serverTick`, `:161`). Like
/// slice 6's gate this is re-derived from the live signal every tick, so a
/// removed signal releases the arm at the next tick (deviation 2 there).
fn laser_arm_disabled(host: &mut dyn Host, level: LevelRef, pos: [i32; 3]) -> bool {
    let direct = level.has_neighbor_signal(host, pos);
    let mut connected = false;
    let mut powered = false;
    for offset in addon_slots(LASER_ARM).iter().take(MAX_ADDON_SLOTS) {
        let at = offset_pos(pos, *offset);
        if block_at(host, level, at).as_deref() == Some(REDSTONE_ADDON) {
            connected = true;
            powered |= level.has_neighbor_signal(host, at);
        }
    }
    laser_redstone_disables(direct, connected, powered)
}

/// [`fire_lasers`]; this tick only decides that one is due.
pub(crate) fn tick_laser_arm(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != LASER_ARM_SLOTS;
    if resized {
        items.resize(LASER_ARM_SLOTS, None);
    }
    let before = laser_arm_state(nbt, LASER_ARM_CAPACITY);
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let found = connected_addons(host, level, LASER_ARM, pos);
    let addons = gathered(&found);
    let firing = laser_firing_energy(addons.speed);
    saved.redstone_disabled = laser_arm_disabled(host, level, pos);
    // `serverTick` (`LaserArmBlockEntity.java:157-171`): an unassembled arm
    // returns, a redstone-disabled one holds (`:161`), and an assembled one
    // fires only with one firing's worth stored — 192 under a speed addon.
    // The firing waits for `level_tick_post` (`fire_lasers`).
    // `serverTick` (`:162-163`): with a hunter addon the arm scans for living
    // targets instead of firing at its aim, so it queues unfired-at-nothing too.
    if saved.assembly.assembled
        && !saved.redstone_disabled
        && (saved.target.is_some() || hunter_addons(&found) > 0)
        && saved.energy >= firing
    {
        queue_laser(level, pos);
    }
    store_laser_arm(nbt, &saved);
    resized || saved != before
}

/// The grinder's three output slots, as `grinder_output_fits` reads them.
fn grinder_outputs(host: &mut dyn Host, items: &[Option<ItemStack>]) -> [Option<(String, i32)>; 3] {
    let slot = |index: usize| {
        items
            .get(index)
            .and_then(Option::as_ref)
            .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))))
    };
    [
        slot(GRINDER_OUTPUT),
        slot(GRINDER_OUTPUT + 1),
        slot(GRINDER_OUTPUT + 2),
    ]
}

/// The borrowed form of the grinder's output list.
fn grinder_output_refs(outputs: &[Option<(String, i32)>; 3]) -> [Option<(&str, i32)>; 3] {
    std::array::from_fn(|index| {
        outputs[index]
            .as_ref()
            .map(|(id, count)| (id.as_str(), *count))
    })
}

/// `MachineBlockEntity.craftItem` for the grinder: decide the whole completion
/// first ([`grinder_install`]), then shrink the input and grant each result into
/// its own slot. An uninstallable result takes nothing.
fn finish_grinder(host: &mut dyn Host, items: &mut [Option<ItemStack>], recipe: &GrinderRecipe) {
    let input = items
        .get(INPUT_SLOT)
        .and_then(Option::as_ref)
        .map_or(0, count_of);
    let input = u32::try_from(input).unwrap_or(0);
    let outputs = grinder_outputs(host, items);
    let Some(install) = grinder_install(recipe, input, grinder_output_refs(&outputs), |item| {
        max_stack(&*host, item)
    }) else {
        return;
    };
    if !apply_grinder_install(items, install) {
        return;
    }
    for (index, result) in recipe.results.iter().enumerate() {
        grow_output(host, items, GRINDER_OUTPUT + index, result);
    }
}

/// Write a [`GrinderInstall`] back: the last item empties the slot (the SDK
/// represents an empty slot as `None`), a surviving stack keeps its count.
fn apply_grinder_install(items: &mut [Option<ItemStack>], install: GrinderInstall) -> bool {
    let Some(left) = install.input_left else {
        items[INPUT_SLOT] = None;
        return true;
    };
    let Some(mut stack) = items.get_mut(INPUT_SLOT).and_then(Option::take) else {
        return false;
    };
    if stack.set_count(left).is_err() {
        items[INPUT_SLOT] = Some(stack);
        return false;
    }
    items[INPUT_SLOT] = Some(stack);
    true
}

// Slice 13: the Refinery (`oritech:refinery_block`, recipe type
// `oritech:refinery`). A nine-core multiblock with four tanks — one input,
// its own output, and the two module nodes — whose finished craft drains the
// input tank and *fills the output tanks from its own tick*, writing the
// saved `fluids` list exactly as the chiller drains its tank. Module count
// scales the outputs (`calculateOutputFluids`); a module is a
// `refinery_module_block` two or three blocks above with its five cores in
// place, counted consecutively as upstream's `refreshModules` counts them.

/// The refinery's loaded table, parsed and engine-resolved, refreshed on the
/// shared recipe-cache cadence.
fn with_refinery_recipes<R>(
    host: &dyn Host,
    look: impl FnOnce(&[MultiResolved<RefineryRecipe>]) -> R,
) -> R {
    let due = RECIPE_TICKS
        .fetch_add(1, Ordering::Relaxed)
        .is_multiple_of(RECIPE_CACHE_TICKS);
    let mut cache = REFINERY_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner());
    if cache.is_none() || due {
        let table = multi_table(host, REFINERY_RECIPE, |id, json| {
            RefineryRecipe::parse(id, json).ok().map(|recipe| {
                let ingredients = recipe.ingredients.clone();
                (recipe, ingredients)
            })
        });
        *cache = Some(table);
    }
    look(cache.as_deref().unwrap_or(&[]))
}

/// How many chamber modules stand assembled on this refinery: a
/// `refinery_module_block` at +2 (then +3), each with its five cores present.
/// Upstream refreshes this every 25 ticks and stops at the first gap; here it
/// is read from the world each tick, which is the same count without the lag.
fn refinery_module_count(host: &mut dyn Host, level: LevelRef, pos: [i32; 3]) -> usize {
    let mut count = 0;
    for dy in [2, 3] {
        let module = [pos[0], pos[1] + dy, pos[2]];
        let assembled = block_at(host, level, module).is_some_and(|id| id == REFINERY_MODULE)
            && REFINERY_MODULE_CORE_OFFSETS.iter().all(|offset| {
                block_at(host, level, offset_pos(module, *offset))
                    .is_some_and(|id| core_quality(&id).is_some())
            });
        if !assembled {
            break;
        }
        count += 1;
    }
    count
}

/// The refinery recipe this tank and input slot start: the first whose fluid
/// the input tank holds (`recipeInputMatchesTank`) and whose ingredients the
/// one input slot pays for — an empty ingredient list (the lava file) matches
/// whatever the slot holds, as the recipe manager answers it.
fn refinery_plan(
    host: &mut dyn Host,
    items: &[Option<ItemStack>],
    tank0: Option<&(String, i32)>,
) -> Option<(RefineryRecipe, Vec<usize>)> {
    let input = items.get(INPUT_SLOT).cloned().flatten();
    with_refinery_recipes(host, |recipes| {
        recipes.iter().find_map(|resolved| {
            let recipe = &resolved.recipe;
            if !tank_matches_where(
                tank0.map(|(fluid, amount)| (fluid.as_str(), *amount)),
                &recipe.fluid_in,
                |fluid, tag| fluid_in_tag(host, fluid, tag),
            ) {
                return None;
            }
            let pays = resolved.ingredients.iter().all(|ingredient| {
                input
                    .as_ref()
                    .is_some_and(|stack| ingredient.test(host, stack))
            });
            pays.then_some((recipe.clone(), vec![INPUT_SLOT; resolved.ingredients.len()]))
        })
    })
}

/// Whether any loaded refinery recipe names `stack`: the click's "is this an
/// ingredient of this machine" test.
fn refinery_accepts(host: &mut dyn Host, stack: &ItemStack) -> bool {
    with_refinery_recipes(host, |recipes| {
        recipes.iter().any(|resolved| {
            resolved
                .ingredients
                .iter()
                .any(|ingredient| ingredient.test(host, stack))
        })
    })
}

/// One server tick of the Refinery: the nine-core assembly gate, then one
/// `oritech:refinery` craft — fluid in tank 0 and the input slot, fluids out
/// into tanks 1.. and the first item result (scaled) into the output slot.
pub(crate) fn tick_refinery(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    nbt: &mut Compound,
    items: &mut Vec<Option<ItemStack>>,
) -> bool {
    let resized = items.len() != REFINERY_SLOTS;
    if resized {
        items.resize(REFINERY_SLOTS, None);
    }
    let (addons, speed, cost, mut burst) =
        addon_tick(host, level, REFINERY, pos, nbt, REFINERY_PROFILE);
    let (disabled, flag_moved) = redstone_gate(host, level, REFINERY, pos, nbt);
    let capacity = addons.capacity(REFINERY_CAPACITY);
    let before = refinery_state(nbt, capacity);
    let before_burst = burst;
    let mut saved = before.clone();
    recheck_cores(host, level, pos, &mut saved.assembly);
    let modules = refinery_module_count(host, level, pos);
    let mut step = Step::Idle;
    if saved.assembly.assembled && !disabled {
        let candidate = refinery_plan(host, items, saved.tanks[0].as_ref());
        let work = candidate.as_ref().and_then(|(recipe, _)| {
            let outputs = refinery_outputs(&recipe.fluid_outs, modules);
            let result_fits = match recipe.results.first() {
                None => true,
                Some(first) => {
                    let scaled = RecipeResult {
                        item: first.item.clone(),
                        count: first
                            .count
                            .saturating_mul(refinery_item_multiplier(&recipe.fluid_outs, modules)),
                    };
                    let output = items
                        .get(OUTPUT_ONE)
                        .and_then(Option::as_ref)
                        .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), count_of(stack))));
                    output_fits(
                        output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                        &scaled,
                        max_stack(host, &scaled.item),
                    )
                }
            };
            (refinery_can_output(&outputs, &saved.tanks) && result_fits).then_some(Work {
                id: &recipe.id,
                time: processing_ticks(recipe.time, speed),
            })
        });
        step = saved.machine.tick_with(work, cost);
        if step == Step::Finished
            && let Some((recipe, plan)) = candidate.as_ref()
        {
            finish_refinery(host, &mut saved, items, plan, recipe, modules);
        }
    }
    if matches!(step, Step::Working | Step::Finished) {
        burst.spend(addons.burst_ticks);
    }
    burst.recharge(addons.burst_ticks);
    store_refinery(nbt, &saved);
    store_burst(nbt, burst);
    resized || flag_moved || step != Step::Idle || saved != before || burst != before_burst
}

/// `RefineryBlockEntity.craftItem` + `craftFluids`: the input item leaves,
/// the input tank drains by the recipe's amount, the scaled outputs fill
/// tanks 1.., and the first item result (scaled by the module rule) is
/// granted. The fluid re-check is the same rule the pick used.
fn finish_refinery(
    host: &mut dyn Host,
    saved: &mut RefinerySaved,
    items: &mut [Option<ItemStack>],
    plan: &[usize],
    recipe: &RefineryRecipe,
    modules: usize,
) {
    let Some((fluid, amount)) = saved.tanks[0].clone() else {
        return;
    };
    if !tank_matches_where(
        Some((fluid.as_str(), amount)),
        &recipe.fluid_in,
        |fluid, tag| fluid_in_tag(host, fluid, tag),
    ) {
        return;
    }
    for slot in plan {
        if !consume_one(items, *slot) {
            return;
        }
    }
    saved.tanks[0] = after_draining(amount, recipe.fluid_in.amount).map(|left| (fluid, left));
    refinery_add_outputs(
        &mut saved.tanks,
        &refinery_outputs(&recipe.fluid_outs, modules),
    );
    if let Some(first) = recipe.results.first() {
        let scaled = RecipeResult {
            item: first.item.clone(),
            count: first
                .count
                .saturating_mul(refinery_item_multiplier(&recipe.fluid_outs, modules)),
        };
        grow_output(host, items, OUTPUT_ONE, &scaled);
    }
}

// ---------------------------------------------------------------------------
// The generator's energy push
// ---------------------------------------------------------------------------

/// Generator positions queued for an energy push, by level. A ticked block
/// entity is out of the world during its own tick, so the push happens at
/// `level_tick_post`, where both machines are in the world again.
static PUSH: Mutex<Vec<(LevelRef, [i32; 3])>> = Mutex::new(Vec::new());

fn queue_push(level: LevelRef, pos: [i32; 3]) {
    let mut queue = PUSH.lock().unwrap_or_else(|poison| poison.into_inner());
    if !queue
        .iter()
        .any(|(queued, at)| *queued == level && *at == pos)
    {
        queue.push((level, pos));
    }
}

/// Laser arms queued for a firing at `level_tick_post`, by level: the arm's
/// own block entity is out of the world during its tick, so — like the
/// generator push — the transfer waits for where both blocks are in the world.
static LASER_PUSH: Mutex<Vec<(LevelRef, [i32; 3])>> = Mutex::new(Vec::new());

fn queue_laser(level: LevelRef, pos: [i32; 3]) {
    let mut queue = LASER_PUSH
        .lock()
        .unwrap_or_else(|poison| poison.into_inner());
    if !queue
        .iter()
        .any(|(queued, at)| *queued == level && *at == pos)
    {
        queue.push((level, pos));
    }
}

/// One hunter firing (`fireAtLivingEntities`, `LaserArmBlockEntity.java:189-207`;
/// `LaserArmEntityBehavior.fireAtEntity`, `:34-45`): the nearest valid hostile
/// around the arm's head — alive, a `Monster` (the shipped `HOSTILE_ONLY`
/// mode's `Enemy` side, `:353-354`), visible, unseen-by-nothing-solid between
/// head and eyes (`canSee`, `:329-342`), and closer than `hunterRange`
/// (`validTarget`, `:344-346`) — takes the speed-scaled lightning damage on
/// every tenth tick, and the arm pays the whole firing either way. Answers
/// whether a firing was paid for; no valid target pays nothing.
#[allow(
    clippy::too_many_arguments,
    reason = "the arm's own firing reads the same six facts as mine_block"
)]
fn fire_hunter(
    host: &mut dyn ServerHost,
    level: LevelRef,
    entity: &mod_api::BlockEntityRef,
    saved: &mut LaserArmSaved,
    pos: [i32; 3],
    addons: &Addons,
    hunters: i32,
) -> bool {
    let firing = laser_firing_energy(addons.speed);
    if saved.energy < firing {
        return false;
    }
    let range = laser_hunter_range(hunters);
    let head = [
        f64::from(pos[0]) + 0.5,
        f64::from(pos[1]) + 0.5,
        f64::from(pos[2]) + 0.5,
    ];
    let box_min = [head[0] - range, head[1] - range, head[2] - range];
    let box_max = [head[0] + range, head[1] + range, head[2] + range];
    let mut candidates: Vec<mod_api::EntityRef> = Vec::new();
    if level
        .visit_entities_in(host, box_min, box_max, &mut |entity| {
            candidates.push(entity);
            core::ops::ControlFlow::Continue(())
        })
        .is_err()
    {
        return false;
    }
    let mut valid: Vec<(f64, mod_api::EntityRef)> = Vec::new();
    for candidate in candidates {
        let Some(living) = host.living(candidate) else {
            continue;
        };
        if living.alive(host) != Some(true)
            || candidate.classification(host) != Some(MobCategory::Monster)
            || candidate.is_invisible(host) == Some(true)
        {
            continue;
        }
        let Some(distance) = candidate.distance_to_sqr(host, head) else {
            continue;
        };
        if distance.partial_cmp(&(range * range)) != Some(std::cmp::Ordering::Less) {
            continue;
        }
        let Some(eyes) = candidate.eye_position(host) else {
            continue;
        };
        // `canSee` (`:339`) starts its ray 1.5 blocks out from the head:
        // the head sits inside the arm's own cell, and a clip from there
        // stops on the arm block itself, so nothing would ever be in sight.
        let delta = [eyes[0] - head[0], eyes[1] - head[1], eyes[2] - head[2]];
        let dist = (delta[0] * delta[0] + delta[1] * delta[1] + delta[2] * delta[2]).sqrt();
        let skip = (dist * 0.4).min(1.5);
        let from = if dist.is_finite() && dist > 0.0 {
            [
                head[0] + delta[0] / dist * skip,
                head[1] + delta[1] / dist * skip,
                head[2] + delta[2] / dist * skip,
            ]
        } else {
            head
        };
        if level.line_of_sight(host, from, eyes) != Some(true) {
            continue;
        }
        valid.push((distance, candidate));
    }
    valid.sort_by(|left, right| left.0.total_cmp(&right.0));
    let Some((_, target)) = valid.first().copied() else {
        return false;
    };
    let game_time = level.game_time(host).unwrap_or(0);
    if laser_hunter_damage_due(game_time) {
        let _ = target.hurt(
            host,
            "minecraft:lightning_bolt",
            laser_hunter_damage_tick(addons.speed),
            None,
            None,
        );
    }
    let mut patch = Compound::new();
    write_int(&mut patch, KEY_ENERGY, (saved.energy - firing).max(0));
    let _ = entity.merge_data(host, patch);
    saved.energy = (saved.energy - firing).max(0);
    true
}

/// One budding firing (`energizeBuddingBehavior.fireAtBlock`,
/// `LaserArmBlockBehavior.java:111-125`): random-tick the aimed budding block
/// and pay the firing, except every fortieth tick, which resets the target
/// instead — no shot, no cost. Answers whether a firing was paid for.
fn energize_budding(
    host: &mut dyn ServerHost,
    level: LevelRef,
    entity: &mod_api::BlockEntityRef,
    saved: &mut LaserArmSaved,
    target: [i32; 3],
    firing: i32,
) -> bool {
    if saved.energy < firing {
        return false;
    }
    let game_time = level.game_time(host).unwrap_or(0);
    if !laser_energize_due(game_time) {
        return false;
    }
    if !level.block_random_tick(host, target) {
        return false;
    }
    let mut patch = Compound::new();
    write_int(&mut patch, KEY_ENERGY, (saved.energy - firing).max(0));
    let _ = entity.merge_data(host, patch);
    saved.energy = (saved.energy - firing).max(0);
    true
}

/// The sample tool a mining finish breaks the block with
/// (`DestroyerBlockEntity.getSilkTouchDrops` / `getLootDrops`, `:251-278`):
/// one netherite pickaxe carrying the fitted enchantment, or `None` — the
/// empty tool upstream's unfitted branch passes (`:238`) — when no silk or
/// yield addon is fitted. The enchantments ride the stack's
/// `minecraft:enchantments` component (`{id: level}`, the shape
/// `actuallyadditions`' disenchanting lens writes), and the pin's loot roll
/// reads the tool's enchantment levels from exactly that component.
fn laser_tool(host: &mut dyn Host, silk_touch: bool, yield_addons: i32) -> Option<ItemStack> {
    let (enchantment, level) = laser_drop_enchant(silk_touch, yield_addons)?;
    let id = Identifier::parse("minecraft:netherite_pickaxe").ok()?;
    let key = host.item_key(&id)?;
    let mut levels = Compound::new();
    levels.insert(enchantment.into(), Tag::Int(i32::try_from(level).ok()?));
    let component = ComponentId::new("minecraft:enchantments")?;
    ItemResource::of(&ItemStack::of(key))
        .with_component(host, &component, Tag::Compound(levels))
        .ok()?
        .to_stack(1)
}

/// The `age` of the block at `pos`, when it has one and it parses
/// (`BlockStates::property`): the crop filter's only state read.
fn block_age(host: &mut dyn Host, level: LevelRef, pos: [i32; 3]) -> Option<i32> {
    level
        .block_property(host, pos, "age")
        .and_then(|age| age.parse().ok())
}

/// Whether `pos` may enter or leave the quarry queue: a real minable block
/// in range that the crop filter does not refuse (`trySetNewTarget`'s range
/// and hardness tests, `:535-539`, at pop time `:295-300`, plus the crop
/// branch the behaviour runs before mining, `LaserArmBlockBehavior.java:31`).
fn laser_cell_ok(
    host: &mut dyn Host,
    level: LevelRef,
    arm: [i32; 3],
    pos: [i32; 3],
    crop_filter: bool,
) -> bool {
    if pos == arm || !laser_in_range(arm, pos) {
        return false;
    }
    let Some(name) = block_at(host, level, pos) else {
        return false;
    };
    let Some(state) = level.block_state(host, pos) else {
        return false;
    };
    if !laser_minable(&name, host.block_states().destroy_speed(state)) {
        return false;
    }
    let age = state
        .property(&host.block_states(), "age")
        .ok()
        .flatten()
        .and_then(|age| age.parse().ok());
    !laser_crop_skips(crop_filter, &name, age)
}

/// One mining firing at a target with no FE buffer
/// (`LaserArmBlockBehavior.fireAtBlock:50-53`): read the block's hardness
/// (`BlockStates::destroy_speed`), refuse what [`laser_minable`] refuses,
/// advance one [`laser_mining_step`]. On a finish the block is destroyed
/// through the pin's one drop path with the fitted `tool` (upstream's silk,
/// fortune or empty sample tool, `:233-239`) and the collected stacks go
/// into the arm's three slots discarding overflow (`:249-252`); the arm then
/// pays the whole firing (`:181-183`), keeps the overshoot progress
/// (`:226`), and aims at the next queued quarry cell (`:263`).
#[allow(
    clippy::too_many_arguments,
    reason = "the arm's own firing reads the same facts as fire_hunter"
)]
fn mine_block(
    host: &mut dyn ServerHost,
    level: LevelRef,
    entity: &mod_api::BlockEntityRef,
    saved: &mut LaserArmSaved,
    arm: [i32; 3],
    target: [i32; 3],
    target_name: &str,
    addons: &Addons,
    tool: Option<ItemStack>,
    crop_filter: bool,
) {
    let Some(state) = level.block_state(host, target) else {
        return;
    };
    let hardness = host.block_states().destroy_speed(state);
    if !laser_minable(target_name, hardness) {
        return;
    }
    let Some(hardness) = hardness else {
        return;
    };
    let firing = laser_firing_energy(addons.speed);
    let reached = saved.mining_progress.saturating_add(firing.max(0));
    let step = laser_mining_step(
        saved.mining_progress,
        hardness,
        saved.energy,
        firing,
        addons.efficiency,
    );
    if step.cost == 0 {
        return;
    }
    if step.finished {
        let Ok(Some(drops)) = level.destroy_block(host, target, true, tool.as_ref(), None, true) else {
            // Nothing broke (a refused write): the firing is not paid for
            // and the reached progress is kept, as if the block still stood.
            saved.mining_progress = reached;
            let mut patch = Compound::new();
            write_int(&mut patch, KEY_MINING_PROGRESS, saved.mining_progress);
            let _ = entity.merge_data(host, patch);
            return;
        };
        insert_drops(host, entity, drops);
        // `findNextBlockBreakTarget` after the finish (`:263`): pop the
        // queue (upstream `:295-300`) to the next cell that still holds a
        // minable, unrefused block; cells emptied or refused since the scan
        // are passed over, as upstream's `trySetNewTarget` refuses them.
        while !saved.pending_area.is_empty() {
            let next = saved.pending_area.remove(0);
            if laser_cell_ok(host, level, arm, next, crop_filter) {
                saved.target = Some(next);
                break;
            }
        }
    }
    saved.mining_progress = step.progress;
    let mut patch = Compound::new();
    write_int(&mut patch, KEY_ENERGY, (saved.energy - step.cost).max(0));
    write_int(&mut patch, KEY_MINING_PROGRESS, saved.mining_progress);
    if step.finished {
        if let Some(pos) = saved.target {
            patch.insert(
                KEY_TARGET.into(),
                Tag::List(pos.iter().map(|value| Tag::Int(*value)).collect()),
            );
        }
        write_area_patch(&mut patch, saved);
    }
    let _ = entity.merge_data(host, patch);
}

/// Insert mined stacks into the arm's three slots
/// (`inventory.insert(stack, false)`, `:251`): each goes to the first empty
/// slot or the matching partial stack ([`insert_slot`]), and what does not
/// fit is discarded, as upstream discards it.
fn insert_drops(
    host: &mut dyn ServerHost,
    entity: &mod_api::BlockEntityRef,
    drops: Vec<ItemStack>,
) {
    for stack in drops {
        let id = stack.item().id(host);
        let limit = u32::try_from(max_stack(host, id.unwrap_or("")).max(0)).unwrap_or(0);
        let held: Vec<Option<(String, u32)>> = (0..LASER_ARM_SLOTS)
            .map(|slot| {
                entity
                    .item_slot(host, u32::try_from(slot).unwrap_or(0))
                    .ok()
                    .flatten()
                    .and_then(|held| held.item().id(host).map(|id| (id.to_owned(), held.count())))
            })
            .collect();
        let borrowed: Vec<Option<(&str, u32)>> = held
            .iter()
            .map(|held| held.as_ref().map(|(id, count)| (id.as_str(), *count)))
            .collect();
        let Some(slot) = insert_slot(&borrowed, id.unwrap_or(""), limit) else {
            continue;
        };
        let room = match &held[slot] {
            None => limit,
            Some((_, count)) => limit.saturating_sub(*count),
        };
        let inserted = room.min(stack.count());
        if inserted == 0 {
            continue;
        }
        let total = match &held[slot] {
            None => inserted,
            Some((_, count)) => count.saturating_add(inserted),
        };
        let mut placed = stack;
        placed.set_count(total).ok();
        let _ = host.transaction(|host, tx| -> Result<u32, ()> {
            if entity
                .set_item_slot(host, tx, u32::try_from(slot).unwrap_or(0), Some(placed))
                .is_ok()
            {
                let _ = entity.set_changed(host);
            }
            Ok(inserted)
        });
    }
}

/// Fire every queued laser arm once, at `level_tick_post` after the
/// generators have pushed: read the arm's saved aim and buffer, read the
/// target's buffer, and move one firing's worth through the pure
/// [`laser_transfer`] rule — past the target's insert limit for a registered
/// consumer (the Deep Drill, the Atomic Forge), within it for any other
/// machine this package declares a buffer for. The drill's limit cannot be
/// honoured through the capability (a 0 insert takes nothing,
/// `native_energy.rs`'s `insert_amount`), so the write is the target's saved
/// `energy` int through `merge_data` — upstream's `insertIgnoringLimit` on
/// the same buffer.
fn fire_lasers(host: &mut dyn ServerHost, level: LevelRef, arms: Vec<[i32; 3]>) {
    for pos in arms {
        let Some(name) = block_at(host, level, pos) else {
            continue;
        };
        if name != LASER_ARM {
            continue;
        }
        let Some(entity) = host.block_entity(level, pos) else {
            continue;
        };
        let Some(nbt) = entity.data(host) else {
            continue;
        };
        let mut saved = laser_arm_state(&nbt, LASER_ARM_CAPACITY);
        recheck_cores(host, level, pos, &mut saved.assembly);
        if !saved.assembly.assembled {
            continue;
        }
        // Re-derived here as well as in the arm's tick: a signal that landed
        // after the firing queued must not be spent on.
        if laser_arm_disabled(host, level, pos) {
            continue;
        }
        let found = connected_addons(host, level, LASER_ARM, pos);
        let addons = gathered(&found);
        let firing = laser_firing_energy(addons.speed);
        // `serverTick` (`:162-163`): a hunter addon makes the arm fire at
        // living targets instead of its aimed block, aim or no aim.
        let hunters = hunter_addons(&found);
        if hunters > 0 {
            fire_hunter(host, level, &entity, &mut saved, pos, &addons, hunters);
            continue;
        }
        let Some(target) = saved.target else {
            continue;
        };
        // `trySetNewTarget` (`:535-539`): air and anything past the range is
        // never fired at; the arm itself is no target either.
        if target == pos || !laser_in_range(pos, target) {
            continue;
        }
        let Some(target_name) = block_at(host, level, target) else {
            continue;
        };
        if target_name == "minecraft:air" {
            continue;
        }
        // The crop filter refuses before every other branch
        // (`LaserArmBlockBehavior.java:31-32`): no firing is paid for, no
        // progress moves, and the immature crop stands. Upstream then scans
        // for its next target; this port's aim has no rescan (slice 18), so
        // the arm holds its aim until the crop matures or is re-aimed.
        // The four counters (`:468-502`): a fitted combi's stored tally
        // replaces the plain fitted counts in all four at once; the arm's
        // single slot makes the combi the first and only addon by
        // construction.
        let combi = found
            .contains(&Some(COMBI_ADDON))
            .then(|| combi_data_at(host, level, pos));
        let counters = laser_counters(
            addon_count(&found, QUARRY_ADDON),
            addon_count(&found, YIELD_ADDON),
            found.contains(&Some(CROP_FILTER_ADDON)),
            found.contains(&Some(SILK_ADDON)),
            combi.as_ref(),
        );
        let crop_filter = counters.crop_filter;
        if laser_crop_skips(crop_filter, &target_name, block_age(host, level, target)) {
            continue;
        }
        let Some(buffer) = battery(&target_name) else {
            // No FE buffer to feed: a `laser_accelerated` budding block is
            // energized instead of mined (`LaserArmBlockBehavior.java:42-44`),
            // and anything else falls through to block breaking (`:50-53`) —
            // slice 18.
            if laser_accelerated(&target_name) {
                energize_budding(host, level, &entity, &mut saved, target, firing);
                continue;
            }
            // The quarry queue for this aim, built once on the first mining
            // firing (`findNextBlockBreakTarget`, `:311-314`): the half-open
            // cube around the aim, minable cells only, nearest the arm
            // first (`:408`). The centre itself is already the aim.
            if !saved.area_built {
                saved.area_built = true;
                let scan = laser_scan_distance(counters.area_size, pos, target);
                if scan > 1 {
                    let mut cells: Vec<[i32; 3]> = laser_area_offsets(scan)
                        .into_iter()
                        .map(|offset| offset_pos(target, offset))
                        .filter(|cell| laser_cell_ok(host, level, pos, *cell, crop_filter))
                        .collect();
                    cells.sort_by_key(|cell| {
                        cell.iter()
                            .zip(pos.iter())
                            .map(|(from, to)| i64::from(*from - *to).abs())
                            .sum::<i64>()
                    });
                    saved.pending_area = cells;
                }
                let mut patch = Compound::new();
                write_area_patch(&mut patch, &saved);
                let _ = entity.merge_data(host, patch);
            }
            let tool = laser_tool(host, counters.silk_touch, counters.yield_addons);
            mine_block(
                host,
                level,
                &entity,
                &mut saved,
                pos,
                target,
                &target_name,
                &addons,
                tool,
                crop_filter,
            );
            continue;
        };
        // The two registered consumers take the firing past their limits
        // (`LaserArmBlockBehavior.java:107-108`); every other machine here
        // takes it within its own insert rate, as the capability would.
        let feed = if matches!(target_name.as_str(), DEEP_DRILL | ATOMIC) {
            LaserFeed::IgnoringLimit
        } else {
            LaserFeed::Limited
        };
        let Some(target_entity) = host.block_entity(level, target) else {
            continue;
        };
        let Some(target_nbt) = target_entity.data(host) else {
            continue;
        };
        let target_energy = clamp_energy(read_int(&target_nbt, KEY_ENERGY), buffer.capacity);
        let (moved, cost) = laser_transfer(
            saved.energy,
            target_energy,
            buffer.capacity,
            buffer.max_insert,
            feed,
            firing,
        );
        if moved == 0 {
            continue;
        }
        let mut patch = Compound::new();
        write_int(
            &mut patch,
            KEY_ENERGY,
            (target_energy + moved).min(buffer.capacity),
        );
        if target_entity.merge_data(host, patch) != Ok(true) {
            continue;
        }
        let mut patch = Compound::new();
        write_int(&mut patch, KEY_ENERGY, (saved.energy - cost).max(0));
        let _ = entity.merge_data(host, patch);
    }
}

/// The `Direction` a face normal names.
fn direction(normal: [i32; 3]) -> Option<Direction> {
    Direction::ALL
        .into_iter()
        .find(|side| side.normal() == normal)
}

/// After a level's tick: move the queued generators' energy into their targets
/// through the engine's energy handlers (`move_energy`, the
/// `EnergyHandlerUtil.move` counterpart of the retired `native_move_energy`).
///
/// Upstream's `outputEnergy` builds a cache on each `getOutputTargets` position
/// and moves into whatever handler answers, so the capability is the filter
/// here: a block with no `ENERGY` handler is skipped whatever its id, and a
/// generator gives at most its own `maxEnergyExtraction` a call (the basic
/// generator 256, the lava generator 512). The target's own `maxEnergyInsertion`
/// limits what lands.
pub(crate) fn on_level_tick_post(host: &mut dyn ServerHost, level: LevelRef) {
    let queued = {
        let mut queue = PUSH.lock().unwrap_or_else(|poison| poison.into_inner());
        std::mem::take(&mut *queue)
    };
    let lasers = {
        let mut queue = LASER_PUSH
            .lock()
            .unwrap_or_else(|poison| poison.into_inner());
        std::mem::take(&mut *queue)
    };
    if queued.is_empty() && lasers.is_empty() {
        return;
    }
    let mut later = Vec::new();
    for (queued_level, generator) in queued {
        if queued_level != level {
            later.push((queued_level, generator));
            continue;
        }
        let Some(block) = block_at(host, level, generator) else {
            continue;
        };
        let Some((extract, targets)) = push_plan(&block) else {
            continue;
        };
        let max = u32::try_from(extract.max(0)).unwrap_or(0);
        for (offset, face) in targets {
            let neighbour = [
                generator[0] + offset[0],
                generator[1] + offset[1],
                generator[2] + offset[2],
            ];
            let Some(target_face) = direction(face) else {
                continue;
            };
            let source_face = target_face.opposite();
            let _ = host.transaction(|host, tx| -> Result<u32, ()> {
                let Some(from) =
                    level.capability(&mut *host, &ENERGY, generator, Some(source_face))
                else {
                    return Ok(0);
                };
                let Some(to) = level.capability(&mut *host, &ENERGY, neighbour, Some(target_face))
                else {
                    return Ok(0);
                };
                Ok(move_energy(&mut *host, &from, &to, max, tx).unwrap_or(0))
            });
        }
    }
    if !later.is_empty() {
        PUSH.lock()
            .unwrap_or_else(|poison| poison.into_inner())
            .extend(later);
    }
    // The generators have pushed this tick; the queued laser arms fire into
    // their targets now, so a generator beside an arm feeds that same tick's
    // firing. Arms queued for another level keep their place.
    let mut mine = Vec::new();
    let mut later_lasers = Vec::new();
    for (queued_level, arm) in lasers {
        if queued_level == level {
            mine.push(arm);
        } else {
            later_lasers.push((queued_level, arm));
        }
    }
    if !mine.is_empty() {
        fire_lasers(host, level, mine);
    }
    if !later_lasers.is_empty() {
        LASER_PUSH
            .lock()
            .unwrap_or_else(|poison| poison.into_inner())
            .extend(later_lasers);
    }
}

// ---------------------------------------------------------------------------
// The player surface
// ---------------------------------------------------------------------------

/// A right click on a machine: insert fuel into the generator or a matching
/// input into the pulverizer or the furnace; on the furnace, a machine core in
/// the hand goes into the core position above it, and an empty hand assembles
/// the multiblock and reads the status. There is no GUI in this slice, so the
/// click is always claimed (a `Success` cancel, as the retired
/// `canceled = true`) and never opens a menu.
pub(crate) fn right_click(host: HostSide<'_>, event: &mut RightClickBlockEvent<'_>) -> Flow {
    if event.cancelled {
        return Flow::Continue;
    }
    let click = event.click;
    let pos = click.pos;
    let HostSide::Server(server) = host else {
        return Flow::Continue;
    };
    let Some(level) = server.level(server.dimension()) else {
        return Flow::Continue;
    };
    let Some(name) = block_at(server, level, pos) else {
        return Flow::Continue;
    };
    // A designator click is never claimed here: upstream's item `useOn`
    // runs after the block lets the click through, and the designator's
    // own Part (`designator_use_on`) stores or applies from there. Claiming
    // it on the drill or the arm first would eat the very clicks it needs.
    if let Some(stack) = click.stack
        && stack.item().id(server) == Some(TARGET_DESIGNATOR)
    {
        return Flow::Continue;
    }
    // `core_offsets_for` is the multiblock table, so the click path claims
    // exactly the controllers that assemble from cores — a machine added to one
    // list and forgotten in the other is the bug this line prevents.
    let is_multiblock = core_offsets_for(&name).is_some();
    if !is_multiblock && name != GENERATOR && name != PULVERIZER {
        return Flow::Continue;
    }
    // A spectator's right click reaches this hook at the pinned host; it must not insert
    // into the machine, so the game-mode check runs before anything is claimed or written.
    if let Some(player) = server.player(click.player)
        && player.is_spectator(server) == Some(true)
    {
        return Flow::Continue;
    }
    *event.cancellation_result = InteractionResult::Success;
    let Some(held) = click.stack.cloned() else {
        if let Some(offsets) = core_offsets_for(&name)
            && let Some(message) = try_assemble(server, level, pos, offsets)
        {
            say(server, click.player, &message);
        }
        if let Some(line) = info_line(server, pos) {
            say(server, click.player, &line);
        }
        return Flow::Cancel;
    };
    let held_id = held.item().id(server).unwrap_or("").to_owned();
    // `MachineAddonBlock.setPlacedBy`: upstream notices the machine next to a
    // placed addon and asks it to scan. Here the machine's own click puts a held
    // addon in its first open slot, which is the same world state as placing the
    // block at that position.
    if addon_settings(&held_id).is_some() {
        let message = place_addon(server, level, pos, click.player, click.hand, &held, &name);
        say(server, click.player, &message);
        return Flow::Cancel;
    }
    if is_multiblock {
        // `MultiblockMachineController.tryPlaceNextCore`: a core in the hand
        // fills the next missing core position instead of the machine's slots.
        if core_quality(&held_id).is_some()
            && let Some(offsets) = core_offsets_for(&name)
        {
            let message = place_core(server, level, pos, click.player, click.hand, &held, offsets);
            say(server, click.player, &message);
            return Flow::Cancel;
        }
    }
    if name == LAVA {
        // The lava generator's input is its tank, and a held fluid container is
        // the player's way in: the engine's own `FluidUtil` interaction empties
        // it into the block's declared tank (and would fill it from a container
        // if the tank were drainable — it is not). The two bucket slots upstream
        // adds are not declared here (PLAN-slice4.md, deviation 1).
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        let moved = match server.player(click.player) {
            Some(player) => {
                let side = direction(click.hit.face);
                fluid_util::interact_with_fluid_handler(
                    &mut *server,
                    player,
                    click.hand,
                    level,
                    pos,
                    side,
                )
            }
            None => false,
        };
        if moved {
            if let Some(line) = info_line(server, pos) {
                say(server, click.player, &line);
            }
        } else {
            let message = format!(
                "{held_id} has nowhere to go: the lava generator's tank takes a fluid container"
            );
            say(server, click.player, &message);
        }
        return Flow::Cancel;
    }
    if name == CENTRIFUGE {
        // The centrifuge has both an item input and (with a Fluid Addon) a tank.
        // A held fluid container goes through the engine's own `FluidUtil`
        // interaction into the block's declared tank; anything else must be an
        // ingredient of one of its loaded recipes (either table), which
        // `findLowestMatchingSlot` puts in the one input slot.
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        let moved = match server.player(click.player) {
            Some(player) => {
                let side = direction(click.hit.face);
                fluid_util::interact_with_fluid_handler(
                    &mut *server,
                    player,
                    click.hand,
                    level,
                    pos,
                    side,
                )
            }
            None => false,
        };
        if moved {
            if let Some(line) = info_line(server, pos) {
                say(server, click.player, &line);
            }
            return Flow::Cancel;
        }
        if !centrifuge_accepts(server, &held) {
            let message = format!("{held_id} is not an ingredient of a centrifuging recipe");
            say(server, click.player, &message);
            return Flow::Cancel;
        }
        insert_held(
            server,
            level,
            pos,
            click.player,
            click.hand,
            &held,
            INPUT_SLOT,
        );
        return Flow::Cancel;
    }
    if name == COOLER {
        // No input slot: the chiller's input is its fluid tank, which a pipe or
        // `/oritech fluid` fills. A held item has nowhere to go.
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        let message = format!("{held_id} has nowhere to go: the chiller takes fluid, not items");
        say(server, click.player, &message);
        return Flow::Cancel;
    }
    if name == FURNACE {
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        if find_smelting(server, &held).is_none() {
            let message = format!("{held_id} has no smelting recipe");
            say(server, click.player, &message);
            return Flow::Cancel;
        }
        insert_held(
            server,
            level,
            pos,
            click.player,
            click.hand,
            &held,
            INPUT_SLOT,
        );
        return Flow::Cancel;
    }
    if name == ASSEMBLER {
        // The assembler's click is `findLowestMatchingSlot` over its four input
        // slots: the first empty one, else the slot holding the fewest of the
        // same item. It takes any item one of its loaded recipes names.
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        if !assembler_accepts(server, &held) {
            let message = format!("{held_id} is not an ingredient of an assembling recipe");
            say(server, click.player, &message);
            return Flow::Cancel;
        }
        let Some(slot) = assembler_input_slot(server, level, pos, &held_id) else {
            let message = format!("{held_id} has no room in the assembler's four input slots");
            say(server, click.player, &message);
            return Flow::Cancel;
        };
        insert_held(server, level, pos, click.player, click.hand, &held, slot);
        return Flow::Cancel;
    }
    if name == FOUNDRY {
        // The foundry's click is the same `findLowestMatchingSlot` over its two
        // input slots: the first empty one, else the slot holding the fewest of
        // the same item. It takes any item one of its loaded alloys names.
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        if !foundry_accepts(server, &held) {
            let message = format!("{held_id} is not an ingredient of an alloying recipe");
            say(server, click.player, &message);
            return Flow::Cancel;
        }
        let Some(slot) = foundry_input_slot(server, level, pos, &held_id) else {
            let message = format!("{held_id} has no room in the foundry's two input slots");
            say(server, click.player, &message);
            return Flow::Cancel;
        };
        insert_held(server, level, pos, click.player, click.hand, &held, slot);
        return Flow::Cancel;
    }
    if name == GRINDER {
        // The Fragment Forge's one input slot takes any item a loaded grinder
        // recipe names; `findLowestMatchingSlot` over one slot is that slot.
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        if !grinder_accepts(server, &held) {
            let message = format!("{held_id} is not an ingredient of a fragmenting recipe");
            say(server, click.player, &message);
            return Flow::Cancel;
        }
        insert_held(
            server,
            level,
            pos,
            click.player,
            click.hand,
            &held,
            INPUT_SLOT,
        );
        return Flow::Cancel;
    }
    if name == ATOMIC {
        // The Atomic Forge's three inputs take any item one of its loaded
        // recipes names; `findLowestMatchingSlot` picks the first open one.
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        if !atomic_accepts(server, &held) {
            let message = format!("{held_id} is not an ingredient of an atom-forging recipe");
            say(server, click.player, &message);
            return Flow::Cancel;
        }
        let Some(slot) = machine_input_slot(server, level, pos, ATOMIC_INPUTS, &held_id) else {
            let message = format!("{held_id} has no room in the Atomic Forge's three input slots");
            say(server, click.player, &message);
            return Flow::Cancel;
        };
        insert_held(server, level, pos, click.player, click.hand, &held, slot);
        return Flow::Cancel;
    }
    if name == REFINERY {
        // The refinery's input is its tank: a held fluid container goes
        // through the engine's own `FluidUtil` interaction into tank 0 (the
        // only fillable tank it declares); anything else must be an
        // ingredient of a loaded refinery recipe, which the one input slot
        // takes (`findLowestMatchingSlot` over one slot).
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        let moved = match server.player(click.player) {
            Some(player) => {
                let side = direction(click.hit.face);
                fluid_util::interact_with_fluid_handler(
                    &mut *server,
                    player,
                    click.hand,
                    level,
                    pos,
                    side,
                )
            }
            None => false,
        };
        if moved {
            if let Some(line) = info_line(server, pos) {
                say(server, click.player, &line);
            }
            return Flow::Cancel;
        }
        if !refinery_accepts(server, &held) {
            let message = format!("{held_id} is not an ingredient of a refining recipe");
            say(server, click.player, &message);
            return Flow::Cancel;
        }
        insert_held(
            server,
            level,
            pos,
            click.player,
            click.hand,
            &held,
            INPUT_SLOT,
        );
        return Flow::Cancel;
    }
    if name == DEEP_DRILL {
        // No input slot: the drill's input is the node block below it, and its
        // one slot is the output. A held core or addon was already handled
        // above (place into the ring / the missing-slot refusal).
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        let message = format!(
            "{held_id} has nowhere to go: the deep drill takes no items (it drills the node below)"
        );
        say(server, click.player, &message);
        return Flow::Cancel;
    }
    if name == LASER_ARM {
        // No input slot: the arm is fed by a neighbour's FE and aimed with
        // the target designator (its own click passes through above to
        // `designator_use_on`; every other held item lands here). A held
        // core or addon was already handled above.
        let held_id = held.item().id(server).unwrap_or("").to_owned();
        let message = format!(
            "{held_id} has nowhere to go: the laser arm takes no items (aim it with the target designator)"
        );
        say(server, click.player, &message);
        return Flow::Cancel;
    }
    if name == GENERATOR {
        if !is_fuel(burn_time(server, &held)) {
            let message = format!("{} is not a fuel", held.item().id(server).unwrap_or(""));
            say(server, click.player, &message);
            return Flow::Cancel;
        }
    } else if find_recipe(server, &held).is_none() {
        let message = format!("{} has no pulverizing recipe", held.item().id(server).unwrap_or(""));
        say(server, click.player, &message);
        return Flow::Cancel;
    }
    let slot = if name == GENERATOR {
        FUEL_SLOT
    } else {
        INPUT_SLOT
    };
    insert_held(server, level, pos, click.player, click.hand, &held, slot);
    Flow::Cancel
}

/// The core offsets a multiblock controller assembles from: the furnace's one
/// block above, the chiller's one block north, the lava generator's one above,
/// the assembler's three. `None` for anything else, which is the click path's
/// "not a machine" test.
fn core_offsets_for(block: &str) -> Option<&'static [[i32; 3]]> {
    match block {
        FURNACE => Some(&[CORE_OFFSET]),
        COOLER => Some(&[COOLER_CORE_OFFSET]),
        LAVA => Some(&[LAVA_CORE_OFFSET]),
        ASSEMBLER => Some(&ASSEMBLER_CORE_OFFSETS),
        CENTRIFUGE => Some(&[CENTRIFUGE_CORE_OFFSET]),
        FOUNDRY => Some(&FOUNDRY_CORE_OFFSETS),
        GRINDER => Some(&GRINDER_CORE_OFFSETS),
        ATOMIC => Some(&ATOMIC_CORE_OFFSETS),
        REFINERY => Some(&REFINERY_CORE_OFFSETS),
        DEEP_DRILL => Some(&DEEP_DRILL_CORE_OFFSETS),
        LASER_ARM => Some(&[LASER_ARM_CORE_OFFSET]),
        _ => None,
    }
}

/// `MultiblockMachineController.tryPlaceNextCore`: put the held machine core in
/// the controller's first missing core position (`getNextMissingCore`), and take
/// it out of the hand (a creative hand gives for free). Answers the line to
/// print.
fn place_core(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    player: u128,
    hand: mod_api::Hand,
    held: &ItemStack,
    offsets: &[[i32; 3]],
) -> String {
    let held_id = held.item().id(host).unwrap_or("").to_owned();
    let target = offsets
        .iter()
        .map(|offset| offset_pos(pos, *offset))
        .find(|target| block_at(host, level, *target).is_none_or(|id| id == "minecraft:air"));
    let Some(target) = target else {
        return format!("{held_id} has no missing core position on this machine");
    };
    let Some(state) = host.block_state_id(&held_id) else {
        return format!("{held_id} is not a placeable block");
    };
    let place = ItemPlace::PlayerHand { player, hand };
    let resource = ItemResource::of(held);
    let taken = host
        .transaction(|host, tx| -> Result<u32, ()> { place.extract(host, tx, &resource, 1).map_err(|_| ()) })
        .unwrap_or(0);
    if taken == 0 {
        return format!("nothing was taken to place {held_id}");
    }
    let flags = BlockUpdateFlags::NEIGHBORS | BlockUpdateFlags::CLIENTS;
    if level.set_block(&mut *host, target, state, flags) != Ok(true) {
        return format!("could not place {held_id} at {target:?}");
    }
    let id = block_at(host, level, target).unwrap_or_default();
    format!("placed {id} at {target:?}; right-click the controller again to assemble")
}

/// `MachineAddonBlock.setPlacedBy` from the machine's side: put `held` in the
/// machine's first open addon slot and take it out of the hand (a creative hand
/// gives for free). Answers the line to print.
fn place_addon(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    player: u128,
    hand: mod_api::Hand,
    held: &ItemStack,
    block: &str,
) -> String {
    let held_id = held.item().id(host).unwrap_or("").to_owned();
    let target = addon_slots(block)
        .iter()
        .map(|offset| offset_pos(pos, *offset))
        .find(|target| block_at(host, level, *target).is_none_or(|id| id == "minecraft:air"));
    let Some(target) = target else {
        return format!("{held_id} has no open addon slot on this machine");
    };
    let Some(state) = host.block_state_id(&held_id) else {
        return format!("{held_id} is not a placeable block");
    };
    let place = ItemPlace::PlayerHand { player, hand };
    let resource = ItemResource::of(held);
    let taken = host
        .transaction(|host, tx| -> Result<u32, ()> { place.extract(host, tx, &resource, 1).map_err(|_| ()) })
        .unwrap_or(0);
    if taken == 0 {
        return format!("nothing was taken to place {held_id}");
    }
    let flags = BlockUpdateFlags::NEIGHBORS | BlockUpdateFlags::CLIENTS;
    if level.set_block(&mut *host, target, state, flags) != Ok(true) {
        return format!("could not place {held_id} at {target:?}");
    }
    // `CombiAddonBlock.setPlacedBy` (`:36-42`): a combi placed from a stack
    // carrying the addon-data component stores that tally in its entity; a
    // plain combi stack stores nothing, and the arm reads the zero tally.
    if held_id == COMBI_ADDON
        && let Some(stored) = held.get(&AddonData)
        && let Some(entity) = host.block_entity(level, target)
    {
        let _ = entity.merge_data(host, combi_patch(&stored));
    }
    let id = block_at(host, level, target).unwrap_or_default();
    format!("placed {id} at {target:?} (the machine scans its slot on its next tick)")
}

/// `MultiblockMachineController.initMultiblock` on a click: every position in
/// `offsets` must hold one of the seven machine cores, and then the machine is
/// assembled with all of them recorded and their average tier as the quality.
/// Answers the line to print.
fn try_assemble(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    offsets: &[[i32; 3]],
) -> Option<String> {
    let entity = host.block_entity(level, pos)?;
    let nbt = entity.data(host)?;
    let saved = multiblock_state(&nbt);
    let mut cores = Vec::with_capacity(offsets.len());
    let mut names = Vec::with_capacity(offsets.len());
    let mut total = 0;
    for offset in offsets {
        let core_pos = offset_pos(pos, *offset);
        let core_id = block_at(host, level, core_pos)?;
        let Some(quality) = core_quality(&core_id) else {
            return Some(format!(
                "missing core: place a machine core at {core_pos:?} (it holds {core_id})"
            ));
        };
        total += quality;
        cores.push(*offset);
        names.push(core_id);
    }
    if saved.assembled && saved.cores == cores {
        return Some(format!("already assembled with {}", names.join("+")));
    }
    let count = i32::try_from(cores.len()).unwrap_or(1).max(1);
    let updated = Assembly {
        assembled: true,
        cores,
        quality: f32::from(i16::try_from(total / count).unwrap_or(0)),
    };
    let mut patch = Compound::new();
    store_multiblock(&mut patch, &updated);
    // `merge_data` is `/data merge block`: it loads the patch and marks the
    // chunk changed, which is the `setChanged` an assembled machine needs.
    entity.merge_data(host, patch).ok()?;
    Some(format!(
        "assembled with {} (quality {})",
        names.join("+"),
        total / count
    ))
}

/// `MachineBlockEntity.findLowestMatchingSlot` over the assembler's four input
/// slots: the slot a click puts `item` in, or `None` when every slot is full of
/// something else.
fn assembler_input_slot(
    host: &mut dyn Host,
    level: LevelRef,
    pos: [i32; 3],
    item: &str,
) -> Option<usize> {
    machine_input_slot(host, level, pos, ASSEMBLER_INPUTS, item)
}

/// The foundry's two input slots, by the same `findLowestMatchingSlot` rule.
fn foundry_input_slot(
    host: &mut dyn Host,
    level: LevelRef,
    pos: [i32; 3],
    item: &str,
) -> Option<usize> {
    machine_input_slot(host, level, pos, FOUNDRY_INPUTS, item)
}

/// `MachineBlockEntity.findLowestMatchingSlot` over a machine's first `inputs`
/// slots: the first empty slot, else the slot holding the fewest of `item`.
fn machine_input_slot(
    host: &mut dyn Host,
    level: LevelRef,
    pos: [i32; 3],
    inputs: usize,
    item: &str,
) -> Option<usize> {
    let entity = host.block_entity(level, pos)?;
    let held: Vec<Option<(String, u32)>> = (0..inputs)
        .map(|slot| {
            entity
                .item_slot(host, u32::try_from(slot).ok()?)
                .ok()
                .flatten()
                .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), stack.count())))
        })
        .collect();
    let borrowed: Vec<Option<(&str, u32)>> = held
        .iter()
        .map(|slot| slot.as_ref().map(|(id, count)| (id.as_str(), *count)))
        .collect();
    let limit = u32::try_from(max_stack(host, item).max(0)).unwrap_or(0);
    insert_slot(&borrowed, item, limit)
}

/// Put `held` into the machine's input slot and take what went in out of the
/// player's hand, in one transaction.
fn insert_held(
    host: &mut dyn ServerHost,
    level: LevelRef,
    pos: [i32; 3],
    player: u128,
    hand: mod_api::Hand,
    held: &ItemStack,
    slot: usize,
) {
    let Some(entity) = host.block_entity(level, pos) else {
        return;
    };
    let limit = u32::try_from(max_stack(host, held.item().id(host).unwrap_or("")).max(0)).unwrap_or(0);
    let current = entity.item_slot(host, slot as u32).ok().flatten();
    let inserted = match &current {
        None => held.count().min(limit),
        Some(stack) if stack.item() == held.item() => limit.saturating_sub(stack.count()),
        Some(_) => 0,
    }
    .min(held.count());
    if inserted == 0 {
        let message = format!("{} is full", held.item().id(host).unwrap_or(""));
        say(host, player, &message);
        return;
    }
    let place = ItemPlace::PlayerHand { player, hand };
    let resource = ItemResource::of(held);
    let _ = host.transaction(|host, tx| -> Result<u32, ()> {
        let taken = place.extract(host, tx, &resource, inserted).unwrap_or(0);
        if taken == 0 {
            return Ok(0);
        }
        let mut stack = held.clone();
        stack
            .set_count(
                current
                    .as_ref()
                    .map_or(taken, |stack| stack.count() + taken),
            )
            .ok();
        if entity
            .set_item_slot(host, tx, slot as u32, Some(stack))
            .is_ok()
        {
            let _ = entity.set_changed(host);
        }
        Ok(taken)
    });
}

/// A line to the acting player's action bar, or to the command feedback when the
/// click names no player.
fn say(host: &mut dyn ServerHost, player: u128, line: &str) {
    match host.player(player) {
        Some(player) => {
            let _ = player.action_bar(host, Text::literal(line));
        }
        None => {
            let _ = host.commands().feedback(Text::literal(line), false);
        }
    }
}

/// `/oritech info <pos>`: the machine's line, or `None` when no machine stands
/// there.
pub(crate) fn info_line(host: &mut dyn ServerHost, pos: [i32; 3]) -> Option<String> {
    let level = host.level(host.dimension())?;
    let name = block_at(host, level, pos)?;
    let entity = host.block_entity(level, pos)?;
    let nbt = entity.data(host)?;
    let time = level.game_time(host).unwrap_or(0);
    let slot = |host: &mut dyn ServerHost, index: usize| {
        entity
            .item_slot(host, u32::try_from(index).ok()?)
            .ok()
            .flatten()
            .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), stack.count())))
    };
    match name.as_str() {
        GENERATOR => {
            let state = generator_state(&nbt);
            let fuel = slot(host, FUEL_SLOT);
            Some(generator_line(
                pos,
                &state,
                fuel.as_ref().map(|(id, count)| (id.as_str(), *count)),
                time,
            ))
        }
        PULVERIZER => {
            let found = connected_addons(host, level, PULVERIZER, pos);
            let addons = gathered(&found);
            let burst = burst_state(&nbt).clamped(addons.burst_ticks);
            let capacity = addons.capacity(PULVERIZER_CAPACITY);
            let state = pulverizer_state(&nbt, capacity);
            let input = slot(host, INPUT_SLOT);
            let output_one = slot(host, OUTPUT_ONE);
            let output_two = slot(host, OUTPUT_TWO);
            let slots = [
                input.as_ref().map(|(id, count)| (id.as_str(), *count)),
                output_one.as_ref().map(|(id, count)| (id.as_str(), *count)),
                output_two.as_ref().map(|(id, count)| (id.as_str(), *count)),
            ];
            Some(pulverizer_line(
                pos,
                &state,
                slots,
                capacity,
                &AddonView::of(&found, burst, addons.burst_ticks, redstone_state(&nbt)),
                time,
            ))
        }
        FURNACE => {
            let found = connected_addons(host, level, FURNACE, pos);
            let addons = gathered(&found);
            let burst = burst_state(&nbt).clamped(addons.burst_ticks);
            let capacity = addons.capacity(FURNACE_CAPACITY);
            let saved = furnace_state(&nbt, capacity);
            // The core comes from the world, not from the saved offset, so a
            // line cannot name a core that is no longer there.
            let core = core_view(host, level, pos, &saved.assembly);
            let input = slot(host, INPUT_SLOT);
            let output = slot(host, OUTPUT_ONE);
            Some(furnace_line(
                pos,
                &FurnaceView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    input: input.as_ref().map(|(id, count)| (id.as_str(), *count)),
                    output: output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                },
                capacity,
                &AddonView::of(&found, burst, addons.burst_ticks, redstone_state(&nbt)),
                time,
            ))
        }
        COOLER => {
            let found = connected_addons(host, level, COOLER, pos);
            let addons = gathered(&found);
            let burst = burst_state(&nbt).clamped(addons.burst_ticks);
            let capacity = addons.capacity(COOLER_CAPACITY);
            let saved = cooler_state(&nbt, capacity);
            let core = core_view(host, level, pos, &saved.assembly);
            let output = slot(host, COOLER_OUTPUT);
            Some(cooler_line(
                pos,
                &CoolerView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    output: output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                },
                capacity,
                &AddonView::of(&found, burst, addons.burst_ticks, redstone_state(&nbt)),
                time,
            ))
        }
        LAVA => {
            let found = connected_addons(host, level, LAVA, pos);
            let addons = gathered(&found);
            let burst = burst_state(&nbt).clamped(addons.burst_ticks);
            let capacity = addons.capacity(LAVA_CAPACITY);
            let saved = lava_state(&nbt, capacity);
            let core = core_view(host, level, pos, &saved.assembly);
            Some(lava_line(
                pos,
                &LavaView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                },
                capacity,
                &AddonView::of(&found, burst, addons.burst_ticks, redstone_state(&nbt)),
                time,
            ))
        }
        ASSEMBLER => {
            let found = connected_addons(host, level, ASSEMBLER, pos);
            let addons = gathered(&found);
            let burst = burst_state(&nbt).clamped(addons.burst_ticks);
            let capacity = addons.capacity(ASSEMBLER_CAPACITY);
            let saved = assembler_state(&nbt, capacity);
            let core = core_view(host, level, pos, &saved.assembly);
            let in0 = slot(host, 0);
            let in1 = slot(host, 1);
            let in2 = slot(host, 2);
            let in3 = slot(host, 3);
            let output = slot(host, ASSEMBLER_OUTPUT);
            let inputs = [
                in0.as_ref().map(|(id, count)| (id.as_str(), *count)),
                in1.as_ref().map(|(id, count)| (id.as_str(), *count)),
                in2.as_ref().map(|(id, count)| (id.as_str(), *count)),
                in3.as_ref().map(|(id, count)| (id.as_str(), *count)),
            ];
            Some(assembler_line(
                pos,
                &AssemblerView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    inputs,
                    output: output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                },
                capacity,
                &AddonView::of(&found, burst, addons.burst_ticks, redstone_state(&nbt)),
                time,
            ))
        }
        CENTRIFUGE => {
            let found = connected_addons(host, level, CENTRIFUGE, pos);
            let addons = gathered(&found);
            let burst = burst_state(&nbt).clamped(addons.burst_ticks);
            let capacity = addons.capacity(CENTRIFUGE_CAPACITY);
            let saved = centrifuge_state(&nbt, capacity);
            let core = core_view(host, level, pos, &saved.assembly);
            let input = slot(host, INPUT_SLOT);
            let out0 = slot(host, CENTRIFUGE_OUTPUT);
            let out1 = slot(host, CENTRIFUGE_OUTPUT + 1);
            Some(centrifuge_line(
                pos,
                &CentrifugeView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    input: input.as_ref().map(|(id, count)| (id.as_str(), *count)),
                    outputs: [
                        out0.as_ref().map(|(id, count)| (id.as_str(), *count)),
                        out1.as_ref().map(|(id, count)| (id.as_str(), *count)),
                    ],
                },
                capacity,
                &AddonView::of(&found, burst, addons.burst_ticks, redstone_state(&nbt)),
                time,
            ))
        }
        FOUNDRY => {
            let found = connected_addons(host, level, FOUNDRY, pos);
            let addons = gathered(&found);
            let burst = burst_state(&nbt).clamped(addons.burst_ticks);
            let capacity = addons.capacity(FOUNDRY_CAPACITY);
            let saved = foundry_state(&nbt, capacity);
            let core = core_view(host, level, pos, &saved.assembly);
            let in0 = slot(host, 0);
            let in1 = slot(host, 1);
            let output = slot(host, FOUNDRY_OUTPUT);
            Some(foundry_line(
                pos,
                &FoundryView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    inputs: [
                        in0.as_ref().map(|(id, count)| (id.as_str(), *count)),
                        in1.as_ref().map(|(id, count)| (id.as_str(), *count)),
                    ],
                    output: output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                },
                capacity,
                &AddonView::of(&found, burst, addons.burst_ticks, redstone_state(&nbt)),
                time,
            ))
        }
        GRINDER => {
            let found = connected_addons(host, level, GRINDER, pos);
            let addons = gathered(&found);
            let burst = burst_state(&nbt).clamped(addons.burst_ticks);
            let capacity = addons.capacity(GRINDER_CAPACITY);
            let saved = grinder_state(&nbt, capacity);
            let core = core_view(host, level, pos, &saved.assembly);
            let input = slot(host, INPUT_SLOT);
            let out0 = slot(host, GRINDER_OUTPUT);
            let out1 = slot(host, GRINDER_OUTPUT + 1);
            let out2 = slot(host, GRINDER_OUTPUT + 2);
            Some(grinder_line(
                pos,
                &GrinderView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    input: input.as_ref().map(|(id, count)| (id.as_str(), *count)),
                    outputs: [
                        out0.as_ref().map(|(id, count)| (id.as_str(), *count)),
                        out1.as_ref().map(|(id, count)| (id.as_str(), *count)),
                        out2.as_ref().map(|(id, count)| (id.as_str(), *count)),
                    ],
                },
                capacity,
                &AddonView::of(&found, burst, addons.burst_ticks, redstone_state(&nbt)),
                time,
            ))
        }
        ATOMIC => {
            let saved = atomic_state(&nbt, ATOMIC_ACTIVE_CHARGE);
            let core = core_view(host, level, pos, &saved.assembly);
            let held: Vec<Option<(String, u32)>> = (0..ATOMIC_INPUTS).map(|index| slot(host, index)).collect();
            let inputs: [Option<(&str, u32)>; ATOMIC_INPUTS] = std::array::from_fn(|index| {
                held[index]
                    .as_ref()
                    .map(|(id, count)| (id.as_str(), *count))
            });
            let output = slot(host, ATOMIC_OUTPUT);
            Some(atomic_line(
                pos,
                &AtomicView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    inputs,
                    output: output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                },
                ATOMIC_ACTIVE_CHARGE,
                &AddonView::of(&[], Burst::default(), 0, false),
                time,
            ))
        }
        REFINERY => {
            let saved = refinery_state(&nbt, REFINERY_CAPACITY);
            let core = core_view(host, level, pos, &saved.assembly);
            let input = slot(host, INPUT_SLOT);
            let output = slot(host, OUTPUT_ONE);
            Some(refinery_line(
                pos,
                &RefineryView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    modules: refinery_module_count(host, level, pos),
                    input: input.as_ref().map(|(id, count)| (id.as_str(), *count)),
                    output: output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                },
                REFINERY_CAPACITY,
                &AddonView::of(&[], Burst::default(), 0, false),
                time,
            ))
        }
        DEEP_DRILL => {
            let saved = deep_drill_state(&nbt, DEEP_DRILL_CAPACITY);
            let core = core_view(host, level, pos, &saved.assembly);
            let node = targeted_node(host, level, pos);
            let output = slot(host, 0);
            Some(deep_drill_line(
                pos,
                &DeepDrillView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    node: node.as_deref(),
                    output: output.as_ref().map(|(id, count)| (id.as_str(), *count)),
                },
                DEEP_DRILL_CAPACITY,
                &AddonView::of(&[], Burst::default(), 0, false),
                time,
            ))
        }
        LASER_ARM => {
            let saved = laser_arm_state(&nbt, LASER_ARM_CAPACITY);
            let core = core_view(host, level, pos, &saved.assembly);
            let slots: [Option<(String, u32)>; LASER_ARM_SLOTS] = std::array::from_fn(|index| slot(host, index));
            Some(laser_line(
                pos,
                &LaserArmView {
                    saved: &saved,
                    core: core.as_ref().map(|(id, quality)| (id.as_str(), *quality)),
                    slots: slots
                        .iter()
                        .map(|held| held.as_ref().map(|(id, count)| (id.as_str(), *count)))
                        .collect::<Vec<_>>()
                        .try_into()
                        .unwrap_or([None; LASER_ARM_SLOTS]),
                },
                LASER_ARM_CAPACITY,
                &AddonView::of_laser(
                    &connected_addons(host, level, LASER_ARM, pos),
                    saved.redstone_disabled,
                ),
                time,
            ))
        }
        other => Some(format!("{pos:?} is a {other}, not an Oritech machine.")),
    }
}

/// `/oritech energy <pos> <amount>`: set a machine's buffer, the harness
/// control the in-game check uses. Answers the line to print, or `None` when no
/// machine stands there (a foreign block entity is left completely alone:
/// writing `energy` into a chest's saved data would be a foreign key in someone
/// else's compound).
pub(crate) fn set_energy(host: &mut dyn ServerHost, pos: [i32; 3], amount: i32) -> Option<String> {
    let level = host.level(host.dimension())?;
    let name = block_at(host, level, pos)?;
    let found = connected_addons(host, level, &name, pos);
    let addons = gathered(&found);
    let capacity = match name.as_str() {
        GENERATOR => GENERATOR_CAPACITY,
        PULVERIZER => addons.capacity(PULVERIZER_CAPACITY),
        FURNACE => addons.capacity(FURNACE_CAPACITY),
        COOLER => addons.capacity(COOLER_CAPACITY),
        LAVA => addons.capacity(LAVA_CAPACITY),
        ASSEMBLER => addons.capacity(ASSEMBLER_CAPACITY),
        CENTRIFUGE => addons.capacity(CENTRIFUGE_CAPACITY),
        FOUNDRY => addons.capacity(FOUNDRY_CAPACITY),
        GRINDER => addons.capacity(GRINDER_CAPACITY),
        ATOMIC => ATOMIC_ACTIVE_CHARGE,
        REFINERY => REFINERY_CAPACITY,
        DEEP_DRILL => DEEP_DRILL_CAPACITY,
        LASER_ARM => LASER_ARM_CAPACITY,
        _ => return None,
    };
    let entity = host.block_entity(level, pos)?;
    let energy = amount.clamp(0, capacity);
    let mut patch = Compound::new();
    write_int(&mut patch, KEY_ENERGY, energy);
    // `merge_data` is `/data merge block`: it loads the patch and marks the
    // chunk changed, which is the `setChanged` the retired bundle had to fake.
    entity
        .merge_data(host, patch)
        .ok()
        .map(|_| format!("{name} at {pos:?}: {energy}/{capacity} FE."))
}

/// How an aim attempt on `pos` ended, for the two callers that aim an arm:
/// the `/oritech target` harness command and the designator's apply click.
enum AimOutcome {
    /// No laser arm (or no block entity) stands at `pos`.
    NotAnArm,
    /// The arm refused the target; the line names why, and the previous aim
    /// is kept (`trySetNewTarget` returns false without writing).
    Refused(String),
    /// The arm now aims at the target; the line is the confirmation.
    Aimed(String),
}

/// Aim the laser arm at `pos` at `target` (`trySetNewTarget`,
/// `LaserArmBlockEntity.java:525-556`, via `setTargetFromDesignator` `:514-518`
/// or the harness command): air, the arm itself and anything past the range
/// is refused. The port also refuses itself as a target, where upstream
/// accepts distance 0 — slice 16's recorded deviation, kept for both routes.
fn aim_arm(host: &mut dyn ServerHost, pos: [i32; 3], target: [i32; 3]) -> AimOutcome {
    let Some(level) = host.level(host.dimension()) else {
        return AimOutcome::NotAnArm;
    };
    let Some(name) = block_at(host, level, pos) else {
        return AimOutcome::NotAnArm;
    };
    if name != LASER_ARM {
        return AimOutcome::NotAnArm;
    }
    let refusal = if target == pos {
        Some(format!("{name} at {pos:?} cannot target itself."))
    } else if !laser_in_range(pos, target) {
        Some(format!(
            "{name} at {pos:?} cannot target {target:?}: past the {} block range.",
            LASER_ARM_RANGE
        ))
    } else {
        match block_at(host, level, target) {
            Some(found) if found != "minecraft:air" => {
                // `trySetNewTarget` also refuses an unbreakable block
                // (`:535-539`): a negative destroy time (bedrock) is no target.
                let unbreakable = level
                    .block_state(host, target)
                    .and_then(|state| host.block_states().destroy_speed(state))
                    .is_some_and(|hardness| hardness < 0.0);
                if unbreakable {
                    Some(format!(
                        "{name} at {pos:?} cannot target {target:?}: unbreakable block."
                    ))
                } else {
                    None
                }
            }
            _ => Some(format!(
                "{name} at {pos:?} cannot target {target:?}: air holds no target."
            )),
        }
    };
    if let Some(line) = refusal {
        return AimOutcome::Refused(line);
    }
    let Some(entity) = host.block_entity(level, pos) else {
        return AimOutcome::NotAnArm;
    };
    let mut patch = Compound::new();
    patch.insert(
        KEY_TARGET.into(),
        Tag::List(target.iter().map(|value| Tag::Int(*value)).collect()),
    );
    // A new aim drops the old aim's quarry queue (`pendingArea = null` when
    // the designator also sets the direction, `LaserArmBlockEntity.java:550`).
    patch.insert(KEY_PENDING.into(), pending_tag(&[]));
    write_bool(&mut patch, KEY_AREA_BUILT, false);
    match entity.merge_data(host, patch) {
        Ok(_) => AimOutcome::Aimed(format!("{name} at {pos:?}: target {target:?}.")),
        Err(_) => AimOutcome::NotAnArm,
    }
}

/// `/oritech target <arm> <target>`: aim a laser arm at a block position, the
/// harness route beside upstream's designator item (which stores the clicked
/// position on the held stack and applies it to the arm —
/// `LaserTargetDesignator.useOn`). Answers the line to print, or `None` when
/// no laser arm stands at `pos`.
pub(crate) fn set_target(
    host: &mut dyn ServerHost,
    pos: [i32; 3],
    target: [i32; 3],
) -> Option<String> {
    match aim_arm(host, pos, target) {
        AimOutcome::NotAnArm => None,
        AimOutcome::Refused(line) | AimOutcome::Aimed(line) => Some(line),
    }
}

/// The designator's stored position as a typed component
/// (`ComponentContent.TARGET_POSITION`, persistent `BlockPos` upstream;
/// `ComponentContent.java:23-24`). The pin keeps custom component values as
/// the NBT tag given, so the position travels as a three-int list — the same
/// shape the arm's saved aim already uses (slice 16, deviation 4). A value
/// that is not three ints reads as no stored position, never a panic.
struct TargetPosition;

impl Component for TargetPosition {
    type Value = [i32; 3];

    fn id(&self) -> &str {
        TARGET_POSITION
    }

    fn decode(&self, value: &Tag) -> Option<Self::Value> {
        match value {
            Tag::List(entries) if entries.len() == 3 => entries
                .iter()
                .map(|entry| match entry {
                    Tag::Int(value) => Some(*value),
                    _ => None,
                })
                .collect::<Option<Vec<i32>>>()
                .map(|ints| [ints[0], ints[1], ints[2]]),
            _ => None,
        }
    }

    fn encode(&self, value: Self::Value) -> Tag {
        Tag::List(value.iter().map(|entry| Tag::Int(*entry)).collect())
    }
}

/// The combi's stored tally as a typed component
/// (`ComponentContent.ADDON_DATA`, `ShrunkAddonData.CODEC`): one compound in
/// the codec's field names — `data` (the `BaseAddonData` compound), `fluid`,
/// `quarry_count`, `yield_count`, `crop_filter`, `silk`. Every field is
/// required, as the record codec requires it; anything else reads as no
/// component. Integer fields accept the int/long spellings a `/give`
/// writes, booleans the byte/int spellings, floats int/float/double.
struct AddonData;

fn tag_bool(tag: &Tag) -> Option<bool> {
    match tag {
        Tag::Byte(value) => Some(*value != 0),
        Tag::Short(value) => Some(*value != 0),
        Tag::Int(value) => Some(*value != 0),
        _ => None,
    }
}

fn tag_int(tag: &Tag) -> Option<i32> {
    match tag {
        Tag::Byte(value) => Some(i32::from(*value)),
        Tag::Short(value) => Some(i32::from(*value)),
        Tag::Int(value) => Some(*value),
        Tag::Long(value) => i32::try_from(*value).ok(),
        _ => None,
    }
}

fn tag_long(tag: &Tag) -> Option<i64> {
    match tag {
        Tag::Int(value) => Some(i64::from(*value)),
        Tag::Long(value) => Some(*value),
        _ => None,
    }
}

fn tag_float(tag: &Tag) -> Option<f32> {
    match tag {
        Tag::Float(bits) => Some(f32::from_bits(*bits)),
        Tag::Double(bits) => Some(f64::from_bits(*bits) as f32),
        Tag::Int(value) => Some(*value as f32),
        _ => None,
    }
}

impl Component for AddonData {
    type Value = ShrunkAddonData;

    fn id(&self) -> &str {
        ADDON_DATA
    }

    fn decode(&self, value: &Tag) -> Option<Self::Value> {
        let Tag::Compound(compound) = value else {
            return None;
        };
        let base_tag = compound.get(&"data".into())?;
        let Tag::Compound(base) = base_tag else {
            return None;
        };
        Some(ShrunkAddonData {
            base: CombiBase {
                speed: tag_float(base.get(&"speed".into())?)?,
                efficiency: tag_float(base.get(&"efficiency".into())?)?,
                capacity_bonus: tag_long(base.get(&"energy_bonus_capacity".into())?)?,
                insert_bonus: tag_long(base.get(&"energy_bonus_transfer".into())?)?,
                chambers: tag_int(base.get(&"extra_chambers".into())?)?,
                burst_ticks: tag_int(base.get(&"max_burst_ticks".into())?)?,
            },
            fluid: tag_bool(compound.get(&"fluid".into())?)?,
            quarry_count: tag_int(compound.get(&"quarry_count".into())?)?,
            yield_count: tag_int(compound.get(&"yield_count".into())?)?,
            crop_filter: tag_bool(compound.get(&"crop_filter".into())?)?,
            silk: tag_bool(compound.get(&"silk".into())?)?,
        })
    }

    fn encode(&self, value: Self::Value) -> Tag {
        let mut base = Compound::new();
        base.insert("speed".into(), Tag::Float(value.base.speed.to_bits()));
        base.insert(
            "efficiency".into(),
            Tag::Float(value.base.efficiency.to_bits()),
        );
        base.insert(
            "energy_bonus_capacity".into(),
            Tag::Long(value.base.capacity_bonus),
        );
        base.insert(
            "energy_bonus_transfer".into(),
            Tag::Long(value.base.insert_bonus),
        );
        base.insert("extra_chambers".into(), Tag::Int(value.base.chambers));
        base.insert("max_burst_ticks".into(), Tag::Int(value.base.burst_ticks));
        let mut compound = Compound::new();
        compound.insert("data".into(), Tag::Compound(base));
        compound.insert("fluid".into(), Tag::Byte(i8::from(value.fluid)));
        compound.insert("quarry_count".into(), Tag::Int(value.quarry_count));
        compound.insert("yield_count".into(), Tag::Int(value.yield_count));
        compound.insert("crop_filter".into(), Tag::Byte(i8::from(value.crop_filter)));
        compound.insert("silk".into(), Tag::Byte(i8::from(value.silk)));
        Tag::Compound(compound)
    }
}

/// The combi entity's saved patch (`CombiAddonEntity.saveAdditional` puts
/// the codec tag under `data`, `:24-32`).
fn combi_patch(stored: &ShrunkAddonData) -> Compound {
    let mut patch = Compound::new();
    patch.insert("data".into(), AddonData.encode(*stored));
    patch
}

/// The tally a combi block's saved compound carries; absent or malformed is
/// the null `storedData` upstream reads as the zero tally.
fn shrunk_from_saved(nbt: &Compound) -> ShrunkAddonData {
    nbt.get(&"data".into())
        .and_then(|tag| AddonData.decode(tag))
        .unwrap_or_default()
}

/// The tally stored in the combi fitted in the arm's slot, for
/// `laser_counters` (`CombiAddonEntity` getters, `:67-90`).
fn combi_data_at(host: &mut dyn ServerHost, level: LevelRef, arm: [i32; 3]) -> ShrunkAddonData {
    let Some(offset) = addon_slots(LASER_ARM).first() else {
        return ShrunkAddonData::default();
    };
    let Some(entity) = host.block_entity(level, offset_pos(arm, *offset)) else {
        return ShrunkAddonData::default();
    };
    let Some(nbt) = entity.data(host) else {
        return ShrunkAddonData::default();
    };
    shrunk_from_saved(&nbt)
}

/// `LaserTargetDesignator.useOn` (`item/tools/LaserTargetDesignator.java:26-88`),
/// reached as the item Part's `use_on` once the clicked block has let the
/// click through — upstream's own order (the block answers first, the item's
/// `useOn` second). The client answers `Success` unconditionally, exactly
/// upstream's client-side early return (`:27-29`): without it the client's
/// prediction falls through to the empty off hand, whose server click would
/// assemble a multiblock the player only meant to designate (measured in
/// the first slice-17 run: the east drill click assembled the drill).
/// The arm branch applies the stored position through `aim_arm` and leaves
/// it on the stack; every other non-air block stores its own position
/// (upstream's fallthrough, including the arm with nothing stored); the
/// drone-port, power-pole and hunter branches have no port counterpart.
/// Answers `SuccessServer` when the click did its work, `Fail` when the arm
/// refused the stored target, and `None` (vanilla continues) otherwise.
pub(crate) fn designator_use_on(
    host: HostSide<'_>,
    event: &mut UseOnEvent<'_>,
) -> Option<InteractionResult> {
    let HostSide::Server(server) = host else {
        // Upstream's client-side early SUCCESS (`:27-29`): prediction only,
        // no write, and the empty off hand is never tried.
        return Some(InteractionResult::Success);
    };
    if let Some(player) = server.player(event.player)
        && player.is_spectator(server) == Some(true)
    {
        return None;
    }
    let level = server.level(server.dimension())?;
    let clicked = block_at(server, level, event.pos)?;
    let stored = event.stack.get(&TargetPosition);
    match designator_click(
        event.pos,
        clicked == "minecraft:air",
        clicked == LASER_ARM,
        stored,
    ) {
        DesignatorAction::Nothing => None,
        DesignatorAction::Store(pos) => {
            let place = ItemPlace::PlayerHand {
                player: event.player,
                hand: event.hand,
            };
            let wrote = server
                .transaction(|host, tx| -> Result<bool, ()> {
                    place.edit(host, tx, |stack| {
                        let _ = stack.set(&TargetPosition, pos);
                    })
                    .map(|()| true)
                    .map_err(|_| ())
                })
                .unwrap_or(false);
            if wrote {
                say(server, event.player, "Position stored");
            }
            wrote.then_some(InteractionResult::SuccessServer)
        }
        DesignatorAction::AimAt(target) => match aim_arm(server, event.pos, target) {
            AimOutcome::Aimed(_) => {
                say(server, event.player, "Position saved to machine");
                Some(InteractionResult::SuccessServer)
            }
            AimOutcome::Refused(line) => {
                say(server, event.player, &line);
                Some(InteractionResult::Fail)
            }
            AimOutcome::NotAnArm => None,
        },
    }
}

/// `/oritech slot <pos> <slot> <count> <item>`: write one slot of a machine's
/// inventory, the harness control a machine without a GUI needs.
///
/// The right click only ever fills an *input* slot (`findLowestMatchingSlot`),
/// and this pin's `ctl container` reads the engine's vanilla container map, which
/// a mod block entity is not in — so an output slot had no route at all. This
/// writes through the block entity's own item slot, the same API the click uses,
/// and answers what the slot holds afterwards. `count` 0 empties it.
pub(crate) fn set_slot(
    host: &mut dyn ServerHost,
    pos: [i32; 3],
    slot: i32,
    count: i32,
    item: &str,
) -> Option<String> {
    let level = host.level(host.dimension())?;
    let name = block_at(host, level, pos)?;
    let slots = container(&name)?.slots;
    let index = usize::try_from(slot).ok().filter(|index| *index < slots)?;
    let asked = count.clamp(0, 99);
    let wanted = if asked == 0 {
        None
    } else {
        let id = Identifier::parse(item.trim()).ok()?;
        let key = host.item_key(&id)?;
        ItemStack::new(key, u32::try_from(asked).ok()?)
    };
    let entity = host.block_entity(level, pos)?;
    let _ = host.transaction(|host, tx| -> Result<(), ()> {
        entity
            .set_item_slot(host, tx, index as u32, wanted)
            .map_err(|_| ())?;
        let _ = entity.set_changed(host);
        Ok(())
    });
    let after = entity
        .item_slot(host, index as u32)
        .ok()
        .flatten()
        .and_then(|stack| stack.item().id(host).map(|id| (id.to_owned(), stack.count())));
    Some(slot_line(&name, pos, index, after, asked))
}

/// The `/oritech slot` reply: the machine, the slot, what it holds after the
/// write, and what was asked (`0` empties it).
fn slot_line(
    name: &str,
    pos: [i32; 3],
    slot: usize,
    after: Option<(String, u32)>,
    asked: i32,
) -> String {
    let held = match &after {
        Some((item, count)) => format!("{item} x{count}"),
        None => "empty".to_owned(),
    };
    format!("{name} at {pos:?}: slot {slot} = {held} (asked {asked}).")
}

/// `/oritech fluid <pos> <fluid> <amount>`: fill a machine's tank through the
/// engine's own `native_fluid_insert`, so the *declaration* is what is being
/// proved — the game routes the fluid by the tanks and faces the block declared,
/// and refuses a block that declares none. Answers the line to print, or `None`
/// when no machine with a tank stands there.
pub(crate) fn set_fluid(
    host: &mut dyn ServerHost,
    pos: [i32; 3],
    fluid: &str,
    amount: i32,
) -> Option<String> {
    let level = host.level(host.dimension())?;
    let name = block_at(host, level, pos)?;
    let capacity = tank_capacity(&name)?;
    let asked = amount.max(0);
    // Through the engine's own `horizon:fluids` handler for this block: the game
    // builds it from the tanks the block *declared*, so a block that declared
    // none accepts nothing, and a fluid the pack does not know is not even
    // nameable. That is what makes the reply evidence of the declaration.
    let accepted = host.fluid_key(fluid).map_or(0, |key| {
        let resource = FluidResource::of(&FluidStack::new(key, 1));
        let Some(handler) = level.capability(&mut *host, &FLUIDS, pos, Some(Direction::Up)) else {
            return 0;
        };
        host.transaction(|host, tx| -> Result<u32, ()> {
            Ok(handler.insert(host, tx, &resource, u32::try_from(asked).unwrap_or(0)).unwrap_or(0))
        })
        .unwrap_or(0)
    });
    let entity = host.block_entity(level, pos)?;
    let nbt = entity.data(host)?;
    let (tank_fluid, tank_amount) =
        tank_state(&nbt, capacity).unwrap_or_else(|| ("empty".to_owned(), 0));
    Some(fluid_line(
        &name,
        pos,
        &tank_fluid,
        tank_amount,
        asked,
        i32::try_from(accepted).unwrap_or(i32::MAX),
        capacity,
    ))
}

/// A world opened or closed: the parsed recipe caches and the push queue belong
/// to one world.
pub(crate) fn reset_world_state() {
    *PULVERIZER_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *SMELTING_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *COOLER_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *LAVA_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *ASSEMBLER_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *GRINDER_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *ATOMIC_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *CENTRIFUGE_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *CENTRIFUGE_FLUID_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    *REFINERY_RECIPES
        .lock()
        .unwrap_or_else(|poison| poison.into_inner()) = None;
    RECIPE_TICKS.store(0, Ordering::Relaxed);
    PUSH.lock()
        .unwrap_or_else(|poison| poison.into_inner())
        .clear();
    LASER_PUSH
        .lock()
        .unwrap_or_else(|poison| poison.into_inner())
        .clear();
}

// ---------------------------------------------------------------------------
// The readout lines (byte-identical to the retired bundle's)
// ---------------------------------------------------------------------------

/// The generator's line: `/oritech info` and an empty-hand click both print it.
pub(crate) fn generator_line(
    pos: [i32; 3],
    state: &Generator,
    fuel: Option<(&str, u32)>,
    t: i64,
) -> String {
    format!(
        "Basic Generator at {pos:?}: {}/{} FE, burning {}/{} ticks, fuel {}, t={t}",
        state.energy,
        GENERATOR_CAPACITY,
        state.progress.max(0),
        state.max_burn,
        slot_text(fuel),
    )
}

/// The pulverizer's line: input, then the two outputs.
pub(crate) fn pulverizer_line(
    pos: [i32; 3],
    state: &Pulverizer,
    slots: [Option<(&str, u32)>; 3],
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let recipe = if state.recipe.is_empty() {
        "none"
    } else {
        state.recipe.as_str()
    };
    format!(
        "Pulverizer at {pos:?}: {}/{} FE, progress {} recipe {recipe}, input {}, out0 {}, \
         out1 {}, {}, t={t}",
        state.energy,
        capacity,
        state.progress,
        slot_text(slots[0]),
        slot_text(slots[1]),
        slot_text(slots[2]),
        addons.text(),
    )
}

fn slot_text(stack: Option<(&str, u32)>) -> String {
    match stack {
        Some((item, count)) => format!("{item} x{count}"),
        None => "empty".to_owned(),
    }
}

/// The furnace's line: the multiblock state first (a machine that is not
/// assembled does nothing), then the one smelt it is working on.
pub(crate) fn furnace_line(
    pos: [i32; 3],
    view: &FurnaceView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    format!(
        "Powered Furnace at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         progress {} recipe {recipe}, input {}, out {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress,
        slot_text(view.input),
        slot_text(view.output),
        addons.text(),
    )
}

/// The assembler's line: the assembly first (three cores here), then its four
/// input slots and the one output.
pub(crate) fn assembler_line(
    pos: [i32; 3],
    view: &AssemblerView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    let [in0, in1, in2, in3] = view.inputs;
    format!(
        "Assembler at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         progress {} recipe {recipe}, in0 {}, in1 {}, in2 {}, in3 {}, out0 {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress,
        slot_text(in0),
        slot_text(in1),
        slot_text(in2),
        slot_text(in3),
        slot_text(view.output),
        addons.text(),
    )
}

/// The foundry's line: the assembly first, then the two input slots and the one
/// output (the assembler's field names, so `machine_holds` works on it too).
pub(crate) fn foundry_line(
    pos: [i32; 3],
    view: &FoundryView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    let [in0, in1] = view.inputs;
    format!(
        "Foundry at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         progress {} recipe {recipe}, in0 {}, in1 {}, out0 {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress,
        slot_text(in0),
        slot_text(in1),
        slot_text(view.output),
        addons.text(),
    )
}

/// One tank as the readout prints it: `fluid amount` in millibuckets, or
/// `empty`.
fn refinery_tank_text(tank: &Option<(String, i32)>) -> String {
    match tank {
        Some((fluid, amount)) => format!("{fluid} {amount}"),
        None => "empty".to_owned(),
    }
}

/// The refinery's line: the assembly and module count first, then the craft,
/// the two item slots and the four tanks (input, own output, module nodes).
pub(crate) fn refinery_line(
    pos: [i32; 3],
    view: &RefineryView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    format!(
        "Refinery at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         modules {}, progress {} recipe {recipe}, in0 {}, out0 {}, \
         tank-in {}, tank-out {}, tank-a {}, tank-b {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        view.modules,
        saved.machine.progress,
        slot_text(view.input),
        slot_text(view.output),
        refinery_tank_text(&saved.tanks[0]),
        refinery_tank_text(&saved.tanks[1]),
        refinery_tank_text(&saved.tanks[2]),
        refinery_tank_text(&saved.tanks[3]),
        addons.text(),
    )
}

/// The Fragment Forge's line: the assembly first, then its one input and three
/// output slots. The three slots are named `out0`–`out2`, so the harness can
/// assert the main product and the nickel byproduct in one read.
pub(crate) fn grinder_line(
    pos: [i32; 3],
    view: &GrinderView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    let [out0, out1, out2] = view.outputs;
    format!(
        "Fragment Forge at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         progress {} recipe {recipe}, input {}, out0 {}, out1 {}, out2 {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress,
        slot_text(view.input),
        slot_text(out0),
        slot_text(out1),
        slot_text(out2),
        addons.text(),
    )
}

/// The Atomic Forge's line: the eight-core assembly first, then the charge, the
/// three inputs and the one output. `charge` prints the active capacity so the
/// one-FE-short prime is readable in the transcript.
pub(crate) fn atomic_line(
    pos: [i32; 3],
    view: &AtomicView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    let [in0, in1, in2] = view.inputs;
    format!(
        "Atomic Forge at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         progress {} recipe {recipe}, in0 {}, in1 {}, in2 {}, out {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress,
        slot_text(in0),
        slot_text(in1),
        slot_text(in2),
        slot_text(view.output),
        addons.text(),
    )
}

/// The Deep Drill's line: the 26-core assembly first, then the buffer, the
/// node it currently targets below, and its one output slot.
pub(crate) fn deep_drill_line(
    pos: [i32; 3],
    view: &DeepDrillView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    format!(
        "Deep Drill at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         progress {} recipe {recipe}, node {}, out {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress,
        view.node.unwrap_or("none"),
        slot_text(view.output),
        addons.text(),
    )
}

/// The Enderic Laser arm's line: the buffer, the one-core assembly and the
/// aimed position (`none` until aimed).
pub(crate) fn laser_line(
    pos: [i32; 3],
    view: &LaserArmView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let target = saved
        .target
        .map_or_else(|| "none".to_owned(), |aim| format!("{aim:?}"));
    format!(
        "Enderic Laser at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         target {target}, progress {}, slot0 {}, slot1 {}, slot2 {}, {}, t={t}",
        saved.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.mining_progress,
        slot_text(view.slots[0]),
        slot_text(view.slots[1]),
        slot_text(view.slots[2]),
        addons.text(),
    )
}

/// The centrifuge's line: the assembly first, then the tank, the one input and the
/// two output slots (the same field order the pulverizer's and the chiller's use).
pub(crate) fn centrifuge_line(
    pos: [i32; 3],
    view: &CentrifugeView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    let [out0, out1] = view.outputs;
    format!(
        "Centrifuge at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         progress {} recipe {recipe}, tank {}, input {}, out0 {}, out1 {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress,
        tank_text(
            saved
                .tank
                .as_ref()
                .map(|(fluid, amount)| (fluid.as_str(), *amount)),
            CENTRIFUGE_TANK,
        ),
        slot_text(view.input),
        slot_text(out0),
        slot_text(out1),
        addons.text(),
    )
}

/// A tank as a line prints it: the fluid and its amount against the block's
/// declared capacity, or `empty`.
fn tank_text(tank: Option<(&str, i32)>, capacity: i32) -> String {
    match tank {
        Some((fluid, amount)) => format!("{fluid} {amount}/{capacity} mB"),
        None => format!("empty 0/{capacity} mB"),
    }
}

/// The chiller's line: the assembly first, then the tank and the one craft.
pub(crate) fn cooler_line(
    pos: [i32; 3],
    view: &CoolerView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    format!(
        "Industrial Chiller at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         progress {} recipe {recipe}, tank {}, out {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress,
        tank_text(
            saved
                .tank
                .as_ref()
                .map(|(fluid, amount)| (fluid.as_str(), *amount)),
            COOLER_TANK,
        ),
        slot_text(view.output),
        addons.text(),
    )
}

/// The lava generator's line: the assembly first (a machine that is not
/// assembled burns nothing), then the burn and the tank.
pub(crate) fn lava_line(
    pos: [i32; 3],
    view: &LavaView<'_>,
    capacity: i32,
    addons: &AddonView,
    t: i64,
) -> String {
    let saved = view.saved;
    let (core, quality) = view
        .core
        .map_or(("empty", 0), |(id, quality)| (id, quality));
    let recipe = if saved.machine.recipe.is_empty() {
        "none"
    } else {
        saved.machine.recipe.as_str()
    };
    format!(
        "Lava Generator at {pos:?}: {}/{} FE, assembled {} core {core} quality {quality}, \
         burning {}/{} ticks recipe {recipe}, tank {}, {}, t={t}",
        saved.machine.energy,
        capacity,
        if saved.assembly.assembled {
            "yes"
        } else {
            "no"
        },
        saved.machine.progress.max(0),
        saved.machine.max_burn,
        tank_text(
            saved
                .tank
                .as_ref()
                .map(|(fluid, amount)| (fluid.as_str(), *amount)),
            LAVA_TANK,
        ),
        addons.text(),
    )
}

/// The line `/oritech fluid` answers: what the tank holds after the game's own
/// insert, and how much of the request it took.
pub(crate) fn fluid_line(
    name: &str,
    pos: [i32; 3],
    fluid: &str,
    amount: i32,
    asked: i32,
    accepted: i32,
    capacity: i32,
) -> String {
    let tank = match fluid {
        "empty" => None,
        fluid => Some((fluid, amount)),
    };
    format!(
        "{name} at {pos:?}: tank {} (asked {asked}, accepted {accepted})",
        tank_text(tank, capacity)
    )
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::runtime::SPEED_ADDON;

    /// A test value read through the package's own reader (there is no registry dependency).
    fn json(text: &str) -> Value {
        Value::parse(text).unwrap_or_else(|| panic!("the test JSON is malformed: {text}"))
    }

    #[test]
    fn the_generator_declares_one_insert_only_slot() {
        let slots = container(GENERATOR).expect("the generator has a container");
        assert_eq!(slots.slots, GENERATOR_SLOTS, "one fuel slot");
        assert_eq!(slots.inputs, vec![FUEL_SLOT], "fuel may be inserted");
        assert_eq!(slots.outputs, Vec::<usize>::new(), "nothing may be taken");
        assert_eq!(
            slots.faces,
            std::array::from_fn(|_| vec![FUEL_SLOT]),
            "automation reaches the slot from every face"
        );
        assert_eq!(slots.menu, None, "no GUI in this slice");
        assert!(
            container(PULVERIZER).is_some(),
            "the pulverizer has one too"
        );
        assert!(
            container("minecraft:stone").is_none(),
            "a foreign block has none"
        );
    }

    #[test]
    fn the_pulverizer_declares_an_input_and_two_outputs() {
        let slots = container(PULVERIZER).expect("the pulverizer has a container");
        assert_eq!(slots.slots, PULVERIZER_SLOTS, "input and two outputs");
        assert_eq!(slots.inputs, vec![INPUT_SLOT], "the input may be filled");
        assert_eq!(
            slots.outputs,
            vec![OUTPUT_ONE, OUTPUT_TWO],
            "both outputs may be taken"
        );
        assert_eq!(
            slots.faces,
            std::array::from_fn(|_| (0..PULVERIZER_SLOTS).collect::<Vec<_>>()),
            "every face reaches every slot"
        );
    }

    #[test]
    fn the_buffers_are_the_jars_numbers() {
        let generator = battery(GENERATOR).expect("the generator has a buffer");
        assert_eq!(generator.capacity, GENERATOR_CAPACITY);
        assert_eq!(
            generator.max_insert, 0,
            "the generator's buffer is output only"
        );
        assert_eq!(generator.max_extract, GENERATOR_MAX_EXTRACT);
        assert_eq!(generator.insert_faces, [false; 6]);
        assert_eq!(generator.extract_faces, [true; 6]);

        let pulverizer = battery(PULVERIZER).expect("the pulverizer has a buffer");
        assert_eq!(pulverizer.capacity, PULVERIZER_CAPACITY);
        assert_eq!(pulverizer.max_insert, PULVERIZER_MAX_INSERT);
        assert_eq!(
            pulverizer.max_extract, 0,
            "the pulverizer's buffer is input only"
        );
        assert_eq!(pulverizer.insert_faces, [true; 6]);
        assert_eq!(pulverizer.extract_faces, [false; 6]);
        assert!(battery("minecraft:stone").is_none());
    }

    #[test]
    fn the_tick_s_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        assert_eq!(
            generator_state(&nbt),
            Generator::new(),
            "a fresh one is empty"
        );
        let generator = Generator {
            energy: 1_440,
            progress: 1_555,
            max_burn: 1_600,
        };
        store_generator(&mut nbt, &generator);
        assert_eq!(generator_state(&nbt), generator);
        assert_eq!(
            nbt.get(&KEY_ENERGY.into()),
            Some(&Tag::Int(1_440)),
            "the buffer is the int `energy` the energy capability reads"
        );

        let mut nbt = Compound::new();
        let pulverizer = Pulverizer {
            energy: 6_800,
            progress: 11,
            recipe: "oritech:pulverizer/bone".to_owned(),
        };
        store_pulverizer(&mut nbt, &pulverizer);
        assert_eq!(pulverizer_state(&nbt, PULVERIZER_CAPACITY), pulverizer);
        assert_eq!(
            nbt.get(&KEY_RECIPE.into()),
            Some(&Tag::String("oritech:pulverizer/bone".into())),
            "the recipe id is saved as a string"
        );
    }

    #[test]
    fn a_saved_buffer_above_its_capacity_is_clamped() {
        let mut nbt = Compound::new();
        nbt.insert(KEY_ENERGY.into(), Tag::Int(GENERATOR_CAPACITY + 5));
        assert_eq!(generator_state(&nbt).energy, GENERATOR_CAPACITY);
        nbt.insert(KEY_ENERGY.into(), Tag::Int(-5));
        assert_eq!(generator_state(&nbt).energy, 0);
    }

    #[test]
    fn the_info_lines_are_the_ones_the_e2e_asserts() {
        let generator = Generator {
            energy: 1_440,
            progress: 1_555,
            max_burn: 1_600,
        };
        assert_eq!(
            generator_line([0, 100, 0], &generator, Some(("minecraft:coal", 4)), 406),
            "Basic Generator at [0, 100, 0]: 1440/50000 FE, burning 1555/1600 ticks, \
             fuel minecraft:coal x4, t=406"
        );

        let pulverizer = Pulverizer {
            energy: 6_800,
            progress: 0,
            recipe: String::new(),
        };
        assert_eq!(
            pulverizer_line(
                [4, 100, 0],
                &pulverizer,
                [None, Some(("minecraft:bone_meal", 6)), None],
                PULVERIZER_CAPACITY,
                &AddonView::none(),
                563
            ),
            "Pulverizer at [4, 100, 0]: 6800/25000 FE, progress 0 recipe none, input empty, \
             out0 minecraft:bone_meal x6, out1 empty, addons none, t=563"
        );
    }

    #[test]
    fn a_working_pulverizer_prints_its_recipe_and_input() {
        let pulverizer = Pulverizer {
            energy: 9_648,
            progress: 11,
            recipe: "oritech:pulverizer/bone".to_owned(),
        };
        assert_eq!(
            pulverizer_line(
                [4, 100, 0],
                &pulverizer,
                [Some(("minecraft:bone", 1)), None, None],
                PULVERIZER_CAPACITY,
                &AddonView::none(),
                424
            ),
            "Pulverizer at [4, 100, 0]: 9648/25000 FE, progress 11 recipe \
             oritech:pulverizer/bone, input minecraft:bone x1, out0 empty, out1 empty, \
             addons none, t=424"
        );
    }

    // -- slice 2: the Powered Furnace and the machine cores -------------------

    #[test]
    fn the_furnace_declares_an_input_and_one_output() {
        let slots = container(FURNACE).expect("the furnace has a container");
        assert_eq!(slots.slots, FURNACE_SLOTS, "input and output");
        assert_eq!(slots.inputs, vec![INPUT_SLOT], "the input may be filled");
        assert_eq!(slots.outputs, vec![OUTPUT_ONE], "one output may be taken");
        assert_eq!(
            slots.faces,
            std::array::from_fn(|_| (0..FURNACE_SLOTS).collect::<Vec<_>>()),
            "every face reaches both slots"
        );
        assert_eq!(slots.menu, None, "no GUI in this slice");
    }

    #[test]
    fn the_furnace_buffer_is_the_jars_numbers() {
        let furnace = battery(FURNACE).expect("the furnace has a buffer");
        assert_eq!(furnace.capacity, FURNACE_CAPACITY);
        assert_eq!(furnace.capacity, 10_000, "FurnaceConfig.energyCapacity");
        assert_eq!(furnace.max_insert, FURNACE_MAX_INSERT);
        assert_eq!(furnace.max_insert, 256, "32 * 8");
        assert_eq!(furnace.max_extract, 0, "the furnace gives nothing back");
        assert_eq!(furnace.insert_faces, [true; 6]);
        assert_eq!(furnace.extract_faces, [false; 6]);
    }

    #[test]
    fn the_furnace_s_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        assert_eq!(
            furnace_state(&nbt, FURNACE_CAPACITY),
            FurnaceSaved::default(),
            "a fresh furnace is empty and unassembled"
        );
        let saved = FurnaceSaved {
            machine: Furnace {
                energy: 6_800,
                progress: 11,
                recipe: "minecraft:iron_ingot_from_smelting_iron_ore".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: vec![CORE_OFFSET],
                quality: 2.0,
            },
        };
        store_furnace(&mut nbt, &saved);
        assert_eq!(furnace_state(&nbt, FURNACE_CAPACITY), saved);
        assert_eq!(
            nbt.get(&KEY_ENERGY.into()),
            Some(&Tag::Int(6_800)),
            "the buffer is the int `energy` the energy capability reads"
        );
        assert_eq!(
            nbt.get(&KEY_ASSEMBLED.into()),
            Some(&Tag::Byte(1)),
            "the assembled flag is a byte, as a vanilla boolean state is"
        );
        assert_eq!(
            nbt.get(&KEY_CORES.into()),
            Some(&Tag::List(vec![Tag::Compound(Compound::from_iter([
                ("x".into(), Tag::Int(CORE_OFFSET[0])),
                ("y".into(), Tag::Int(CORE_OFFSET[1])),
                ("z".into(), Tag::Int(CORE_OFFSET[2])),
            ]))])),
            "upstream's `connectedCores`: a list of offsets"
        );
        assert_eq!(
            nbt.get(&KEY_QUALITY.into()),
            Some(&Tag::Float(2.0f32.to_bits())),
            "upstream's `coreQuality`"
        );
        // Overwriting with an unassembled furnace clears the core again.
        store_furnace(&mut nbt, &FurnaceSaved::default());
        assert_eq!(
            furnace_state(&nbt, FURNACE_CAPACITY),
            FurnaceSaved::default()
        );
        assert_eq!(nbt.get(&KEY_CORES.into()), Some(&Tag::List(Vec::new())));
    }

    #[test]
    fn a_furnace_buffer_above_its_capacity_is_clamped() {
        let mut nbt = Compound::new();
        nbt.insert(KEY_ENERGY.into(), Tag::Int(FURNACE_CAPACITY + 5));
        assert_eq!(
            furnace_state(&nbt, FURNACE_CAPACITY).machine.energy,
            FURNACE_CAPACITY
        );
        nbt.insert(KEY_ENERGY.into(), Tag::Int(-5));
        assert_eq!(furnace_state(&nbt, FURNACE_CAPACITY).machine.energy, 0);
    }

    #[test]
    fn the_furnace_line_is_the_one_the_e2e_asserts() {
        let assembled = FurnaceSaved {
            machine: Furnace {
                energy: 3_200,
                progress: 11,
                recipe: "minecraft:iron_ingot_from_smelting_iron_ore".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: vec![CORE_OFFSET],
                quality: 2.0,
            },
        };
        assert_eq!(
            furnace_line(
                [8, 100, 0],
                &FurnaceView {
                    saved: &assembled,
                    core: Some(("oritech:machine_core_2", 2)),
                    input: Some(("minecraft:iron_ore", 1)),
                    output: None,
                },
                FURNACE_CAPACITY,
                &AddonView::none(),
                424
            ),
            "Powered Furnace at [8, 100, 0]: 3200/10000 FE, assembled yes core \
             oritech:machine_core_2 quality 2, progress 11 recipe \
             minecraft:iron_ingot_from_smelting_iron_ore, input minecraft:iron_ore x1, out empty, \
             addons none, t=424"
        );

        let idle = FurnaceSaved::default();
        assert_eq!(
            furnace_line(
                [8, 100, 0],
                &FurnaceView {
                    saved: &idle,
                    core: None,
                    input: None,
                    output: Some(("minecraft:iron_ingot", 1)),
                },
                FURNACE_CAPACITY,
                &AddonView::none(),
                7
            ),
            "Powered Furnace at [8, 100, 0]: 0/10000 FE, assembled no core empty quality 0, \
             progress 0 recipe none, input empty, out minecraft:iron_ingot x1, addons none, t=7"
        );
    }

    // -- slice 3: the Industrial Chiller --------------------------------------

    #[test]
    fn the_cooler_declares_one_output_slot_and_no_item_input() {
        let slots = container(COOLER).expect("the chiller has a container");
        assert_eq!(slots.slots, COOLER_SLOTS, "one slot, and it is the output");
        assert_eq!(
            slots.inputs,
            Vec::<usize>::new(),
            "InventorySlotAssignment(0, 0, 0, 1): the chiller's input is fluid"
        );
        assert_eq!(
            slots.outputs,
            vec![COOLER_OUTPUT],
            "the one result may be taken"
        );
        assert_eq!(
            slots.faces,
            std::array::from_fn(|_| vec![COOLER_OUTPUT]),
            "automation reaches the output from every face"
        );
        assert_eq!(slots.menu, None, "no GUI in this slice");
    }

    #[test]
    fn the_cooler_buffer_is_the_jars_numbers() {
        let cooler = battery(COOLER).expect("the chiller has a buffer");
        assert_eq!(cooler.capacity, 50_000, "coolerData.energyCapacity");
        assert_eq!(cooler.max_insert, 256, "32 * 8");
        assert_eq!(cooler.max_extract, 0, "the chiller gives nothing back");
        assert_eq!(cooler.insert_faces, [true; 6]);
        assert_eq!(cooler.extract_faces, [false; 6]);
    }

    #[test]
    fn the_cooler_declares_one_four_bucket_tank_a_neighbour_can_fill() {
        let tanks = fluids(COOLER).expect("the chiller has a tank");
        assert_eq!(tanks.tanks, vec![COOLER_TANK], "one four-bucket tank");
        assert_eq!(tanks.inputs, vec![0], "a neighbour may fill it");
        assert_eq!(
            tanks.outputs,
            Vec::<usize>::new(),
            "nothing may drain it: the machine only takes fluid"
        );
        assert_eq!(
            tanks.faces,
            std::array::from_fn(|_| vec![0]),
            "every face reaches the tank"
        );
        assert!(
            fluids("minecraft:stone").is_none(),
            "a foreign block has none"
        );
        assert!(
            fluids(FURNACE).is_none(),
            "the furnace's input is an item, not a fluid"
        );
    }

    #[test]
    fn each_multiblock_assembles_at_its_own_core_offsets() {
        assert_eq!(
            core_offsets_for(FURNACE),
            Some(&[CORE_OFFSET][..]),
            "the furnace's core is one block above"
        );
        assert_eq!(
            core_offsets_for(COOLER),
            Some(&[COOLER_CORE_OFFSET][..]),
            "the chiller's core is one block north"
        );
        assert_eq!(
            core_offsets_for(ASSEMBLER),
            Some(&ASSEMBLER_CORE_OFFSETS[..]),
            "the assembler takes three cores: east, above, and both"
        );
        assert_eq!(
            core_offsets_for(GENERATOR),
            None,
            "a plain machine has no core"
        );
        assert_eq!(core_offsets_for(PULVERIZER), None);
        assert_eq!(core_offsets_for("minecraft:stone"), None);
    }

    #[test]
    fn the_cooler_s_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        assert_eq!(
            cooler_state(&nbt, COOLER_CAPACITY),
            CoolerSaved::default(),
            "a fresh chiller is empty, unassembled and has an empty tank"
        );
        let saved = CoolerSaved {
            machine: Cooler {
                energy: 43_600,
                progress: 11,
                recipe: "oritech:cooler/ice".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: vec![COOLER_CORE_OFFSET],
                quality: 2.0,
            },
            tank: Some(("minecraft:water".to_owned(), 1_000)),
        };
        store_cooler(&mut nbt, &saved);
        assert_eq!(cooler_state(&nbt, COOLER_CAPACITY), saved);
        assert_eq!(
            nbt.get(&KEY_ENERGY.into()),
            Some(&Tag::Int(43_600)),
            "the buffer is the int `energy` the energy capability reads"
        );
        assert_eq!(
            nbt.get(&KEY_ASSEMBLED.into()),
            Some(&Tag::Byte(1)),
            "the assembled flag is a byte, as a vanilla boolean state is"
        );
        assert_eq!(
            nbt.get(&"fluids".into()),
            Some(&Tag::List(vec![Tag::compound([
                ("Fluid", Tag::String("minecraft:water".into())),
                ("Amount", Tag::Int(1_000)),
            ])])),
            "the tank is the game's own `fluids` shape, so `fluid_insert` writes here too"
        );
        // Drained: the entry stays and reads as `minecraft:empty`.
        store_cooler(
            &mut nbt,
            &CoolerSaved {
                tank: None,
                ..saved
            },
        );
        assert_eq!(
            tank_state(&nbt, COOLER_TANK),
            None,
            "an empty tank is no tank"
        );
        assert_eq!(
            nbt.get(&"fluids".into()),
            Some(&Tag::List(vec![Tag::compound([
                ("Fluid", Tag::String("minecraft:empty".into())),
                ("Amount", Tag::Int(0)),
            ])])),
            "the entry keeps its place, as the game's writer does"
        );
    }

    #[test]
    fn a_cooler_tank_above_its_capacity_is_clamped() {
        let mut nbt = Compound::new();
        store_tank(
            &mut nbt,
            Some(("minecraft:water", COOLER_TANK + 5)),
            COOLER_TANK,
        );
        assert_eq!(
            tank_state(&nbt, COOLER_TANK),
            Some(("minecraft:water".to_owned(), COOLER_TANK))
        );
        store_tank(&mut nbt, Some(("minecraft:water", -5)), COOLER_TANK);
        assert_eq!(
            tank_state(&nbt, COOLER_TANK),
            None,
            "a negative amount is an empty tank"
        );
    }

    #[test]
    fn the_cooler_line_is_the_one_the_e2e_asserts() {
        let working = CoolerSaved {
            machine: Cooler {
                energy: 43_600,
                progress: 11,
                recipe: "oritech:cooler/ice".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: vec![COOLER_CORE_OFFSET],
                quality: 2.0,
            },
            tank: Some(("minecraft:water".to_owned(), 1_000)),
        };
        assert_eq!(
            cooler_line(
                [12, 100, 0],
                &CoolerView {
                    saved: &working,
                    core: Some(("oritech:machine_core_2", 2)),
                    output: None,
                },
                COOLER_CAPACITY,
                &AddonView::none(),
                424
            ),
            "Industrial Chiller at [12, 100, 0]: 43600/50000 FE, assembled yes core \
             oritech:machine_core_2 quality 2, progress 11 recipe oritech:cooler/ice, tank \
             minecraft:water 1000/4000 mB, out empty, addons none, t=424"
        );

        let idle = CoolerSaved::default();
        assert_eq!(
            cooler_line(
                [12, 100, 0],
                &CoolerView {
                    saved: &idle,
                    core: None,
                    output: Some(("minecraft:ice", 3)),
                },
                COOLER_CAPACITY,
                &AddonView::none(),
                7
            ),
            "Industrial Chiller at [12, 100, 0]: 0/50000 FE, assembled no core empty quality 0, \
             progress 0 recipe none, tank empty 0/4000 mB, out minecraft:ice x3, addons none, t=7"
        );
    }

    #[test]
    fn the_fluid_command_line_is_the_one_the_e2e_asserts() {
        assert_eq!(
            fluid_line(
                COOLER,
                [12, 100, 0],
                "minecraft:water",
                1_000,
                1_000,
                1_000,
                COOLER_TANK
            ),
            "oritech:cooler_block at [12, 100, 0]: tank minecraft:water 1000/4000 mB \
             (asked 1000, accepted 1000)"
        );
        assert_eq!(
            fluid_line(COOLER, [12, 100, 0], "empty", 0, 1_000, 0, COOLER_TANK),
            "oritech:cooler_block at [12, 100, 0]: tank empty 0/4000 mB (asked 1000, accepted 0)"
        );
    }

    #[test]
    fn the_slot_command_line_is_the_one_the_e2e_asserts() {
        // The harness route into a machine's output slots (the review's case).
        assert_eq!(
            slot_line(
                CENTRIFUGE,
                [8, 100, 10],
                1,
                Some(("oritech:carbon_fibre_strands".into(), 64)),
                64
            ),
            "oritech:centrifuge_block at [8, 100, 10]: slot 1 = \
             oritech:carbon_fibre_strands x64 (asked 64)."
        );
        assert_eq!(
            slot_line(CENTRIFUGE, [8, 100, 10], 1, None, 0),
            "oritech:centrifuge_block at [8, 100, 10]: slot 1 = empty (asked 0)."
        );
    }

    #[test]
    fn the_lava_generator_declares_an_output_only_buffer_and_one_tank() {
        // OritechConfig.generators.lavaGeneratorData:
        // `BasicMachineConfig(b, "lavaGeneratorData", 100_000, 0, 64 * 8, 64)`.
        let buffer = battery(LAVA).expect("the lava generator has a buffer");
        assert_eq!(buffer.capacity, 100_000, "energyCapacity");
        assert_eq!(buffer.max_insert, 0, "it gives energy, it does not take it");
        assert_eq!(buffer.max_extract, 512, "maxEnergyExtraction = 64 * 8");
        assert_eq!(
            buffer.insert_faces, [false; 6],
            "no face takes a fill: nothing can charge a generator"
        );
        assert_eq!(buffer.extract_faces, [true; 6], "a cable may drain it");
        // `FluidMultiblockGeneratorBlockEntity.fluidStorage`.
        let tanks = fluids(LAVA).expect("the lava generator has a tank");
        assert_eq!(tanks.tanks, vec![LAVA_TANK], "one four-bucket tank");
        assert_eq!(tanks.inputs, vec![0], "a bucket or a pipe may fill it");
        assert_eq!(
            tanks.outputs,
            Vec::<usize>::new(),
            "the machine only takes fluid: nothing may drain it"
        );
        assert_eq!(
            tanks.faces,
            std::array::from_fn(|_| vec![0]),
            "every face reaches the tank"
        );
        assert!(
            container(LAVA).is_none(),
            "no item slots are declared: the bucket path is the engine's fluid interaction \
             (PLAN-slice4.md, deviation 1)"
        );
    }

    #[test]
    fn the_tank_capacity_is_per_block() {
        assert_eq!(tank_capacity(COOLER), Some(COOLER_TANK));
        assert_eq!(tank_capacity(LAVA), Some(LAVA_TANK));
        assert_eq!(
            tank_capacity(FURNACE),
            None,
            "the furnace's input is an item, not a fluid"
        );
        assert_eq!(tank_capacity("minecraft:stone"), None);
        assert!(fluids(LAVA).is_some() && fluids(COOLER).is_some());
    }

    #[test]
    fn the_lava_generator_s_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        assert_eq!(
            lava_state(&nbt, LAVA_CAPACITY),
            LavaSaved::default(),
            "a fresh lava generator is empty, unassembled and has an empty tank"
        );
        let saved = LavaSaved {
            machine: LavaGenerator {
                energy: 7_680,
                progress: 0,
                max_burn: 120,
                recipe: "oritech:lavagen/lava".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: vec![LAVA_CORE_OFFSET],
                quality: 2.0,
            },
            tank: None,
        };
        store_lava(&mut nbt, &saved);
        assert_eq!(lava_state(&nbt, LAVA_CAPACITY), saved);
        assert_eq!(
            nbt.get(&KEY_ENERGY.into()),
            Some(&Tag::Int(7_680)),
            "the buffer is the int `energy` the energy capability reads"
        );
        assert_eq!(
            nbt.get(&KEY_STORED_BURN.into()),
            Some(&Tag::Int(120)),
            "storedBurn is the same key the basic generator writes"
        );
        assert_eq!(
            nbt.get(&KEY_RECIPE.into()),
            Some(&Tag::String("oritech:lavagen/lava".into())),
            "the recipe is saved, so a reload continues the burn"
        );
        assert_eq!(
            nbt.get(&KEY_ASSEMBLED.into()),
            Some(&Tag::Byte(1)),
            "the assembled flag is the multiblock's own byte"
        );
        assert_eq!(
            nbt.get(&"fluids".into()),
            Some(&Tag::List(vec![Tag::compound([
                ("Fluid", Tag::String("minecraft:empty".into())),
                ("Amount", Tag::Int(0)),
            ])])),
            "an emptied tank keeps its entry, in the game's own `fluids` shape"
        );
        let filled = LavaSaved {
            tank: Some(("minecraft:lava".to_owned(), 100)),
            ..saved
        };
        store_lava(&mut nbt, &filled);
        assert_eq!(lava_state(&nbt, LAVA_CAPACITY).tank, filled.tank);
    }

    #[test]
    fn a_lava_tank_above_its_capacity_is_clamped() {
        let mut nbt = Compound::new();
        store_tank(&mut nbt, Some(("minecraft:lava", LAVA_TANK + 5)), LAVA_TANK);
        assert_eq!(
            tank_state(&nbt, LAVA_TANK),
            Some(("minecraft:lava".to_owned(), LAVA_TANK))
        );
        store_tank(&mut nbt, Some(("minecraft:lava", -5)), LAVA_TANK);
        assert_eq!(tank_state(&nbt, LAVA_TANK), None);
    }

    #[test]
    fn the_lava_generator_line_is_the_one_the_e2e_asserts() {
        let burning = LavaSaved {
            machine: LavaGenerator {
                energy: 3_840,
                progress: 60,
                max_burn: 120,
                recipe: "oritech:lavagen/lava".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: vec![LAVA_CORE_OFFSET],
                quality: 2.0,
            },
            tank: Some(("minecraft:lava".to_owned(), 100)),
        };
        assert_eq!(
            lava_line(
                [20, 100, 4],
                &LavaView {
                    saved: &burning,
                    core: Some(("oritech:machine_core_2", 2)),
                },
                LAVA_CAPACITY,
                &AddonView::none(),
                424
            ),
            "Lava Generator at [20, 100, 4]: 3840/100000 FE, assembled yes core \
             oritech:machine_core_2 quality 2, burning 60/120 ticks recipe \
             oritech:lavagen/lava, tank minecraft:lava 100/4000 mB, addons none, t=424"
        );

        let idle = LavaSaved::default();
        assert_eq!(
            lava_line(
                [20, 100, 4],
                &LavaView {
                    saved: &idle,
                    core: None,
                },
                LAVA_CAPACITY,
                &AddonView::none(),
                7
            ),
            "Lava Generator at [20, 100, 4]: 0/100000 FE, assembled no core empty quality 0, \
             burning 0/0 ticks recipe none, tank empty 0/4000 mB, addons none, t=7"
        );
    }

    #[test]
    fn the_fuel_command_line_is_the_lava_generators_own_capacity() {
        assert_eq!(
            fluid_line(
                LAVA,
                [20, 100, 4],
                "minecraft:lava",
                100,
                100,
                100,
                LAVA_TANK
            ),
            "oritech:lava_generator_block at [20, 100, 4]: tank minecraft:lava 100/4000 mB \
             (asked 100, accepted 100)"
        );
    }

    #[test]
    fn the_energy_push_plan_is_per_generator() {
        let (extract, targets) = push_plan(GENERATOR).expect("the basic generator pushes");
        assert_eq!(extract, 256, "basicGeneratorData.maxEnergyExtraction");
        assert_eq!(targets.len(), 6, "its six neighbours");
        for side in Direction::ALL {
            let [x, y, z] = side.normal();
            assert!(
                targets.contains(&([x, y, z], [-x, -y, -z])),
                "the basic generator pushes {side:?}"
            );
        }
        let (extract, targets) = push_plan(LAVA).expect("the lava generator pushes");
        assert_eq!(
            extract, 512,
            "lavaGeneratorData.maxEnergyExtraction = 64 * 8"
        );
        assert_eq!(
            targets,
            lava_output_targets(),
            "its ten targets are the pure rule's list"
        );
        assert!(
            push_plan(PULVERIZER).is_none(),
            "a machine that spends FE is not a source"
        );
        assert!(push_plan("minecraft:stone").is_none());
    }

    // -- slice 5: the addon system --------------------------------------------

    #[test]
    fn the_burst_counter_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        assert_eq!(burst_state(&nbt), Burst::default(), "a fresh machine");
        store_burst(&mut nbt, Burst { remaining: 227 });
        assert_eq!(burst_state(&nbt).remaining, 227);
        assert_eq!(
            nbt.get(&KEY_BURST.into()),
            Some(&Tag::Int(227)),
            "the counter is a saved int"
        );
        assert_eq!(
            burst_state(&nbt).clamped(0).remaining,
            0,
            "removing the burst addon clamps the stored counter"
        );
    }

    #[test]
    fn a_capacitor_keeps_a_buffer_above_the_machines_own_capacity() {
        let mut nbt = Compound::new();
        nbt.insert(KEY_ENERGY.into(), Tag::Int(1_000_000));
        assert_eq!(
            pulverizer_state(&nbt, PULVERIZER_CAPACITY).energy,
            PULVERIZER_CAPACITY,
            "without the addon the saved value is clamped as before"
        );
        let addons = Addons::gather(&["oritech:machine_capacitor_addon"], ADDON_MODE);
        assert_eq!(
            pulverizer_state(&nbt, addons.capacity(PULVERIZER_CAPACITY)).energy,
            1_000_000,
            "the capacitor's room is what the reader clamps against"
        );
    }

    #[test]
    fn the_readout_names_a_machines_addons_and_its_burst_counter() {
        let state = Pulverizer {
            energy: 100,
            progress: 0,
            recipe: String::new(),
        };
        let capacitor = AddonView {
            names: "speed+capacitor".to_owned(),
            burst: 0,
            burst_max: 0,
            redstone: None,
        };
        assert_eq!(
            pulverizer_line(
                [4, 100, 0],
                &state,
                [None, None, None],
                2_025_000,
                &capacitor,
                9
            ),
            "Pulverizer at [4, 100, 0]: 100/2025000 FE, progress 0 recipe none, input empty, \
             out0 empty, out1 empty, addons speed+capacitor, t=9"
        );
        let bursting = AddonView {
            names: "burst".to_owned(),
            burst: 227,
            burst_max: 240,
            redstone: None,
        };
        assert_eq!(
            pulverizer_line(
                [4, 100, 0],
                &state,
                [None, None, None],
                PULVERIZER_CAPACITY,
                &bursting,
                9
            ),
            "Pulverizer at [4, 100, 0]: 100/25000 FE, progress 0 recipe none, input empty, \
             out0 empty, out1 empty, addons burst burst 227/240, t=9"
        );
    }

    // -- slice 6: the Control Unit Addon --------------------------------------

    #[test]
    fn the_redstone_flag_reads_back_from_the_compound_it_wrote() {
        // `MachineBlockEntity.saveAdditional`'s `nbt.putBoolean("oritech.redstone", …)`,
        // which a vanilla compound writes as a byte.
        let mut nbt = Compound::new();
        assert!(!redstone_state(&nbt), "a fresh machine is not disabled");
        store_redstone(&mut nbt, true);
        assert!(redstone_state(&nbt));
        assert_eq!(
            nbt.get(&KEY_REDSTONE.into()),
            Some(&Tag::Byte(1)),
            "upstream's boolean is a byte"
        );
        store_redstone(&mut nbt, false);
        assert!(!redstone_state(&nbt));
        assert_eq!(nbt.get(&KEY_REDSTONE.into()), Some(&Tag::Byte(0)));
    }

    #[test]
    fn the_readout_names_the_redstone_addon_and_its_gate() {
        let state = Pulverizer {
            energy: 10_000,
            progress: 0,
            recipe: String::new(),
        };
        let slots = [Some(("minecraft:bone", 1)), None, None];
        let gated = AddonView {
            names: "redstone".to_owned(),
            burst: 0,
            burst_max: 0,
            redstone: Some(true),
        };
        assert_eq!(
            pulverizer_line([20, 100, 0], &state, slots, PULVERIZER_CAPACITY, &gated, 7),
            "Pulverizer at [20, 100, 0]: 10000/25000 FE, progress 0 recipe none, \
             input minecraft:bone x1, out0 empty, out1 empty, addons redstone redstone disabled, t=7"
        );
        let released = AddonView {
            names: "redstone".to_owned(),
            burst: 0,
            burst_max: 0,
            redstone: Some(false),
        };
        assert_eq!(
            pulverizer_line(
                [20, 100, 0],
                &state,
                [None, None, None],
                PULVERIZER_CAPACITY,
                &released,
                7
            ),
            "Pulverizer at [20, 100, 0]: 10000/25000 FE, progress 0 recipe none, \
             input empty, out0 empty, out1 empty, addons redstone redstone enabled, t=7"
        );
        // No control unit, no redstone field: the line every earlier phase reads.
        let plain = AddonView {
            names: "speed".to_owned(),
            burst: 0,
            burst_max: 0,
            redstone: None,
        };
        assert_eq!(
            pulverizer_line(
                [20, 100, 0],
                &state,
                [None, None, None],
                PULVERIZER_CAPACITY,
                &plain,
                7
            ),
            "Pulverizer at [20, 100, 0]: 10000/25000 FE, progress 0 recipe none, \
             input empty, out0 empty, out1 empty, addons speed, t=7"
        );
    }

    // Slice 7 is data: the deliverable is `data/oritech/recipe/crafting/*.json` and the tags that
    // make its ingredients resolve. These three tests are that data's only unit-level gate, so
    // they read the files the package ships (`data/` travels beside `src/` in the crate root).

    /// The recipe files this package ships, as `(path under the recipe root, parsed json)`.
    fn carried_recipes() -> Vec<(String, Value)> {
        fn walk(dir: &std::path::Path, out: &mut Vec<std::path::PathBuf>) {
            let Ok(entries) = std::fs::read_dir(dir) else {
                return;
            };
            for entry in entries.flatten() {
                let path = entry.path();
                if path.is_dir() {
                    walk(&path, out);
                } else if path.extension().is_some_and(|e| e == "json") {
                    out.push(path);
                }
            }
        }

        let root = std::path::Path::new(env!("CARGO_MANIFEST_DIR")).join("data/oritech/recipe");
        let mut files = Vec::new();
        walk(&root, &mut files);
        files.sort();
        files
            .into_iter()
            .map(|path| {
                let text = std::fs::read_to_string(&path)
                    .unwrap_or_else(|e| panic!("{} is unreadable: {e}", path.display()));
                let recipe =
                    Value::parse(&text).unwrap_or_else(|| panic!("{} is not JSON", path.display()));
                let name = path
                    .strip_prefix(&root)
                    .expect("walked from the recipe root")
                    .display()
                    .to_string();
                (name, recipe)
            })
            .collect()
    }

    /// Every ingredient of a vanilla-typed recipe, as written in the file.
    fn ingredients_of(recipe: &Value) -> Vec<&Value> {
        let mut out = Vec::new();
        if let Some(key) = recipe.get("key").and_then(|k| k.as_object()) {
            out.extend(key.values());
        }
        if let Some(list) = recipe.get("ingredients").and_then(|i| i.as_array()) {
            out.extend(list.iter());
        }
        if let Some(single) = recipe.get("ingredient") {
            out.push(single);
        }
        out
    }

    /// Whether this package's `assets/` carries an item definition for `id` (the engine registers
    /// an item from `assets/<ns>/items/<path>.json`; an id without one is not a known item).
    fn declared(id: &str) -> bool {
        let Some((namespace, name)) = id.split_once(':') else {
            return false;
        };
        std::path::Path::new(env!("CARGO_MANIFEST_DIR"))
            .join(format!("assets/{namespace}/items/{name}.json"))
            .is_file()
    }

    /// A tag's values, when this package ships `data/<ns>/tags/item/<name>.json`.
    fn tag_values(tag: &str) -> Option<Vec<String>> {
        let (namespace, name) = tag.split_once(':')?;
        let path = std::path::Path::new(env!("CARGO_MANIFEST_DIR"))
            .join(format!("data/{namespace}/tags/item/{name}.json"));
        let text = std::fs::read_to_string(path).ok()?;
        let json: Value = Value::parse(&text)?;
        Some(
            json["values"]
                .as_array()?
                .iter()
                .filter_map(|value| value.as_str().map(str::to_owned))
                .collect(),
        )
    }

    /// The recipes a vanilla crafting, cooking or table type loads. The mod's own machine
    /// recipes (`oritech:pulverizer`, `oritech:cooler`, `oritech:lava_generator`) have their own
    /// parser in `runtime.rs` and are crafted by the machines, not by the engine's crafting copy.
    fn engine_recipes() -> Vec<(String, Value)> {
        carried_recipes()
            .into_iter()
            .filter(|(_, recipe)| {
                !recipe["type"]
                    .as_str()
                    .unwrap_or_default()
                    .starts_with("oritech:")
            })
            .collect()
    }

    #[test]
    fn the_carried_recipes_are_the_bare_form_the_engine_loads() {
        let recipes = engine_recipes();
        assert_eq!(
            recipes.len(),
            23,
            "the port carries twenty-one crafting recipes and two smelting recipes: {} found ({:?})",
            recipes.len(),
            recipes.iter().map(|(path, _)| path).collect::<Vec<_>>()
        );
        for (path, recipe) in &recipes {
            let ingredients = ingredients_of(recipe);
            assert!(!ingredients.is_empty(), "{path} declares no ingredient");
            for ingredient in ingredients {
                let id = ingredient.as_str().unwrap_or_else(|| {
                    panic!(
                        "{path}: the ingredient {ingredient} is not the bare form — 26.3's loader \
                         refuses an object or a nested list and drops the whole recipe"
                    )
                });
                assert!(
                    id.starts_with('#') || id.contains(':'),
                    "{path}: the ingredient '{id}' is not a namespaced id or a #tag"
                );
            }
            let result = &recipe["result"];
            assert!(
                result["id"].is_string(),
                "{path}: the result is not {{\"id\": …, \"count\": n}}"
            );
            assert!(
                result["count"].as_u64().is_some_and(|count| count >= 1),
                "{path}: the result has no positive count"
            );
        }
    }

    /// Whether one written ingredient resolves here: a vanilla id the engine has, an id this
    /// package declares, or a tag whose every value resolves. Panics with the recipe's path, so a
    /// broken file names itself.
    fn ingredient_resolves(path: &str, id: &str) {
        match id.strip_prefix('#') {
            Some(tag) if tag.starts_with("minecraft:") => {
                // The engine ships vanilla's tags (coals, planks, sand, logs, *_ores).
            }
            Some(tag) => {
                let values = tag_values(tag).unwrap_or_else(|| {
                    panic!(
                        "{path}: the tag #{tag} is not in this package — the ingredient \
                         resolves to nothing and 26.3 drops the recipe"
                    )
                });
                assert!(!values.is_empty(), "{path}: the tag #{tag} has no value");
                for value in values {
                    let value = value.trim_start_matches('#');
                    assert!(
                        value.starts_with("minecraft:") || declared(value),
                        "{path}: #{tag} names {value}, which neither the engine nor this \
                         package declares"
                    );
                }
            }
            None => assert!(
                id.starts_with("minecraft:") || declared(id),
                "{path}: the ingredient {id} is not declared by this package"
            ),
        }
    }

    #[test]
    fn every_carried_recipe_resolves_in_this_package() {
        let recipes = engine_recipes();
        assert!(!recipes.is_empty(), "no carried recipe to resolve");
        for (path, recipe) in &recipes {
            for ingredient in ingredients_of(recipe) {
                let Some(id) = ingredient.as_str() else {
                    continue;
                };
                ingredient_resolves(path, id);
            }
            let result = recipe["result"]["id"].as_str().unwrap_or_default();
            assert!(
                result.starts_with("minecraft:") || declared(result),
                "{path}: the result {result} is not declared by this package"
            );
        }
    }

    #[test]
    fn the_generator_recipe_costs_the_components_this_slice_ships() {
        let recipes = engine_recipes();
        let (path, recipe) = recipes
            .iter()
            .find(|(path, _)| path == "crafting/basicgen.json")
            .expect("the generator's crafting recipe is carried");
        assert_eq!(
            recipe["pattern"],
            json(r#"["fff", "fcf", "sbs"]"#),
            "{path}: the jar's pattern"
        );
        assert_eq!(
            recipe["key"]["f"], "#c:ingots/nickel",
            "{path}: five nickel ingots"
        );
        assert_eq!(
            recipe["key"]["c"], "#c:ingots/copper",
            "{path}: two copper ingots"
        );
        assert_eq!(
            recipe["key"]["s"], "oritech:magnetic_coil",
            "{path}: two magnetic coils"
        );
        assert_eq!(
            recipe["key"]["b"], "#c:player_workstations/furnaces",
            "{path}: one furnace"
        );
        let pattern: String = ["fff", "fcf", "sbs"].concat();
        assert_eq!(pattern.matches('f').count(), 5, "{path}: five nickel");
        assert_eq!(pattern.matches('s').count(), 2, "{path}: two coils");
        assert_eq!(
            recipe["result"],
            json(r#"{"count": 1, "id": "oritech:basic_generator_block"}"#),
            "{path}: one generator"
        );
    }

    #[test]
    fn every_carried_assembler_recipe_has_four_bare_ingredients_and_resolves() {
        let recipes: Vec<(String, Value)> = carried_recipes()
            .into_iter()
            .filter(|(_, recipe)| recipe["type"] == "oritech:assembler")
            .collect();
        assert_eq!(
            recipes.len(),
            5,
            "the slice carries five assembler recipes whose ingredients and results resolve: {} \
             found ({:?})",
            recipes.len(),
            recipes.iter().map(|(path, _)| path).collect::<Vec<_>>()
        );
        for (path, recipe) in &recipes {
            let ingredients = recipe["ingredients"]
                .as_array()
                .unwrap_or_else(|| panic!("{path}: no ingredients"));
            assert_eq!(ingredients.len(), ASSEMBLER_INPUTS, "{path}: four inputs");
            for ingredient in ingredients {
                let id = ingredient.as_str().unwrap_or_else(|| {
                    panic!(
                        "{path}: the ingredient {ingredient} is not the bare form — a 1.21.1 \
                         object is what 26.3's loader refuses"
                    )
                });
                ingredient_resolves(path, id);
            }
            let results = recipe["results"]
                .as_array()
                .unwrap_or_else(|| panic!("{path}: no results"));
            assert_eq!(results.len(), 1, "{path}: the machine has one output slot");
            let result = results[0]["id"].as_str().unwrap_or_default();
            assert!(
                result.starts_with("minecraft:") || declared(result),
                "{path}: the result {result} is not declared by this package"
            );
            assert!(
                results[0]["count"].as_u64().is_some_and(|count| count >= 1),
                "{path}: the result has no positive count"
            );
            assert!(
                recipe["time"].as_u64().is_some_and(|time| time > 0),
                "{path}: no positive time"
            );
        }
        // The motor recipe the in-game leg primes: 48 ticks, two motors.
        let (path, motor) = recipes
            .iter()
            .find(|(path, _)| path == "assembler/motor.json")
            .expect("the motor recipe is carried");
        assert_eq!(motor["time"], 48, "{path}: the jar's time");
        assert_eq!(
            motor["results"][0],
            json(r#"{"count": 2, "id": "oritech:motor"}"#),
            "{path}: two motors"
        );
    }

    #[test]
    fn the_assembler_declares_four_inputs_one_output_and_its_own_buffer() {
        let container = container(ASSEMBLER).expect("the assembler has a container");
        assert_eq!(container.slots, ASSEMBLER_SLOTS, "five slots");
        assert_eq!(container.inputs, vec![0, 1, 2, 3], "four inputs");
        assert_eq!(container.outputs, vec![4], "one output");
        assert_eq!(
            container.faces,
            std::array::from_fn(|_| (0..ASSEMBLER_SLOTS).collect::<Vec<usize>>()),
            "automation reaches every slot from every face"
        );
        let battery = battery(ASSEMBLER).expect("the assembler has a buffer");
        assert_eq!(battery.capacity, ASSEMBLER_CAPACITY);
        assert_eq!(battery.capacity, 50_000);
        assert_eq!(battery.max_insert, ASSEMBLER_MAX_INSERT);
        assert_eq!(battery.max_insert, 1_024, "the jar's 128 * 8");
        assert_eq!(battery.max_extract, 0, "the machine gives no energy out");
        assert_eq!(battery.insert_faces, [true; 6]);
        assert_eq!(
            addon_slots(ASSEMBLER),
            &[[0, 0, -1], [0, 0, 2], [1, 0, 0]],
            "three addon slots, the most any delivered machine has"
        );
        assert!(
            fluids(ASSEMBLER).is_none(),
            "the assembler has no tank: /oritech fluid must refuse it"
        );
    }

    #[test]
    fn the_assembler_s_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        let fresh = assembler_state(&nbt, ASSEMBLER_CAPACITY);
        assert_eq!(
            fresh,
            AssemblerSaved::default(),
            "a fresh assembler is empty"
        );

        let saved = AssemblerSaved {
            machine: Assembler {
                energy: 6_144,
                progress: 11,
                recipe: "oritech:assembler/motor".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: ASSEMBLER_CORE_OFFSETS.to_vec(),
                quality: 2.0,
            },
        };
        store_assembler(&mut nbt, &saved);
        assert_eq!(assembler_state(&nbt, ASSEMBLER_CAPACITY), saved);
        assert_eq!(
            read_int(&nbt, KEY_PROGRESS),
            11,
            "upstream's own progress key"
        );
        assert_eq!(
            read_string(&nbt, KEY_RECIPE),
            "oritech:assembler/motor",
            "the recipe the operation belongs to"
        );
    }

    #[test]
    fn the_assembler_line_prints_its_three_cores_its_four_inputs_and_its_output() {
        let saved = AssemblerSaved {
            machine: Assembler {
                energy: 6_144,
                progress: 0,
                recipe: "oritech:assembler/motor".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: ASSEMBLER_CORE_OFFSETS.to_vec(),
                quality: 2.0,
            },
        };
        assert_eq!(
            assembler_line(
                [0, 100, 12],
                &AssemblerView {
                    saved: &saved,
                    core: Some((
                        "oritech:machine_core_1+oritech:machine_core_2+oritech:machine_core_3",
                        2
                    )),
                    inputs: [
                        Some(("oritech:nickel_ingot", 1)),
                        Some(("oritech:steel_ingot", 2)),
                        Some(("oritech:magnetic_coil", 2)),
                        None,
                    ],
                    output: None,
                },
                ASSEMBLER_CAPACITY,
                &AddonView::none(),
                42,
            ),
            "Assembler at [0, 100, 12]: 6144/50000 FE, assembled yes core \
             oritech:machine_core_1+oritech:machine_core_2+oritech:machine_core_3 quality 2, \
             progress 0 recipe oritech:assembler/motor, in0 oritech:nickel_ingot x1, \
             in1 oritech:steel_ingot x2, in2 oritech:magnetic_coil x2, in3 empty, out0 empty, \
             addons none, t=42"
        );
        // An unassembled machine says so and names no core.
        let idle = AssemblerSaved {
            machine: Assembler::new(),
            assembly: Assembly::default(),
        };
        let line = assembler_line(
            [4, 100, 12],
            &AssemblerView {
                saved: &idle,
                core: None,
                inputs: [None; ASSEMBLER_INPUTS],
                output: None,
            },
            ASSEMBLER_CAPACITY,
            &AddonView::none(),
            43,
        );
        assert!(
            line.contains("assembled no core empty quality 0, progress 0 recipe none"),
            "{line}"
        );
    }

    // -----------------------------------------------------------------------
    // Slice 9: the Centrifuge
    // -----------------------------------------------------------------------

    #[test]
    fn the_centrifuge_declares_one_input_two_outputs_its_own_buffer_and_an_eight_bucket_tank() {
        let container = container(CENTRIFUGE).expect("the centrifuge has a container");
        assert_eq!(container.slots, CENTRIFUGE_SLOTS, "three slots");
        assert_eq!(container.inputs, vec![0], "one input");
        assert_eq!(container.outputs, vec![1, 2], "two outputs");
        assert_eq!(
            container.faces,
            std::array::from_fn(|_| (0..CENTRIFUGE_SLOTS).collect::<Vec<usize>>()),
            "automation reaches every slot from every face"
        );
        assert_eq!(container.menu, None, "no GUI in this slice");
        let battery = battery(CENTRIFUGE).expect("the centrifuge has a buffer");
        assert_eq!(battery.capacity, CENTRIFUGE_CAPACITY);
        assert_eq!(battery.capacity, 10_000, "the jar's own figure");
        assert_eq!(battery.max_insert, CENTRIFUGE_MAX_INSERT);
        assert_eq!(battery.max_insert, 512, "the jar's 64 * 8");
        assert_eq!(battery.max_extract, 0, "the machine gives no energy out");
        let tanks = fluids(CENTRIFUGE).expect("the centrifuge declares its Fluid Addon tank");
        assert_eq!(tanks.tanks, vec![CENTRIFUGE_TANK]);
        assert_eq!(tanks.tanks, vec![8_000], "eight buckets");
        assert_eq!(tank_capacity(CENTRIFUGE), Some(8_000));
        assert!(
            fluids(ASSEMBLER).is_none(),
            "the tank is per block: the assembler still has none"
        );
        assert_eq!(
            addon_slots(CENTRIFUGE),
            &[[0, 0, -1], [0, 0, 1]],
            "the Fluid Addon's two slots, north and south"
        );
        assert_eq!(
            core_offsets_for(CENTRIFUGE),
            Some(&[[0, 1, 0]][..]),
            "one core above, the furnace's offset"
        );
    }

    #[test]
    fn the_centrifuge_s_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        assert_eq!(
            centrifuge_state(&nbt, CENTRIFUGE_CAPACITY),
            CentrifugeSaved::default(),
            "a fresh centrifuge is empty"
        );
        let saved = CentrifugeSaved {
            machine: Centrifuge {
                energy: 3_200,
                progress: 17,
                recipe: "oritech:centrifuge/carbon".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: vec![CENTRIFUGE_CORE_OFFSET],
                quality: 2.0,
            },
            tank: Some(("minecraft:water".to_owned(), 250)),
        };
        store_centrifuge(&mut nbt, &saved);
        assert_eq!(centrifuge_state(&nbt, CENTRIFUGE_CAPACITY), saved);
        assert_eq!(
            tank_state(&nbt, CENTRIFUGE_TANK),
            Some(("minecraft:water".to_owned(), 250)),
            "the tank is written in the game's own `fluids` shape"
        );
        assert_eq!(read_int(&nbt, KEY_PROGRESS), 17);
    }

    #[test]
    fn the_centrifuge_line_prints_its_core_tank_input_and_two_outputs() {
        let saved = CentrifugeSaved {
            machine: Centrifuge {
                energy: 3_200,
                progress: 0,
                recipe: "oritech:centrifuge/carbon".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: vec![CENTRIFUGE_CORE_OFFSET],
                quality: 2.0,
            },
            tank: Some(("minecraft:water".to_owned(), 250)),
        };
        assert_eq!(
            centrifuge_line(
                [8, 100, 10],
                &CentrifugeView {
                    saved: &saved,
                    core: Some(("oritech:machine_core_2", 2)),
                    input: None,
                    outputs: [Some(("oritech:carbon_fibre_strands", 1)), None],
                },
                CENTRIFUGE_CAPACITY,
                &AddonView::none(),
                42,
            ),
            "Centrifuge at [8, 100, 10]: 3200/10000 FE, assembled yes core \
             oritech:machine_core_2 quality 2, progress 0 recipe oritech:centrifuge/carbon, \
             tank minecraft:water 250/8000 mB, input empty, out0 oritech:carbon_fibre_strands x1, \
             out1 empty, addons none, t=42"
        );
        let idle = CentrifugeSaved::default();
        let line = centrifuge_line(
            [12, 100, 10],
            &CentrifugeView {
                saved: &idle,
                core: None,
                input: Some(("minecraft:dirt", 1)),
                outputs: [None, None],
            },
            CENTRIFUGE_CAPACITY,
            &AddonView::none(),
            43,
        );
        assert!(
            line.contains(
                "assembled no core empty quality 0, progress 0 recipe none, tank empty \
                 0/8000 mB, input minecraft:dirt x1, out0 empty, out1 empty, addons none"
            ),
            "{line}"
        );
    }

    #[test]
    fn every_carried_centrifuge_recipe_is_the_bare_form_and_resolves() {
        let recipes: Vec<(String, Value)> = carried_recipes()
            .into_iter()
            .filter(|(_, recipe)| {
                recipe["type"]
                    .as_str()
                    .is_some_and(|kind| kind.starts_with("oritech:centrifuge"))
            })
            .collect();
        assert_eq!(
            recipes.len(),
            2,
            "the slice carries the carbon and the clay file: {} found ({:?})",
            recipes.len(),
            recipes.iter().map(|(path, _)| path).collect::<Vec<_>>()
        );
        for (path, recipe) in &recipes {
            let ingredients = recipe["ingredients"]
                .as_array()
                .unwrap_or_else(|| panic!("{path}: no ingredients"));
            assert_eq!(ingredients.len(), 1, "{path}: one input slot");
            for ingredient in ingredients {
                let id = ingredient.as_str().unwrap_or_else(|| {
                    panic!(
                        "{path}: the ingredient {ingredient} is not the bare form — 26.3's \
                         loader refuses the 1.21.1 object and drops the recipe"
                    )
                });
                ingredient_resolves(path, id);
            }
            let results = recipe["results"]
                .as_array()
                .unwrap_or_else(|| panic!("{path}: no results"));
            assert!(
                !results.is_empty() && results.len() <= 2,
                "{path}: two outputs"
            );
            for result in results {
                let id = result["id"].as_str().unwrap_or_default();
                assert!(
                    id.starts_with("minecraft:") || declared(id),
                    "{path}: the result {id} is not declared by this package"
                );
            }
            assert!(
                recipe["fluidOutputs"].is_null(),
                "{path}: a fluid output has nowhere to go in this package"
            );
        }
        let (path, carbon) = recipes
            .iter()
            .find(|(path, _)| path == "centrifuge/carbon.json")
            .expect("the jar's carbon file is carried");
        assert_eq!(carbon["time"], 50, "{path}: the jar's time");
        assert_eq!(
            carbon["results"][0],
            json(r#"{"count": 1, "id": "oritech:carbon_fibre_strands"}"#),
            "{path}: one carbon fibre strand"
        );
        let (path, clay) = recipes
            .iter()
            .find(|(path, _)| path == "centrifuge/fluid/clay.json")
            .expect("the jar's clay file is carried");
        assert_eq!(clay["time"], 100, "{path}: the jar's time");
        assert_eq!(
            clay["fluidInput"],
            json(r#"{"amount": 250, "fluid": "minecraft:water"}"#),
            "{path}: 250 mB of water"
        );
        assert_eq!(
            clay["results"][0],
            json(r#"{"count": 1, "id": "minecraft:clay"}"#),
            "{path}: one clay"
        );
    }

    #[test]
    fn the_package_declares_the_still_fluids_its_recipes_name() {
        // 0.2.20: `declare_fluid` in `Hooks::register` must name exactly the
        // fluids the carried snow/sheolfire recipes consume, or the engine
        // refuses them at the tank (`accepted 0`, phases U/Y1 before).
        // Slice 13 adds the other fifteen: the refinery *makes* them, and a
        // tank can only hold (and a pipe only drain) a declared fluid.
        assert_eq!(
            declared_fluids(),
            &[
                "still_biofuel",
                "still_diesel",
                "still_fuel",
                "still_heavy_oil",
                "still_mineral_slurry",
                "still_molten_adamant",
                "still_molten_biosteel",
                "still_molten_duratium",
                "still_molten_energite",
                "still_molten_fluxite",
                "still_naphtha",
                "still_oil",
                "still_sheol_fire",
                "still_silicon_wash",
                "still_steam",
                "still_strange_matter",
                "still_sulfuric_acid",
            ]
        );
        assert_eq!(STILL_STEAM, "oritech:still_steam");
        assert_eq!(STILL_SHEOL_FIRE, "oritech:still_sheol_fire");
    }

    #[test]
    fn the_refinery_declares_four_tanks_with_their_direction() {
        // Slice 13: tank 0 is filled from outside, tanks 1..3 are outputs the
        // refinery itself fills (`ModFluidTanks.inputs` / `.outputs`).
        let tanks = fluids(REFINERY).expect("the refinery declares tanks");
        assert_eq!(tanks.tanks, vec![8_000, 8_000, 4_000, 4_000]);
        assert_eq!(tanks.inputs, vec![0]);
        assert_eq!(tanks.outputs, vec![1, 2, 3]);
        assert_eq!(fluids(REFINERY_MODULE), None, "the module has no own tank");
        let container = container(REFINERY).expect("the refinery has slots");
        assert_eq!(container.slots, 2);
        assert_eq!(container.inputs, vec![0]);
        assert_eq!(container.outputs, vec![1]);
        let battery = battery(REFINERY).expect("the refinery has a buffer");
        assert_eq!(
            (battery.capacity, battery.max_insert, battery.max_extract),
            (50_000, 512, 0)
        );
    }

    #[test]
    fn the_refinery_tanks_round_trip_through_the_saved_fluids_list() {
        let mut nbt = Compound::new();
        let tanks: [Option<(String, i32)>; 4] = [
            None,
            Some(("oritech:still_steam".to_owned(), 4000)),
            Some(("oritech:still_sulfuric_acid".to_owned(), 100)),
            Some(("oritech:still_sheol_fire".to_owned(), 200)),
        ];
        store_tanks(&mut nbt, &tanks);
        assert_eq!(tanks_state(&nbt), tanks);
        assert_eq!(
            tanks_state(&Compound::new()),
            [None, None, None, None],
            "a fresh refinery's tanks are empty"
        );
    }

    #[test]
    fn the_carried_still_recipes_are_the_jars_snow_and_sheolfire() {
        // The jar's `cooler/snow.json` (1000 mB still_steam -> 3 snow_block,
        // 200 ticks) and `lavagen/sheolfire.json` (100 mB still_sheol_fire,
        // 800 ticks), carried bare so the engine loads them.
        let recipes = carried_recipes();
        let find = |name: &str| {
            recipes
                .iter()
                .find(|(path, _)| path == name)
                .unwrap_or_else(|| panic!("{name} is carried"))
                .1
                .clone()
        };
        let snow = find("cooler/snow.json");
        assert_eq!(snow["type"], "oritech:cooler");
        assert_eq!(snow["fluidInput"]["fluid"], STILL_STEAM);
        assert_eq!(
            snow["fluidInput"].get("amount").and_then(|a| a.as_i64()),
            None,
            "the jar's snow file names no amount: the 1000 mB bucket default"
        );
        assert_eq!(
            snow["results"][0],
            json(r#"{"count": 3, "id": "minecraft:snow_block"}"#)
        );
        assert_eq!(snow["time"], 200);
        let sheol = find("lavagen/sheolfire.json");
        assert_eq!(sheol["type"], "oritech:lava_generator");
        assert_eq!(
            sheol["fluidInput"],
            json(r#"{"amount": 100, "fluid": "oritech:still_sheol_fire"}"#)
        );
        assert_eq!(sheol["time"], 800);
        assert!(sheol["results"].as_array().is_some_and(|r| r.is_empty()));
    }

    #[test]
    fn the_carried_refinery_lava_recipe_is_the_jars_lava() {
        // The jar's `refinery/lava.json`: 1000 mB of lava (no amount named)
        // -> 4000 still_steam + 100 still_sulfuric_acid + 200
        // still_sheol_fire, no item in or out, 80 ticks.
        let recipes = carried_recipes();
        let lava = recipes
            .iter()
            .find(|(path, _)| path == "refinery/lava.json")
            .expect("the jar's lava file is carried")
            .1
            .clone();
        assert_eq!(lava["type"], REFINERY_RECIPE);
        assert_eq!(lava["fluidInput"], json(r#"{"fluid": "minecraft:lava"}"#));
        assert_eq!(
            lava["fluidOutputs"],
            json(
                r#"[{"amount": 4000, "fluid": "oritech:still_steam"},
                    {"amount": 100, "fluid": "oritech:still_sulfuric_acid"},
                    {"amount": 200, "fluid": "oritech:still_sheol_fire"}]"#
            )
        );
        assert_eq!(lava["time"], 80);
        assert!(lava["ingredients"].as_array().is_some_and(|r| r.is_empty()));
        assert!(lava["results"].as_array().is_some_and(|r| r.is_empty()));
    }

    #[test]
    fn the_refinery_line_prints_its_cores_modules_slots_and_tanks() {
        let saved = RefinerySaved {
            machine: Refinery {
                energy: 4_880,
                progress: 0,
                recipe: "oritech:refinery/lava".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: REFINERY_CORE_OFFSETS.to_vec(),
                quality: 2.0,
            },
            tanks: [
                None,
                Some(("oritech:still_steam".to_owned(), 4000)),
                Some(("oritech:still_sulfuric_acid".to_owned(), 100)),
                Some(("oritech:still_sheol_fire".to_owned(), 200)),
            ],
        };
        assert_eq!(
            refinery_line(
                [44, 100, 16],
                &RefineryView {
                    saved: &saved,
                    core: Some(("oritech:machine_core_2", 2)),
                    modules: 2,
                    input: None,
                    output: None,
                },
                REFINERY_CAPACITY,
                &AddonView::none(),
                42,
            ),
            "Refinery at [44, 100, 16]: 4880/50000 FE, assembled yes core \
             oritech:machine_core_2 quality 2, modules 2, progress 0 recipe \
             oritech:refinery/lava, in0 empty, out0 empty, \
             tank-in empty, tank-out oritech:still_steam 4000, \
             tank-a oritech:still_sulfuric_acid 100, \
             tank-b oritech:still_sheol_fire 200, addons none, t=42"
        );
    }

    #[test]
    fn the_refinery_s_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        assert_eq!(
            refinery_state(&nbt, REFINERY_CAPACITY),
            RefinerySaved::default(),
            "a fresh refinery is empty, unassembled and its tanks are empty"
        );
        let saved = RefinerySaved {
            machine: Refinery {
                energy: 5_120,
                progress: 7,
                recipe: "oritech:refinery/lava".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: REFINERY_CORE_OFFSETS.to_vec(),
                quality: 1.0,
            },
            tanks: [
                Some(("minecraft:lava".to_owned(), 1000)),
                None,
                Some(("oritech:still_sulfuric_acid".to_owned(), 100)),
                None,
            ],
        };
        store_refinery(&mut nbt, &saved);
        assert_eq!(refinery_state(&nbt, REFINERY_CAPACITY), saved);
    }

    #[test]
    fn the_fluid_addon_is_the_eighth_addon_and_gates_the_fluid_table() {
        assert_eq!(ADDON_BLOCKS.len(), 14);
        assert_eq!(ADDON_BLOCKS[7], FLUID_ADDON);
        let settings = addon_settings(FLUID_ADDON).expect("the Fluid Addon has neutral settings");
        assert_eq!((settings.speed, settings.efficiency), (1.0, 1.0));
        assert_eq!(settings.chambers, 0);
        assert_eq!(addon_names(&[FLUID_ADDON]), "fluid");
        assert_eq!(
            addon_names(&[FLUID_ADDON, SPEED_ADDON]),
            "speed+fluid",
            "the readout keeps ADDON_BLOCKS' order"
        );
        // The switch itself: no addon, no fluid recipe, whatever the tank holds.
        let recipe = CentrifugeRecipe::parse(
            "oritech:centrifuge_fluid/clay",
            r#"{"type":"oritech:centrifuge_fluid",
                "fluidInput":{"amount":250,"fluid":"minecraft:water"},
                "ingredients":[{"tag":"minecraft:dirt"}],
                "results":[{"count":1,"id":"minecraft:clay"}],"time":100}"#,
        )
        .expect("the clay file parses");
        assert!(crate::runtime::centrifuge_can_run(
            &recipe,
            Some(("minecraft:water", 250)),
            true
        ));
        assert!(!crate::runtime::centrifuge_can_run(
            &recipe,
            Some(("minecraft:water", 250)),
            false
        ));
    }

    // -----------------------------------------------------------------------
    // Slice 10: the Foundry (`oritech:foundry_block`)
    // -----------------------------------------------------------------------

    #[test]
    fn every_controller_the_click_path_claims_has_core_offsets_and_declarations() {
        // The click path claims a block when `core_offsets_for` answers its core
        // positions, so the two tables cannot drift: a multiblock added to one
        // and forgotten in the other would take no clicks at all (the foundry's
        // first cut was exactly that bug).
        for block in [
            FURNACE, COOLER, LAVA, ASSEMBLER, CENTRIFUGE, FOUNDRY, GRINDER,
        ] {
            assert!(
                core_offsets_for(block).is_some(),
                "{block} is a multiblock controller"
            );
            // The lava generator is a fluid generator with no item slots, so a
            // controller declares at least one capability, not both.
            assert!(
                container(block).is_some() || battery(block).is_some(),
                "{block} declares a container or a buffer"
            );
            assert!(battery(block).is_some(), "{block} declares its buffer");
            assert!(
                addon_slots(block).len() <= MAX_ADDON_SLOTS,
                "{block} has more addon slots than the scan reads"
            );
        }
        for block in [GENERATOR, PULVERIZER, "minecraft:stone"] {
            assert!(
                core_offsets_for(block).is_none(),
                "{block} is not a multiblock controller"
            );
        }
    }

    #[test]
    fn the_foundry_declares_two_inputs_one_output_and_its_own_buffer() {
        // `FoundryBlockEntity.getSlotAssignments` → `(0, 2, 2, 1)`, inventory 3.
        let container = container(FOUNDRY).expect("the foundry has a container");
        assert_eq!(container.slots, FOUNDRY_SLOTS, "three slots");
        assert_eq!(container.inputs, vec![0, 1], "two inputs");
        assert_eq!(container.outputs, vec![2], "one output");
        assert_eq!(
            container.faces,
            std::array::from_fn(|_| (0..FOUNDRY_SLOTS).collect::<Vec<usize>>()),
            "automation reaches every slot from every face"
        );
        let battery = battery(FOUNDRY).expect("the foundry has a buffer");
        assert_eq!(battery.capacity, FOUNDRY_CAPACITY);
        assert_eq!(battery.capacity, 50_000);
        assert_eq!(battery.max_insert, FOUNDRY_MAX_INSERT);
        assert_eq!(battery.max_insert, 1_024, "the jar's 128 * 8");
        assert_eq!(battery.max_extract, 0, "the machine gives no energy out");
        assert_eq!(battery.insert_faces, [true; 6]);
        assert_eq!(
            addon_slots(FOUNDRY),
            &[[0, 0, -1], [0, 0, 2]],
            "`FoundryBlockEntity.getAddonSlots`"
        );
        assert_eq!(
            core_offsets_for(FOUNDRY),
            Some(&FOUNDRY_CORE_OFFSETS[..]),
            "three cores assemble it"
        );
        assert!(
            fluids(FOUNDRY).is_none(),
            "the foundry has no tank: /oritech fluid must refuse it"
        );
    }

    #[test]
    fn the_foundry_s_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        let fresh = foundry_state(&nbt, FOUNDRY_CAPACITY);
        assert_eq!(fresh, FoundrySaved::default(), "a fresh foundry is empty");

        let saved = FoundrySaved {
            machine: Foundry {
                energy: 3_328,
                progress: 11,
                recipe: "oritech:foundry/alloy/steel".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: FOUNDRY_CORE_OFFSETS.to_vec(),
                quality: 2.0,
            },
        };
        store_foundry(&mut nbt, &saved);
        assert_eq!(foundry_state(&nbt, FOUNDRY_CAPACITY), saved);
        assert_eq!(
            read_int(&nbt, KEY_PROGRESS),
            11,
            "upstream's own progress key"
        );
        assert_eq!(
            read_string(&nbt, KEY_RECIPE),
            "oritech:foundry/alloy/steel",
            "the recipe the operation belongs to"
        );
        // The buffer clamps to the machine's own capacity, addons or not.
        let mut over = Compound::new();
        write_int(&mut over, KEY_ENERGY, 99_999);
        assert_eq!(
            foundry_state(&over, FOUNDRY_CAPACITY).machine.energy,
            50_000
        );
    }

    #[test]
    fn the_foundry_line_prints_its_three_cores_its_two_inputs_and_its_output() {
        let saved = FoundrySaved {
            machine: Foundry {
                energy: 3_328,
                progress: 0,
                recipe: "oritech:foundry/alloy/steel".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: FOUNDRY_CORE_OFFSETS.to_vec(),
                quality: 2.0,
            },
        };
        assert_eq!(
            foundry_line(
                [4, 100, 12],
                &FoundryView {
                    saved: &saved,
                    core: Some(("oritech:machine_core_2", 2)),
                    inputs: [None, None],
                    output: Some(("oritech:steel_ingot", 1)),
                },
                FOUNDRY_CAPACITY,
                &AddonView::none(),
                42,
            ),
            "Foundry at [4, 100, 12]: 3328/50000 FE, assembled yes core \
             oritech:machine_core_2 quality 2, progress 0 recipe oritech:foundry/alloy/steel, \
             in0 empty, in1 empty, out0 oritech:steel_ingot x1, addons none, t=42"
        );
        let idle = FoundrySaved::default();
        let line = foundry_line(
            [4, 100, 12],
            &FoundryView {
                saved: &idle,
                core: None,
                inputs: [
                    Some(("minecraft:iron_ingot", 1)),
                    Some(("oritech:coal_dust", 1)),
                ],
                output: None,
            },
            FOUNDRY_CAPACITY,
            &AddonView::none(),
            43,
        );
        assert!(
            line.contains(
                "assembled no core empty quality 0, progress 0 recipe none, \
                 in0 minecraft:iron_ingot x1, in1 oritech:coal_dust x1, out0 empty, addons none"
            ),
            "{line}"
        );
    }

    #[test]
    fn every_carried_foundry_recipe_has_two_bare_ingredients_and_resolves() {
        let recipes: Vec<(String, Value)> = carried_recipes()
            .into_iter()
            .filter(|(_, recipe)| recipe["type"] == "oritech:foundry")
            .collect();
        assert_eq!(
            recipes.len(),
            4,
            "the slice carries four foundry alloys whose result and every ingredient \
             resolve: {} found ({:?})",
            recipes.len(),
            recipes.iter().map(|(path, _)| path).collect::<Vec<_>>()
        );
        for (path, recipe) in &recipes {
            let ingredients = recipe["ingredients"]
                .as_array()
                .unwrap_or_else(|| panic!("{path}: no ingredients"));
            assert_eq!(ingredients.len(), FOUNDRY_INPUTS, "{path}: two inputs");
            for ingredient in ingredients {
                let id = ingredient.as_str().unwrap_or_else(|| {
                    panic!(
                        "{path}: the ingredient {ingredient} is not the bare form — a 1.21.1 \
                         object is what 26.3's loader refuses"
                    )
                });
                ingredient_resolves(path, id);
            }
            let results = recipe["results"]
                .as_array()
                .unwrap_or_else(|| panic!("{path}: no results"));
            assert_eq!(
                results.len(),
                crate::runtime::FOUNDRY_OUTPUTS,
                "{path}: one output slot"
            );
            let result = results[0]["id"].as_str().unwrap_or_default();
            assert!(
                result.starts_with("minecraft:") || declared(result),
                "{path}: the result {result} is not declared by this package"
            );
            assert!(
                results[0]["count"].as_u64().is_some_and(|count| count >= 1),
                "{path}: the result has no positive count"
            );
            assert!(
                recipe["time"].as_u64().is_some_and(|time| time > 0),
                "{path}: no positive time"
            );
            assert!(
                recipe.get("fluidInput").is_none() && recipe.get("fluidOutputs").is_none(),
                "{path}: a foundry recipe with a fluid cannot run here"
            );
        }
        // The steel alloy the in-game leg primes: 26 ticks, one steel ingot.
        let (path, steel) = recipes
            .iter()
            .find(|(path, _)| path == "foundry/alloy/steel.json")
            .expect("the steel alloy is carried");
        assert_eq!(steel["time"], 26, "{path}: the jar's time");
        assert_eq!(
            steel["results"][0],
            json(r#"{"count": 1, "id": "oritech:steel_ingot"}"#),
            "{path}: one steel ingot"
        );
        assert_eq!(
            steel["ingredients"],
            json(r##"["#c:ingots/iron", "#c:dusts/coal"]"##),
            "{path}: the pair the tag files name"
        );
    }

    #[test]
    fn every_carried_recipe_type_is_registered_by_the_mod() {
        // A carried file whose `type` the mod does not register stops the game at
        // load ("unregistered recipe serializer") and the world never opens — a
        // hard startup error invisible to `check`, `fits` and every other unit
        // test. The foundry shipped exactly that way once (found in game on the
        // first e2e run of slice 10); this test is the pin, both on the content
        // side and on the registration side.
        let handled = [
            PULVERIZER_RECIPE,
            COOLER_RECIPE,
            LAVA_RECIPE,
            ASSEMBLER_RECIPE,
            CENTRIFUGE_RECIPE,
            CENTRIFUGE_FLUID_RECIPE,
            FOUNDRY_RECIPE,
            GRINDER_RECIPE,
            ATOMIC_RECIPE,
            REFINERY_RECIPE,
            DEEP_DRILL_RECIPE,
        ];
        for (path, recipe) in carried_recipes() {
            let kind = recipe["type"].as_str().unwrap_or_default();
            if kind.starts_with("oritech:") {
                assert!(
                    handled.contains(&kind),
                    "{path}: the type {kind} is carried but this port neither parses nor \
                     registers it"
                );
            }
        }
        let lib = std::fs::read_to_string(
            std::path::Path::new(env!("CARGO_MANIFEST_DIR")).join("src/lib.rs"),
        )
        .expect("the crate root is readable");
        // Rustfmt wraps a long call onto several lines, so the search runs on the
        // source with its whitespace collapsed.
        let lib: String = lib.chars().filter(|c| !c.is_whitespace()).collect();
        let constants = [
            "PULVERIZER_RECIPE",
            "COOLER_RECIPE",
            "LAVA_RECIPE",
            "ASSEMBLER_RECIPE",
            "CENTRIFUGE_RECIPE",
            "CENTRIFUGE_FLUID_RECIPE",
            "FOUNDRY_RECIPE",
            "GRINDER_RECIPE",
            "ATOMIC_RECIPE",
            "REFINERY_RECIPE",
            "DEEP_DRILL_RECIPE",
        ];
        for constant in constants {
            let call = format!("register_recipe_type(support::{constant})");
            assert!(
                lib.contains(&call),
                "src/lib.rs does not run {call}: its carried files stop the game at load"
            );
            // No closing paren: rustfmt leaves a trailing comma inside a wrapped call.
            let serializer =
                format!("register_raw_recipe_serializer(support::{constant},support::{constant}");
            assert!(
                lib.contains(&serializer),
                "src/lib.rs does not run {serializer} …: its carried files stop the game at load"
            );
        }
    }

    #[test]
    fn the_foundry_s_own_crafting_recipe_is_carried_and_resolves() {
        // `crafting/foundry.json`: cauldron + motor + three copper + two electrum.
        let (_, recipe) = carried_recipes()
            .into_iter()
            .find(|(path, _)| path == "crafting/foundry.json")
            .expect("the foundry block's own recipe is carried");
        assert_eq!(
            recipe["result"],
            json(r#"{"count": 1, "id": "oritech:foundry_block"}"#)
        );
        for (symbol, count) in [("f", 5), ("c", 1), ("s", 2), ("b", 1)] {
            let ingredient = recipe["key"][symbol]
                .as_str()
                .unwrap_or_else(|| panic!("{symbol} is not the bare form"));
            ingredient_resolves("crafting/foundry.json", ingredient);
            assert_eq!(
                recipe["pattern"]
                    .as_array()
                    .expect("a pattern")
                    .iter()
                    .filter_map(Value::as_str)
                    .flat_map(str::chars)
                    .filter(|cell| *cell == symbol.chars().next().expect("one char"))
                    .count(),
                count,
                "{symbol} appears {count} times in the pattern"
            );
        }
    }

    // -----------------------------------------------------------------------
    // Slice 11: the Fragment Forge (`oritech:fragment_forge_block`)
    // -----------------------------------------------------------------------

    #[test]
    fn the_grinder_declares_one_input_three_outputs_and_its_own_buffer() {
        // `FragmentForgeBlockEntity.getSlotAssignments` → `(0, 1, 1, 3)`, inventory 4.
        let holder = container(GRINDER).expect("the grinder has a container");
        assert_eq!(holder.slots, GRINDER_SLOTS, "four slots");
        assert_eq!(holder.inputs, vec![0], "one input");
        assert_eq!(holder.outputs, vec![1, 2, 3], "three outputs");
        assert_eq!(
            holder.faces,
            std::array::from_fn(|_| (0..GRINDER_SLOTS).collect::<Vec<usize>>()),
            "automation reaches every slot from every face"
        );
        let battery = battery(GRINDER).expect("the grinder has a buffer");
        assert_eq!(battery.capacity, GRINDER_CAPACITY);
        assert_eq!(battery.capacity, 50_000);
        assert_eq!(battery.max_insert, GRINDER_MAX_INSERT);
        assert_eq!(battery.max_insert, 2_048, "the jar's 256 * 8");
        assert_eq!(battery.max_extract, 0, "the machine gives no energy out");
        assert_eq!(battery.insert_faces, [true; 6]);
        assert_eq!(
            core_offsets_for(GRINDER),
            Some(&GRINDER_CORE_OFFSETS[..]),
            "seven cores assemble it"
        );
        assert_eq!(GRINDER_CORE_OFFSETS.len(), 7);
        assert!(fluids(GRINDER).is_none(), "the grinder has no tank");
    }

    #[test]
    fn the_grinders_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        let fresh = grinder_state(&nbt, GRINDER_CAPACITY);
        assert_eq!(fresh, GrinderSaved::default(), "a fresh grinder is empty");
        let saved = GrinderSaved {
            machine: Grinder {
                energy: 10_240,
                progress: 23,
                recipe: "oritech:grinder/ore/iron".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: GRINDER_CORE_OFFSETS.to_vec(),
                quality: 4.0,
            },
        };
        store_grinder(&mut nbt, &saved);
        assert_eq!(grinder_state(&nbt, GRINDER_CAPACITY), saved);
        assert_eq!(read_int(&nbt, KEY_PROGRESS), 23);
        assert_eq!(read_string(&nbt, KEY_RECIPE), "oritech:grinder/ore/iron");
        let mut over = Compound::new();
        write_int(&mut over, KEY_ENERGY, 99_999);
        assert_eq!(
            grinder_state(&over, GRINDER_CAPACITY).machine.energy,
            50_000
        );
    }

    #[test]
    fn the_grinder_line_prints_seven_cores_and_three_outputs() {
        let saved = GrinderSaved {
            machine: Grinder {
                energy: 0,
                progress: 0,
                recipe: String::new(),
            },
            assembly: Assembly {
                assembled: true,
                cores: GRINDER_CORE_OFFSETS.to_vec(),
                quality: 4.0,
            },
        };
        let line = grinder_line(
            [20, 100, 18],
            &GrinderView {
                saved: &saved,
                core: Some(("oritech:machine_core_1+oritech:machine_core_2", 4)),
                input: Some(("minecraft:iron_ore", 1)),
                outputs: [
                    Some(("minecraft:raw_iron", 2)),
                    Some(("oritech:raw_nickel", 1)),
                    None,
                ],
            },
            GRINDER_CAPACITY,
            &AddonView::none(),
            4242,
        );
        assert_eq!(
            line,
            "Fragment Forge at [20, 100, 18]: 0/50000 FE, assembled yes core \
             oritech:machine_core_1+oritech:machine_core_2 quality 4, progress 0 recipe none, \
             input minecraft:iron_ore x1, out0 minecraft:raw_iron x2, out1 oritech:raw_nickel x1, \
             out2 empty, addons none, t=4242"
        );
    }

    #[test]
    fn every_carried_grinder_recipe_is_bare_and_resolves_in_this_package() {
        let recipes: Vec<(String, Value)> = carried_recipes()
            .into_iter()
            .filter(|(_, recipe)| recipe["type"] == "oritech:grinder")
            .collect();
        assert_eq!(
            recipes.len(),
            17,
            "seventeen grinder files resolve here: {:?}",
            recipes.iter().map(|(path, _)| path).collect::<Vec<_>>()
        );
        for (path, recipe) in &recipes {
            let ingredients = recipe["ingredients"]
                .as_array()
                .unwrap_or_else(|| panic!("{path}: no ingredients"));
            assert_eq!(ingredients.len(), 1, "{path}: one input slot");
            for ingredient in ingredients {
                let id = ingredient.as_str().unwrap_or_else(|| {
                    panic!("{path}: {ingredient} is not 26.3's bare ingredient form")
                });
                ingredient_resolves(path, id);
            }
            let results = recipe["results"]
                .as_array()
                .unwrap_or_else(|| panic!("{path}: no results"));
            assert!(
                !results.is_empty() && results.len() <= GRINDER_OUTPUTS,
                "{path}: 1..=3 results"
            );
            for result in results {
                let id = result["id"].as_str().unwrap_or_default();
                ingredient_resolves(path, id);
            }
        }
        // The chain's own file: the artefact's exact numbers, no guessing.
        let (_, iron) = recipes
            .iter()
            .find(|(path, _)| path == "grinder/ore/iron.json")
            .expect("ore/iron.json is carried");
        assert_eq!(iron["time"], json("40"));
        assert_eq!(iron["ingredients"], json(r##"["#minecraft:iron_ores"]"##));
        assert_eq!(
            iron["results"],
            json(
                r#"[{"count":2,"id":"minecraft:raw_iron"},{"count":1,"id":"oritech:raw_nickel"}]"#
            )
        );
    }

    #[test]
    fn the_nickel_smelting_recipe_closes_the_grinder_chain() {
        let (path, recipe) = carried_recipes()
            .into_iter()
            .find(|(path, _)| path == "nickel_ingot_from_smelting_raw_nickel.json")
            .expect("the raw nickel smelting recipe is carried");
        assert_eq!(recipe["type"], json(r#""minecraft:smelting""#));
        assert_eq!(recipe["cookingtime"], json("200"));
        assert_eq!(recipe["ingredient"], json(r#""oritech:raw_nickel""#));
        assert_eq!(
            recipe["result"],
            json(r#"{"count": 1, "id": "oritech:nickel_ingot"}"#)
        );
        assert_eq!(path, "nickel_ingot_from_smelting_raw_nickel.json");
    }

    #[test]
    fn the_atomic_forge_declares_three_inputs_one_output_and_the_charged_buffer() {
        let holder = container(ATOMIC).expect("the Atomic Forge has a container");
        assert_eq!(holder.slots, ATOMIC_SLOTS, "four slots");
        assert_eq!(holder.inputs, vec![0, 1, 2]);
        assert_eq!(holder.outputs, vec![3]);
        let battery = battery(ATOMIC).expect("the Atomic Forge has a buffer");
        assert_eq!(battery.capacity, ATOMIC_ACTIVE_CHARGE);
        assert_eq!(battery.capacity, 5_120, "energyPerTick x the wafer's time");
        assert_eq!(
            battery.max_insert, ATOMIC_MAX_INSERT,
            "upstream takes no cable insert"
        );
        assert_eq!(core_offsets_for(ATOMIC), Some(&ATOMIC_CORE_OFFSETS[..]));
        assert_eq!(ATOMIC_CORE_OFFSETS.len(), 8, "getCorePositions, not seven");
        assert_eq!(crate::runtime::ATOMIC_DEFAULT_CAPACITY, 1_024);
        assert!(fluids(ATOMIC).is_none(), "the Atomic Forge has no tank");
    }

    #[test]
    fn the_atomic_forges_state_reads_back_the_one_fee_short_prime() {
        let mut nbt = Compound::new();
        assert_eq!(
            atomic_state(&nbt, ATOMIC_ACTIVE_CHARGE),
            AtomicSaved::default(),
            "a fresh Atomic Forge is unassembled and empty"
        );
        let saved = AtomicSaved {
            machine: AtomicForge {
                energy: 5_119,
                progress: 0,
                recipe: "oritech:atomicforge/wafer".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: ATOMIC_CORE_OFFSETS.to_vec(),
                quality: 4.0,
            },
        };
        store_atomic(&mut nbt, &saved);
        assert_eq!(atomic_state(&nbt, ATOMIC_ACTIVE_CHARGE), saved);
        assert_eq!(
            atomic_state(&nbt, ATOMIC_ACTIVE_CHARGE).machine.energy,
            5_119,
            "the one-FE-short prime survives a reload verbatim"
        );
    }

    #[test]
    fn the_atomic_forge_line_prints_eight_cores_three_inputs_and_the_charge() {
        let saved = AtomicSaved {
            machine: AtomicForge {
                energy: 5_119,
                progress: 0,
                recipe: "oritech:atomicforge/wafer".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: ATOMIC_CORE_OFFSETS.to_vec(),
                quality: 4.0,
            },
        };
        let line = atomic_line(
            [32, 100, 20],
            &AtomicView {
                saved: &saved,
                core: Some(("oritech:machine_core_1", 1)),
                inputs: [
                    Some(("oritech:carbon_fibre_strands", 1)),
                    Some(("oritech:silicon", 2)),
                    None,
                ],
                output: None,
            },
            ATOMIC_ACTIVE_CHARGE,
            &AddonView::none(),
            424,
        );
        assert_eq!(
            line,
            "Atomic Forge at [32, 100, 20]: 5119/5120 FE, assembled yes core \
             oritech:machine_core_1 quality 1, progress 0 recipe oritech:atomicforge/wafer, \
             in0 oritech:carbon_fibre_strands x1, in1 oritech:silicon x2, in2 empty, out empty, \
             addons none, t=424"
        );
    }

    // -----------------------------------------------------------------------
    // Slice 15: the Deep Drill (`oritech:deep_drill_block`)
    // -----------------------------------------------------------------------

    #[test]
    fn the_deep_drill_declares_one_output_its_jar_buffer_and_twenty_six_cores() {
        // `DeepDrillEntity`: one slot (the output), `DeepDrillConfig` 20,000 FE
        // with `getMaxRfInput() = 0`, and 26 core positions.
        let holder = container(DEEP_DRILL).expect("the deep drill has a container");
        assert_eq!(holder.slots, DEEP_DRILL_SLOTS, "one slot");
        assert_eq!(holder.inputs, Vec::<usize>::new(), "no input slot");
        assert_eq!(holder.outputs, vec![0], "the one output");
        let battery = battery(DEEP_DRILL).expect("the deep drill has a buffer");
        assert_eq!(battery.capacity, DEEP_DRILL_CAPACITY);
        assert_eq!(battery.capacity, 20_000, "the jar's energyCapacity");
        assert_eq!(battery.max_insert, DEEP_DRILL_MAX_INSERT);
        assert_eq!(battery.max_insert, 0, "getMaxRfInput(): fed by laser arms");
        assert_eq!(battery.max_extract, 0, "the machine gives no energy out");
        assert_eq!(battery.insert_faces, [false; 6]);
        assert_eq!(
            core_offsets_for(DEEP_DRILL),
            Some(&DEEP_DRILL_CORE_OFFSETS[..]),
            "26 cores assemble it"
        );
        assert_eq!(DEEP_DRILL_CORE_OFFSETS.len(), 26);
        assert!(fluids(DEEP_DRILL).is_none(), "the deep drill has no tank");
    }

    #[test]
    fn the_deep_drills_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        let fresh = deep_drill_state(&nbt, DEEP_DRILL_CAPACITY);
        assert_eq!(fresh, DeepDrillSaved::default(), "a fresh drill is empty");
        let saved = DeepDrillSaved {
            machine: DeepDrill {
                energy: 19_456,
                progress: 19,
                recipe: "oritech:deepdrill/nickel".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: DEEP_DRILL_CORE_OFFSETS.to_vec(),
                quality: 2.0,
            },
        };
        store_deep_drill(&mut nbt, &saved);
        assert_eq!(deep_drill_state(&nbt, DEEP_DRILL_CAPACITY), saved);
        assert_eq!(read_int(&nbt, KEY_PROGRESS), 19);
        assert_eq!(read_string(&nbt, KEY_RECIPE), "oritech:deepdrill/nickel");
        // One ore costs 20,480 FE against a 20,000 FE buffer: a compound
        // holding more than the capacity clamps on read-back.
        let mut over = Compound::new();
        write_int(&mut over, KEY_ENERGY, 20_480);
        assert_eq!(
            deep_drill_state(&over, DEEP_DRILL_CAPACITY).machine.energy,
            20_000
        );
    }

    #[test]
    fn the_deep_drill_line_prints_the_targeted_node_and_the_output() {
        let saved = DeepDrillSaved {
            machine: DeepDrill {
                energy: 544,
                progress: 19,
                recipe: "oritech:deepdrill/nickel".to_owned(),
            },
            assembly: Assembly {
                assembled: true,
                cores: DEEP_DRILL_CORE_OFFSETS.to_vec(),
                quality: 2.0,
            },
        };
        let line = deep_drill_line(
            [36, 100, 18],
            &DeepDrillView {
                saved: &saved,
                core: Some(("oritech:machine_core_2", 2)),
                node: Some("oritech:resource_node_nickel"),
                output: None,
            },
            DEEP_DRILL_CAPACITY,
            &AddonView::none(),
            424,
        );
        assert_eq!(
            line,
            "Deep Drill at [36, 100, 18]: 544/20000 FE, assembled yes core \
             oritech:machine_core_2 quality 2, progress 19 recipe oritech:deepdrill/nickel, \
             node oritech:resource_node_nickel, out empty, addons none, t=424"
        );
        // No node below: the readout prints `none`, like an empty slot.
        let bare = DeepDrillSaved::default();
        let line = deep_drill_line(
            [36, 100, 18],
            &DeepDrillView {
                saved: &bare,
                core: None,
                node: None,
                output: Some(("oritech:raw_nickel", 1)),
            },
            DEEP_DRILL_CAPACITY,
            &AddonView::none(),
            7,
        );
        assert_eq!(
            line,
            "Deep Drill at [36, 100, 18]: 0/20000 FE, assembled no core empty quality 0, \
             progress 0 recipe none, node none, out oritech:raw_nickel x1, addons none, t=7"
        );
    }

    // Slice 16: the Enderic Laser arm (`oritech:laser_arm_block`)
    // -----------------------------------------------------------------------

    #[test]
    fn the_laser_arm_declares_three_slots_its_jar_buffer_and_one_core() {
        // `LaserArmBlockEntity`: `SimpleInventoryStorage(3)`, the
        // `LaserArmConfig` buffer (20,000 / 1,024 / 0), one core at (1, 0, 0).
        let holder = container(LASER_ARM).expect("the laser arm has a container");
        assert_eq!(holder.slots, LASER_ARM_SLOTS, "three slots");
        assert_eq!(holder.inputs, Vec::<usize>::new(), "no input slot");
        assert_eq!(holder.outputs, vec![0, 1, 2]);
        let energy = battery(LASER_ARM).expect("the laser arm has a buffer");
        assert_eq!(energy.capacity, LASER_ARM_CAPACITY);
        assert_eq!(energy.capacity, 20_000, "the jar's energyCapacity");
        assert_eq!(energy.max_insert, LASER_ARM_MAX_INSERT);
        assert_eq!(energy.max_insert, 1024, "the jar's maxEnergyInsertion");
        assert_eq!(energy.max_extract, 0, "the arm gives no energy out");
        assert_eq!(energy.insert_faces, [true; 6], "a generator may fill it");
        assert_eq!(
            core_offsets_for(LASER_ARM),
            Some(&[LASER_ARM_CORE_OFFSET][..]),
            "one core assembles it"
        );
        assert_eq!(LASER_ARM_CORE_OFFSET, [1, 0, 0]);
        assert!(fluids(LASER_ARM).is_none(), "the laser arm has no tank");
    }

    #[test]
    fn the_laser_arms_state_reads_back_from_the_compound_it_wrote() {
        let mut nbt = Compound::new();
        let fresh = laser_arm_state(&nbt, LASER_ARM_CAPACITY);
        assert_eq!(fresh, LaserArmSaved::default(), "a fresh arm aims nowhere");
        let saved = LaserArmSaved {
            energy: 1280,
            target: Some([36, 100, 18]),
            mining_progress: 26,
            redstone_disabled: false,
            pending_area: Vec::new(),
            area_built: false,
            assembly: Assembly {
                assembled: true,
                cores: vec![LASER_ARM_CORE_OFFSET],
                quality: 2.0,
            },
        };
        store_laser_arm(&mut nbt, &saved);
        assert_eq!(laser_arm_state(&nbt, LASER_ARM_CAPACITY), saved);
        // A target that is not three ints reads as no aim, never a panic.
        let mut bad = Compound::new();
        bad.insert(
            KEY_TARGET.into(),
            Tag::List(vec![Tag::Int(36), Tag::Int(100)]),
        );
        assert_eq!(laser_arm_state(&bad, LASER_ARM_CAPACITY).target, None);
    }

    #[test]
    fn the_laser_arm_line_prints_its_buffer_core_aim_progress_and_slots() {
        let saved = LaserArmSaved {
            energy: 1280,
            target: Some([36, 100, 18]),
            mining_progress: 26,
            redstone_disabled: false,
            pending_area: Vec::new(),
            area_built: false,
            assembly: Assembly {
                assembled: true,
                cores: vec![LASER_ARM_CORE_OFFSET],
                quality: 2.0,
            },
        };
        let line = laser_line(
            [30, 100, 18],
            &LaserArmView {
                saved: &saved,
                core: Some(("oritech:machine_core_2", 2)),
                slots: [Some(("minecraft:cobblestone", 1)), None, None],
            },
            LASER_ARM_CAPACITY,
            &AddonView::none(),
            424,
        );
        assert_eq!(
            line,
            "Enderic Laser at [30, 100, 18]: 1280/20000 FE, assembled yes core \
             oritech:machine_core_2 quality 2, target [36, 100, 18], progress 26, \
             slot0 minecraft:cobblestone x1, slot1 empty, slot2 empty, addons none, t=424"
        );
        let line = laser_line(
            [30, 100, 18],
            &LaserArmView {
                saved: &LaserArmSaved::default(),
                core: None,
                slots: [None, None, None],
            },
            LASER_ARM_CAPACITY,
            &AddonView::none(),
            7,
        );
        assert_eq!(
            line,
            "Enderic Laser at [30, 100, 18]: 0/20000 FE, assembled no core empty quality 0, \
             target none, progress 0, slot0 empty, slot1 empty, slot2 empty, addons none, t=7"
        );
    }

    #[test]
    fn the_laser_arms_redstone_flag_round_trips_through_its_compound() {
        // `redstonePowered` (`LaserArmBlockEntity.java:141`, saved `:566`):
        // saved here under the shared `oritech.redstone` byte, as slice 6.
        let mut nbt = Compound::new();
        let mut saved = LaserArmSaved::default();
        assert!(!saved.redstone_disabled, "a fresh arm is enabled");
        saved.redstone_disabled = true;
        store_laser_arm(&mut nbt, &saved);
        assert!(
            laser_arm_state(&nbt, LASER_ARM_CAPACITY).redstone_disabled,
            "the flag reads back"
        );
        assert_eq!(nbt.get(&KEY_REDSTONE.into()), Some(&Tag::Byte(1)));
    }

    #[test]
    fn the_laser_view_prints_its_gate_when_disabled_or_a_control_unit_is_connected() {
        let speed = AddonView::of_laser(&[Some(SPEED_ADDON)], true);
        assert_eq!(speed.text(), "addons speed redstone disabled");
        let direct = AddonView::of_laser(&[None], true);
        assert_eq!(
            direct.text(),
            "addons none redstone disabled",
            "a direct signal disables with no addon connected"
        );
        let calm = AddonView::of_laser(&[Some(REDSTONE_ADDON)], false);
        assert_eq!(calm.text(), "addons redstone redstone enabled");
        let plain = AddonView::of_laser(&[None], false);
        assert_eq!(plain.text(), "addons none");
    }

    #[test]
    fn the_hunter_count_reads_the_connected_hunter_addons() {
        // `getAdditionalStatFromAddon` (`LaserArmBlockEntity.java:488-489`):
        // one count per connected Hunter Addon block.
        assert_eq!(hunter_addons(&[None]), 0);
        assert_eq!(hunter_addons(&[Some(HUNTER_ADDON)]), 1);
        assert_eq!(
            hunter_addons(&[Some(HUNTER_ADDON), Some(SPEED_ADDON), Some(HUNTER_ADDON)]),
            2
        );
        assert_eq!(
            AddonView::of_laser(&[Some(HUNTER_ADDON)], false).text(),
            "addons hunter"
        );
    }

    #[test]
    fn the_special_addon_counts_read_the_connected_blocks() {
        // `getAdditionalStatFromAddon` (`LaserArmBlockEntity.java:486-495`):
        // one count per connected block of each special kind.
        assert_eq!(addon_count(&[None], QUARRY_ADDON), 0);
        assert_eq!(addon_count(&[Some(QUARRY_ADDON)], QUARRY_ADDON), 1);
        assert_eq!(
            addon_count(
                &[Some(YIELD_ADDON), Some(SPEED_ADDON), Some(YIELD_ADDON)],
                YIELD_ADDON
            ),
            2
        );
        assert_eq!(addon_count(&[Some(SILK_ADDON)], SILK_ADDON), 1);
        assert_eq!(
            addon_count(&[Some(CROP_FILTER_ADDON)], CROP_FILTER_ADDON),
            1
        );
        assert_eq!(
            AddonView::of_laser(&[Some(QUARRY_ADDON)], false).text(),
            "addons quarry"
        );
        assert_eq!(
            AddonView::of_laser(&[Some(SILK_ADDON)], false).text(),
            "addons silk"
        );
        assert_eq!(
            AddonView::of_laser(&[Some(COMBI_ADDON)], false).text(),
            "addons combi"
        );
    }

    #[test]
    fn the_combi_component_round_trips_and_refuses_the_rest() {
        // `ComponentContent.ADDON_DATA` (`ComponentContent.java:29-33`): the
        // spliced tally rides the combi stack as one compound in the codec's
        // field names. A malformed value reads as no component, never a panic
        // (the `TargetPosition` contract).
        let stored = ShrunkAddonData {
            base: CombiBase {
                speed: 0.5,
                efficiency: 1.2,
                capacity_bonus: 2_000,
                insert_bonus: 256,
                chambers: 1,
                burst_ticks: 240,
            },
            fluid: true,
            quarry_count: 1,
            yield_count: 2,
            crop_filter: true,
            silk: true,
        };
        let tag = AddonData.encode(stored);
        assert_eq!(AddonData.decode(&tag), Some(stored));
        assert_eq!(AddonData.decode(&Tag::Int(1)), None);
        let mut partial = Compound::new();
        partial.insert("silk".into(), Tag::Byte(1));
        assert_eq!(AddonData.decode(&Tag::Compound(partial)), None);
    }

    #[test]
    fn the_combi_saved_data_round_trips_through_its_compound() {
        // `CombiAddonEntity` saves the codec under "data"
        // (`CombiAddonEntity.java:24-32`); an absent or malformed entry is
        // the null storedData upstream reads as the zero tally.
        let stored = ShrunkAddonData {
            quarry_count: 3,
            silk: true,
            ..ShrunkAddonData::default()
        };
        let patch = combi_patch(&stored);
        assert_eq!(shrunk_from_saved(&patch), stored);
        assert_eq!(
            shrunk_from_saved(&Compound::new()),
            ShrunkAddonData::default()
        );
    }

    #[test]
    fn the_laser_area_queue_round_trips_through_its_compound() {
        // `pendingArea`, saved upstream as the `pendingPositions` long array
        // (`LaserArmBlockEntity.java:579-610`): the queue and its built
        // marker come back exactly as written.
        let mut nbt = Compound::new();
        let saved = LaserArmSaved {
            pending_area: vec![[46, 102, 15], [47, 102, 15]],
            area_built: true,
            ..LaserArmSaved::default()
        };
        store_laser_arm(&mut nbt, &saved);
        let back = laser_arm_state(&nbt, LASER_ARM_CAPACITY);
        assert_eq!(back.pending_area, saved.pending_area);
        assert!(back.area_built);
    }

    // Slice 17: the target designator (`oritech:target_designator`)
    // -----------------------------------------------------------------------

    #[test]
    fn the_designator_and_its_component_are_the_jars_ids() {
        // `ItemContent.TARGET_DESIGNATOR` is `oritech:target_designator`
        // (jar lang `item.oritech.target_designator`), and
        // `ComponentContent.TARGET_POSITION` is `oritech:target_position`.
        assert_eq!(TARGET_DESIGNATOR, "oritech:target_designator");
        assert_eq!(TARGET_POSITION, "oritech:target_position");
        assert_eq!(TargetPosition.id(), TARGET_POSITION);
    }

    #[test]
    fn the_stored_position_round_trips_as_three_ints_and_refuses_the_rest() {
        let pos = [36, 100, 18];
        let encoded = TargetPosition.encode(pos);
        assert_eq!(
            encoded,
            Tag::List(vec![Tag::Int(36), Tag::Int(100), Tag::Int(18)]),
            "the drill's position is the three-int list"
        );
        assert_eq!(TargetPosition.decode(&encoded), Some(pos));
        // A fresh designator carries no component, and a malformed one
        // (wrong width, wrong entries, a bare int) reads as no position.
        assert_eq!(TargetPosition.decode(&Tag::Int(36)), None);
        assert_eq!(
            TargetPosition.decode(&Tag::List(vec![Tag::Int(36), Tag::Int(100)])),
            None
        );
        assert_eq!(
            TargetPosition.decode(&Tag::List(vec![
                Tag::String("36".into()),
                Tag::Int(100),
                Tag::Int(18)
            ])),
            None
        );
    }
}
/// `FluidState.is(TagKey)`: whether `fluid` is a member of the fluid tag `tag`.
///
/// Sunshine has no `Host::fluid_in_tag`: the membership read lives on [`Tags`],
/// and the tag name resolves once through `Tags::key` and binds with
/// `TagKey::typed`.
fn fluid_in_tag(host: &dyn Host, fluid: &str, tag: &str) -> bool {
    let Some(fluid) = host.fluid_key(fluid) else {
        return false;
    };
    let Some(name) = Identifier::parse(tag).ok() else {
        return false;
    };
    let Some(key) = host.tags().key(&name) else {
        return false;
    };
    host.tags().fluid_in_tag(fluid, key.typed()).unwrap_or(false)
}
