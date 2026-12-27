//! Oritech for Horizon — slices 1 to 10: the Basic Generator, the Pulverizer, the
//! Powered Furnace, the Industrial Chiller, the Lava Generator, the machine addon
//! system, the Control Unit Addon's redstone gate, the material and component
//! chain, the Assembler, the Centrifuge and the Foundry.
//!
//! One flat SDK package (mod API 0.2): the carried machines, their models,
//! textures, lang, loot tables, recipes, tags and creative tab are this
//! package's `assets/` and `data/`, and the behaviour is the one
//! `impl mod_api::Hooks` plus its block-entity Parts. The rules themselves
//! live in [`runtime`], byte-identical to the retired `.hnmod` bundle's
//! `runtime.rs` up to slice 1; [`support`] is the glue that reads the game,
//! calls them and writes the result back.
//!
//! What the retired bundle expressed as eleven injected helpers and two support
//! modules is here three shapes: each machine's block entity is a **Part**
//! attached to the type declared for its block, its container and its energy
//! buffer are **declarations** on the block key, and the rest are typed `Hooks`
//! methods. Its `embedded-content` helper has no successor: one `.hmod` carries
//! the content and the code, which is what that helper existed to work around.
pub mod runtime;

/// The dependency-free JSON reader the recipe parsers use (the registry refuses a registry crate).
mod json;
mod support;

use mod_api::{
    self, BlockEntityEvent, BlockEntityPart, BlockEntityScope, BlockEntityTickEvent, BlockPart,
    Command, CommandArgumentValue, CommandInvocation, ComponentTypesEvent, Compound, ItemStack,
    Flow, Hooks, HostSide, InteractionResult, ItemPart, LevelSide, LevelTickPostEvent,
    RegisterCommandsEvent, Registrar, RegistrationContext, RightClickBlockEvent,
    ServerHost, ServerStoppedEvent, Text, UseOnEvent,
};

#[derive(Default)]
struct Mod;

#[mod_api::sunrise_mod]
impl Hooks for Mod {
    /// Declare the two machines: one block entity each, the generator's fuel
    /// slot and output-only buffer, the pulverizer's input, two outputs and
    /// input-only buffer.
    ///
    /// A declaration is keyed by the block, so a foreign block's container or
    /// buffer cannot be touched: the retired `block_entity_container` /
    /// `block_entity_energy` hooks wrote into one shared output and had to leave
    /// another mod's entry alone.
    fn register(&self, registrar: &mut dyn Registrar, context: &RegistrationContext) {
        // The carried `data/oritech/recipe/pulverizer/*.json` declare this type; without a
        // serializer the game refuses every one of them at load ("unregistered recipe
        // serializer"), which is a hard startup error. The port reads the JSON itself (the
        // pulverizer's own matcher), so the serializer only has to accept and keep the object.
        registrar.register_recipe_type(support::PULVERIZER_RECIPE);
        registrar
            .register_raw_recipe_serializer(support::PULVERIZER_RECIPE, support::PULVERIZER_RECIPE);
        // The chiller's two recipes name `oritech:cooler`, and the port reads them with its own
        // parser for the same reason: a 26.3 loader knows nothing of this mod's recipe kind.
        registrar.register_recipe_type(support::COOLER_RECIPE);
        registrar.register_raw_recipe_serializer(support::COOLER_RECIPE, support::COOLER_RECIPE);
        // The lava generator's one carried recipe names `oritech:lava_generator`, with the same
        // reason (and the same startup failure without it).
        registrar.register_recipe_type(support::LAVA_RECIPE);
        registrar.register_raw_recipe_serializer(support::LAVA_RECIPE, support::LAVA_RECIPE);
        // The assembler's five carried recipes name `oritech:assembler`, with four ingredients
        // each and one result; the port reads them with its own parser for the same reason.
        registrar.register_recipe_type(support::ASSEMBLER_RECIPE);
        registrar
            .register_raw_recipe_serializer(support::ASSEMBLER_RECIPE, support::ASSEMBLER_RECIPE);
        // The foundry's four carried alloys name `oritech:foundry`; without its serializer the
        // game refuses the whole data pack at load ("unregistered recipe serializer
        // oritech:foundry") and never opens the world — the same hard startup error the
        // pulverizer's and the centrifuge's notes record.
        registrar.register_recipe_type(support::FOUNDRY_RECIPE);
        registrar.register_raw_recipe_serializer(support::FOUNDRY_RECIPE, support::FOUNDRY_RECIPE);
        // The centrifuge's two carried recipes name its item and fluid tables
        // (`oritech:centrifuge`, `oritech:centrifuge_fluid`); without both serializers the
        // game refuses the files at load, the same hard startup error as the pulverizer's.
        registrar.register_recipe_type(support::CENTRIFUGE_RECIPE);
        registrar
            .register_raw_recipe_serializer(support::CENTRIFUGE_RECIPE, support::CENTRIFUGE_RECIPE);
        registrar.register_recipe_type(support::CENTRIFUGE_FLUID_RECIPE);
        registrar.register_raw_recipe_serializer(
            support::CENTRIFUGE_FLUID_RECIPE,
            support::CENTRIFUGE_FLUID_RECIPE,
        );
        // The grinder's carried files name `oritech:grinder`; without this type
        // and its raw serializer the game refuses them at load (the foundry's
        // startup crash, recorded in the notes).
        registrar.register_recipe_type(support::GRINDER_RECIPE);
        registrar.register_raw_recipe_serializer(support::GRINDER_RECIPE, support::GRINDER_RECIPE);
        // The Atomic Forge's carried wafer file names `oritech:atomic_forge`;
        // without its type and raw serializer the game refuses the data pack at
        // load (the foundry's startup crash, recorded in the notes).
        registrar.register_recipe_type(support::ATOMIC_RECIPE);
        registrar.register_raw_recipe_serializer(support::ATOMIC_RECIPE, support::ATOMIC_RECIPE);
        // The refinery's carried lava file names `oritech:refinery`; without
        // its type and raw serializer the game refuses it at load (the same
        // hard startup error as the foundry's).
        registrar.register_recipe_type(support::REFINERY_RECIPE);
        registrar
            .register_raw_recipe_serializer(support::REFINERY_RECIPE, support::REFINERY_RECIPE);
        // The deep drill's eleven files name `oritech:deep_drill`; without its
        // type and raw serializer the game refuses them at load (the foundry's
        // startup crash, recorded in the notes).
        registrar.register_recipe_type(support::DEEP_DRILL_RECIPE);
        registrar
            .register_raw_recipe_serializer(support::DEEP_DRILL_RECIPE, support::DEEP_DRILL_RECIPE);
        // 0.2.20: the mod's own tank fluids the carried recipes consume —
        // `oritech:still_steam` (cooler `snow`) and `oritech:still_sheol_fire`
        // (lavagen `sheolfire`). Tank-only declarations: a declared key is
        // what lets the engine's fluid handler name what a tank holds and
        // accept it (`accepted 0` before). The jar's world forms (liquid
        // blocks, buckets, `flowing_steam`) are not carried — no carried
        // recipe needs them; the refinery that makes these fluids is a later
        // slice.
        for fluid in support::declared_fluids() {
            let _ = registrar.declare_fluid(fluid);
        }
        // Slice 17: the target designator is a plain content item whose own
        // `useOn` stores/applies the position its stack carries; the Part is
        // scoped to that item, so no other stack is asked. Binding the key
        // first keeps the two registrar borrows apart.
        let designator = registrar.item_key(support::TARGET_DESIGNATOR);
        registrar.item_part(designator, DesignatorPart);
        for block in [
            support::GENERATOR,
            support::PULVERIZER,
            support::FURNACE,
            support::COOLER,
            support::LAVA,
            support::ASSEMBLER,
            support::CENTRIFUGE,
            support::FOUNDRY,
            support::GRINDER,
            support::ATOMIC,
            support::REFINERY,
            support::DEEP_DRILL,
            support::LASER_ARM,
        ] {
            let key = registrar.block_key(block);
            if let Some(container) = support::container(block) {
                registrar.block_container(&key, container);
            }
            if let Some(battery) = support::battery(block) {
                registrar.block_energy(&key, battery);
            }
            if let Some(tanks) = support::fluids(block) {
                registrar.block_fluids(&key, tanks);
            }
        }
        let generator = registrar
            .block_entity_type(support::GENERATOR_TYPE)
            .blocks(&[support::GENERATOR])
            .build();
        let pulverizer = registrar
            .block_entity_type(support::PULVERIZER_TYPE)
            .blocks(&[support::PULVERIZER])
            .build();
        let furnace = registrar
            .block_entity_type(support::FURNACE_TYPE)
            .blocks(&[support::FURNACE])
            .build();
        let cooler = registrar
            .block_entity_type(support::COOLER_TYPE)
            .blocks(&[support::COOLER])
            .build();
        let lava = registrar
            .block_entity_type(support::LAVA_TYPE)
            .blocks(&[support::LAVA])
            .build();
        let assembler = registrar
            .block_entity_type(support::ASSEMBLER_TYPE)
            .blocks(&[support::ASSEMBLER])
            .build();
        let centrifuge = registrar
            .block_entity_type(support::CENTRIFUGE_TYPE)
            .blocks(&[support::CENTRIFUGE])
            .build();
        let foundry = registrar
            .block_entity_type(support::FOUNDRY_TYPE)
            .blocks(&[support::FOUNDRY])
            .build();
        let grinder = registrar
            .block_entity_type(support::GRINDER_TYPE)
            .blocks(&[support::GRINDER])
            .build();
        let atomic = registrar
            .block_entity_type(support::ATOMIC_TYPE)
            .blocks(&[support::ATOMIC])
            .build();
        let refinery = registrar
            .block_entity_type(support::REFINERY_TYPE)
            .blocks(&[support::REFINERY])
            .build();
        let deep_drill = registrar
            .block_entity_type(support::DEEP_DRILL_TYPE)
            .blocks(&[support::DEEP_DRILL])
            .build();
        let laser_arm = registrar
            .block_entity_type(support::LASER_ARM_TYPE)
            .blocks(&[support::LASER_ARM])
            .build();
        let combi = registrar
            .block_entity_type(support::COMBI_TYPE)
            .blocks(&[crate::runtime::COMBI_ADDON])
            .build();
        if let Err(error) = registrar.block_entity_part(&generator, GeneratorPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&pulverizer, PulverizerPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&furnace, FurnacePart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&cooler, CoolerPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&lava, LavaPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&assembler, AssemblerPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&centrifuge, CentrifugePart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&foundry, FoundryPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&grinder, GrinderPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&atomic, AtomicPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&refinery, RefineryPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&deep_drill, DeepDrillPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&laser_arm, LaserArmPart) {
            registrar.refuse(&error.to_string());
        }
        if let Err(error) = registrar.block_entity_part(&combi, CombiPart) {
            registrar.refuse(&error.to_string());
        }
    }

    /// Register the designator's stored-position component before content
    /// loads (`ComponentContent.TARGET_POSITION`, a persistent BlockPos
    /// upstream; here the three-int list `support::TargetPosition` reads).
    fn component_types(&self, context: &RegistrationContext, event: &mut ComponentTypesEvent<'_>) {
        event.register(support::TARGET_POSITION.into());
        // Slice 22: the combi's spliced tally (`ComponentContent.ADDON_DATA`),
        // read back by `support::AddonData`.
        event.register(support::ADDON_DATA.into());
    }

    /// `/oritech info|energy|fluid|slot|target`: the harness controls. Upstream
    /// has no commands of its own (its GUI and config are the only controls);
    /// these exist so a player without the GUI, and the harness, can read and set
    /// a machine's buffers. The dispatcher parses and resolves the arguments, so
    /// each executor only reads the machine and answers.
    fn register_commands(&self, _host: &mut dyn ServerHost, event: &mut RegisterCommandsEvent<'_>) {
        /// A `block_pos` argument by name.
        fn pos_arg(invocation: &CommandInvocation, name: &str) -> Option<[i32; 3]> {
            invocation
                .arguments
                .iter()
                .find(|a| a.name == name)
                .and_then(|a| match &a.value {
                    CommandArgumentValue::BlockPos(pos) => Some(*pos),
                    _ => None,
                })
        }
        /// An `integer` argument by name.
        fn int_arg(invocation: &CommandInvocation, name: &str) -> Option<i32> {
            invocation
                .arguments
                .iter()
                .find(|a| a.name == name)
                .and_then(|a| match &a.value {
                    CommandArgumentValue::Integer(value) => Some(*value),
                    _ => None,
                })
        }
        /// A `string`/`text` argument by name.
        fn str_arg(invocation: &CommandInvocation, name: &str) -> Option<String> {
            invocation
                .arguments
                .iter()
                .find(|a| a.name == name)
                .and_then(|a| match &a.value {
                    CommandArgumentValue::String(value) => Some(value.clone()),
                    _ => None,
                })
        }

        event.commands.push(
            Command::new("oritech info <pos:block_pos>").executes(|host, _source, invocation| {
                let Some(pos) = pos_arg(invocation, "pos") else {
                    return Err(Box::new(Text::literal("missing <pos>")));
                };
                match support::info_line(host, pos) {
                    Some(line) => {
                        let _ = host.commands().feedback(Text::literal(line), false);
                        Ok(0)
                    }
                    None => Err(Box::new(Text::literal(format!(
                        "{pos:?} is not a mod block entity."
                    )))),
                }
            }),
        );
        event.commands.push(
            Command::op("oritech energy <pos:block_pos> <amount:integer>", 2).executes(
                |host, _source, invocation| {
                    let (Some(pos), Some(amount)) =
                        (pos_arg(invocation, "pos"), int_arg(invocation, "amount"))
                    else {
                        return Err(Box::new(Text::literal("missing <pos> or <amount>")));
                    };
                    match support::set_energy(host, pos, amount) {
                        Some(line) => {
                            let _ = host.commands().feedback(Text::literal(line), false);
                            Ok(0)
                        }
                        None => Err(Box::new(Text::literal(format!(
                            "{pos:?} is not an Oritech machine."
                        )))),
                    }
                },
            ),
        );
        // The chiller's tank, filled through the engine's own fluid handler: the
        // harness has no bucket path into a mod block entity, and this is the
        // same harness-control shape as `/oritech energy`. The fluid is a greedy
        // `text`: the pin's `word` argument stops at a `:`, so a namespaced fluid
        // id cannot be one.
        event.commands.push(
            Command::op(
                "oritech fluid <pos:block_pos> <amount:integer> <fluid:text>",
                2,
            )
            .executes(|host, _source, invocation| {
                let (Some(pos), Some(amount), Some(fluid)) = (
                    pos_arg(invocation, "pos"),
                    int_arg(invocation, "amount"),
                    str_arg(invocation, "fluid"),
                ) else {
                    return Err(Box::new(Text::literal(
                        "missing <pos>, <amount> or <fluid>",
                    )));
                };
                match support::set_fluid(host, pos, fluid.trim(), amount) {
                    Some(line) => {
                        let _ = host.commands().feedback(Text::literal(line), false);
                        Ok(0)
                    }
                    None => Err(Box::new(Text::literal(format!(
                        "{pos:?} has no Oritech fluid tank."
                    )))),
                }
            }),
        );
        // A machine's *output* slots have no other route: the right click fills
        // an input slot only, and `ctl container` cannot see a mod block entity.
        // The item is a greedy `text` for the same `:` reason as the fluid.
        event.commands.push(
            Command::op(
                "oritech slot <pos:block_pos> <slot:integer> <count:integer> <item:text>",
                2,
            )
            .executes(|host, _source, invocation| {
                let (Some(pos), Some(slot), Some(count), Some(item)) = (
                    pos_arg(invocation, "pos"),
                    int_arg(invocation, "slot"),
                    int_arg(invocation, "count"),
                    str_arg(invocation, "item"),
                ) else {
                    return Err(Box::new(Text::literal(
                        "missing <pos>, <slot>, <count> or <item>",
                    )));
                };
                match support::set_slot(host, pos, slot, count, item.trim()) {
                    Some(line) => {
                        let _ = host.commands().feedback(Text::literal(line), false);
                        Ok(0)
                    }
                    None => Err(Box::new(Text::literal(format!(
                        "{pos:?} has no Oritech container."
                    )))),
                }
            }),
        );
        // Aiming the laser arm: upstream's designator item stores the clicked
        // position on the held stack and applies it to the arm it then clicks;
        // the harness sets the same saved aim directly (notes.md, slice 16).
        event.commands.push(
            Command::op("oritech target <pos:block_pos> <target:block_pos>", 2).executes(
                |host, _source, invocation| {
                    let (Some(pos), Some(target)) =
                        (pos_arg(invocation, "pos"), pos_arg(invocation, "target"))
                    else {
                        return Err(Box::new(Text::literal("missing <pos> or <target>")));
                    };
                    match support::set_target(host, pos, target) {
                        Some(line) => {
                            let _ = host.commands().feedback(Text::literal(line), false);
                            Ok(0)
                        }
                        None => Err(Box::new(Text::literal(format!(
                            "{pos:?} is not a laser arm."
                        )))),
                    }
                },
            ),
        );
    }

    /// A right click on a machine inserts fuel or a recipe input, or reads its
    /// state with an empty hand; there is no GUI in slice 1 (`right_click_block`
    /// is the pre-block, cancellable route the retired bundle used).
    fn right_click_block(&self, host: HostSide, event: &mut RightClickBlockEvent<'_>) -> Flow {
        support::right_click(host, event)
    }

    /// After a level's tick: the queued generator positions hand their FE to the
    /// pulverizers beside them. A ticked block entity is out of the world during
    /// its own tick, which is why this waits for here.
    fn level_tick_post(&self, host: HostSide, event: &mut LevelTickPostEvent) {
        let HostSide::Server(host) = host else {
            return;
        };
        support::on_level_tick_post(host, event.level);
    }

    /// A world opened or closed: the parsed recipe cache and the push queue
    /// belong to one world.
    fn server_stopped(&self, _host: &mut dyn ServerHost, _event: &mut ServerStoppedEvent) {
        support::reset_world_state();
    }
}

/// The Basic Generator's block entity.
struct GeneratorPart;
/// The Pulverizer's block entity.
struct PulverizerPart;
/// The Powered Furnace's block entity.
struct FurnacePart;
/// The Industrial Chiller's block entity.
struct CoolerPart;
/// The Lava Generator's block entity.
struct LavaPart;
/// The Assembler's block entity.
struct AssemblerPart;
/// The Centrifuge's block entity.
struct CentrifugePart;
/// The Foundry's block entity.
struct FoundryPart;
/// The Fragment Forge's block entity.
struct GrinderPart;

/// The Atomic Forge's block entity: the charge-gated processing machine.
struct AtomicPart;
/// The Refinery's block entity: the nine-core fluid-output machine.
struct RefineryPart;
/// The Deep Drill's block entity: the 26-core node-drilling machine.
struct DeepDrillPart;
/// The Enderic Laser arm's block entity: the one-core aimed FE transmitter.
struct LaserArmPart;
/// The Target Designator item: its `useOn` stores a clicked position on the
/// stack and applies it to a clicked laser arm (slice 17).
struct DesignatorPart;
/// The Combi Addon's block entity: it stores the spliced tally and never
/// ticks (`CombiAddonEntity`); the connected machine reads it each tick.
struct CombiPart;

#[mod_api::sunrise_part]
impl BlockPart for CombiPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for CombiPart {
    /// `CombiAddonEntity`'s constructor state: an empty saved compound with
    /// no stored tally until a data-carrying stack places the block.
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }
}

#[mod_api::sunrise_part]
impl ItemPart for DesignatorPart {
    fn use_on(&self, host: HostSide, event: &mut UseOnEvent<'_>) -> Option<InteractionResult> {
        support::designator_use_on(host, event)
    }
}

#[mod_api::sunrise_part]
impl BlockPart for GeneratorPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for GeneratorPart {
    /// `EntityBlock.newBlockEntity`: an empty saved compound; the first tick
    /// fills it.
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: load one fuel item when upstream would, burn one tick
    /// for 32 FE, then queue the adjacent transfer.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_generator(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for PulverizerPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for PulverizerPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: find the matching recipe, check the output room, and let
    /// the pure state machine spend FE and advance. A Control Unit Addon in the
    /// machine's slot with a signal on it holds the whole tick (upstream's
    /// `disabledViaRedstone`), which is why the tick can answer `Unchanged`.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_pulverizer(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for FurnacePart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for FurnacePart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: a machine whose core is gone is disassembled, an
    /// unassembled one does nothing, and an assembled one smelts one vanilla
    /// smelting recipe at twice a furnace's speed.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_furnace(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for CoolerPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for CoolerPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the furnace's assembly gate, then one cooler craft from
    /// the fluid in the tank, which the craft takes its millibuckets out of.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_cooler(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for LavaPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for LavaPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the multiblock gate, then one lava burn from the tank —
    /// 64 FE a tick into a 100,000 FE buffer that only gives energy out.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let changed = support::tick_lava_generator(tick.host(), level, pos, &mut nbt);
        if !changed {
            return;
        }
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for AssemblerPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for AssemblerPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the three-core assembly gate, then one `oritech:assembler`
    /// craft from the four input slots into the one output.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_assembler(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for FoundryPart {}

#[mod_api::sunrise_part]
impl BlockPart for CentrifugePart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for FoundryPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the three-core assembly gate, then one `oritech:foundry`
    /// alloy from the two input slots into the one output.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_foundry(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockEntityPart for CentrifugePart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the one-core assembly gate, then one `oritech:centrifuge`
    /// craft — or, with a Fluid Addon in a slot, the fluid table — from the one
    /// input slot into the two outputs.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_centrifuge(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for GrinderPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for GrinderPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the seven-core assembly gate, then one `oritech:grinder`
    /// craft from the one input into three outputs at 256 FE a tick.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_grinder(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for AtomicPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for AtomicPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the eight-core assembly gate, then the recipe-sized
    /// full-buffer charge gate. Nothing is consumed until the buffer is complete.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_atomic(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for RefineryPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for RefineryPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the nine-core assembly gate, then one
    /// `oritech:refinery` craft — the input tank drains and the output tanks
    /// fill from this tick's own saved compound (the capability refuses a
    /// ticking block entity, so the payload write is the surface).
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_refinery(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for DeepDrillPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for DeepDrillPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the 26-core assembly gate, then one step toward the
    /// targeted node block's output at 1,024 FE a step.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_deep_drill(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}

#[mod_api::sunrise_part]
impl BlockPart for LaserArmPart {}

#[mod_api::sunrise_part]
impl BlockEntityPart for LaserArmPart {
    fn block_entity(
        &self,
        _level: LevelSide,
        _event: &mut BlockEntityEvent<'_>,
    ) -> Option<Compound> {
        Some(Compound::new())
    }

    /// One server tick: the one-core assembly gate, then queue the firing
    /// (128 FE into the aimed machine) for `level_tick_post`, where the
    /// target's buffer can be written past its insert limit.
    fn block_entity_tick(&self, event: &mut BlockEntityTickEvent<'_>) {
        let tick = &mut event.subject;
        let Some((pos, level)) = tick.with_view(|view| (view.position(), view.level())) else {
            return;
        };
        let saved = tick.with_view(|view| view.nbt().clone()).unwrap_or_default();
        let mut nbt = saved.clone();
        let mut items = read_items(tick);
        let changed = support::tick_laser_arm(tick.host(), level, pos, &mut nbt, &mut items);
        if !changed {
            return;
        }
        write_items(tick, &items);
        write_nbt(tick, &saved, &nbt);
        if let Some(handle) = tick.with_view(|view| view.handle()) {
            let _ = handle.set_changed(tick.host());
        }
    }
}


/// Every item slot of the ticking entity, as owned stacks (index = slot).
fn read_items(tick: &mut BlockEntityScope<'_>) -> Vec<Option<ItemStack>> {
    let slots = tick.with_view(|view| view.item_slots()).unwrap_or(0);
    (0..slots)
        .map(|slot| {
            tick.with_view(|view| {
                view.item_slot(u32::try_from(slot).unwrap_or(u32::MAX))
                    .and_then(|stack| stack.to_owned())
            })
            .flatten()
        })
        .collect()
}

/// Write every item slot back after the tick reported a change.
fn write_items(tick: &mut BlockEntityScope<'_>, items: &[Option<ItemStack>]) {
    for (slot, stack) in items.iter().enumerate() {
        tick.with_view(|mut view| {
            let _ = view.set_item_slot(u32::try_from(slot).unwrap_or(u32::MAX), stack.clone());
        });
    }
}

/// Persist the saved-compound fields the tick changed, one key at a time
/// (`set_nbt` edits a single key; removed keys are cleared with `None`).
fn write_nbt(tick: &mut BlockEntityScope<'_>, before: &Compound, after: &Compound) {
    tick.with_view(|mut view| {
        for (key, value) in after.iter() {
            if before.get(key) != Some(value) {
                view.set_nbt(key.clone(), Some(value.clone()));
            }
        }
        for key in before.keys() {
            if !after.contains_key(key) {
                view.set_nbt(key.clone(), None);
            }
        }
    });
}
