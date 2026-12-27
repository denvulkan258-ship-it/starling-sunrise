//! Mekanism for Horizon — slices 1–19, one flat SDK package (mod API 0.2).
//!
//! The carried blocks, items, models, textures, recipes, loot, tag and lang are
//! the `assets/` and `data/` at the package root; the behaviour is the one
//! `impl Hooks` in this file and its glue in [`support`]. The rules themselves
//! live in [`runtime`], byte-identical to the retired `.hnmod` bundle's
//! `runtime.rs`.
//!
//! What the retired bundle expressed as eight injected helpers is here three
//! shapes: each block's block entity is a **Part** (attached to the type
//! declared for the block), its container and its energy buffer are
//! **declarations** keyed by the block, and the harness commands are the typed
//! `register_commands`/`run_mod_command` pair. Its embedded-content helper has
//! no successor: one `.hmod` carries the content and the code, which is what
//! that helper existed to work around.
use mod_api::{
    self, Command, CommandArgumentValue, CommandInvocation, CommandSource, Hooks, LevelRef,
    RegisterCommandsEvent, Registrar, RegistrationContext, ServerHost, Text,
};

pub mod chemical;
mod support;

pub mod runtime;

/// Whether this command source may read the machine at `pos`: an operator
/// (permission ≥ 2), or a player in the same level within
/// [`runtime::INSPECT_RANGE`] of the block.
fn may_read(host: &mut dyn ServerHost, source: &CommandSource, level: LevelRef, pos: [i32; 3]) -> bool {
    let op = source.permission().level() >= runtime::LEVEL_ADMINS;
    match source {
        CommandSource::Player { player, .. } => {
            let same_level = player.level(host) == Some(level);
            let distance = player
                .entity()
                .position(host)
                .map(|at| {
                    let block = [
                        f64::from(pos[0]) + 0.5,
                        f64::from(pos[1]) + 0.5,
                        f64::from(pos[2]) + 0.5,
                    ];
                    (0..3)
                        .map(|axis| (at[axis] - block[axis]).powi(2))
                        .sum::<f64>()
                        .sqrt()
                })
                .unwrap_or(f64::MAX);
            runtime::may_inspect(op, same_level, distance)
        }
        _ => op,
    }
}

#[derive(Default)]
struct Mod;

#[mod_api::sunrise_mod]
impl Hooks for Mod {
    /// Declare the five blocks: the three machines' containers and buffers,
    /// the cube's and the cable's buffers, and a block entity type each.
    ///
    /// The retired bundle wrote each of these into a hook's shared output
    /// (`block_entity`, `block_entity_ticks`, `block_entity_container`,
    /// `block_entity_energy`) and had to check the block id first. A
    /// declaration is keyed by the block, so a foreign block is another key and
    /// cannot be touched.
    fn register(&self, registrar: &mut dyn Registrar, context: &RegistrationContext) {
        support::declare(registrar, context);
    }

    /// `/mekanism ...`: the harness controls the in-game check uses, since
    /// the slice draws no GUI of its own. Each usage carries its executor, and
    /// the server checks the operator level before the body runs.
    fn register_commands(&self, _host: &mut dyn ServerHost, event: &mut RegisterCommandsEvent<'_>) {
        for (usage, level) in COMMANDS {
            let command = if *level == 0 {
                Command::new(usage)
            } else {
                Command::op(usage, *level)
            };
            event.commands.push(
                command.executes(|host, source, invocation| command_line(host, source, invocation)),
            );
        }
    }
}

/// Every usage this package registers: the text the dispatcher parses and the
/// operator level it needs.
const COMMANDS: &[(&str, u8)] = &[
    ("mekanism info <pos:block_pos>", 0),
    ("mekanism energy <amount:integer> <pos:block_pos>", 2),
    ("mekanism progress <pos:block_pos>", 0),
    // Slice 20: the rotary Condensentrator's mode toggle (upstream's
    // Configurator right-click), saved as the block entity's `mode` boolean.
    ("mekanism mode <pos:block_pos>", 2),
    // Slice 22: install/remove one SPEED or ENERGY upgrade — the harness's
    // stand-in for upstream's upgrade inventory slot.
    ("mekanism upgrade speed <pos:block_pos>", 2),
    ("mekanism upgrade energy <pos:block_pos>", 2),
    ("mekanism upgrade speed remove <pos:block_pos>", 2),
    ("mekanism upgrade energy remove <pos:block_pos>", 2),
    // Slice 4's chemical capability: read it as a consumer through the key,
    // put a chemical in and take one out through it, and read the item's.
    ("mekanism chemical list", 0),
    ("mekanism chemical read <pos:block_pos>", 0),
    ("mekanism chemical insert <amount:integer> <chemical:id> <pos:block_pos>", 2),
    ("mekanism chemical drain <amount:integer> <pos:block_pos>", 2),
    // The washer's output tank is a handler's second one; this names it.
    ("mekanism chemical drain-tank <amount:integer> <tank:integer> <pos:block_pos>", 2),
    ("mekanism chemical dropper", 0),
    // Slice 8's fluid side: the game's own `horizon:fluids`, read and filled.
    ("mekanism fluid read <pos:block_pos>", 0),
    ("mekanism fluid insert <amount:integer> <pos:block_pos>", 2),
];

/// A `block_pos` argument by name.
fn pos_arg(invocation: &CommandInvocation) -> Option<[i32; 3]> {
    invocation
        .arguments
        .iter()
        .find(|argument| argument.name == "pos")
        .and_then(|argument| match &argument.value {
            CommandArgumentValue::BlockPos(pos) => Some(*pos),
            _ => None,
        })
}

/// An `integer` argument by name.
fn int_arg(invocation: &CommandInvocation, name: &str) -> Option<i32> {
    invocation
        .arguments
        .iter()
        .find(|argument| argument.name == name)
        .and_then(|argument| match &argument.value {
            CommandArgumentValue::Integer(value) => Some(*value),
            _ => None,
        })
}

/// An `id`/`string` argument by name.
fn text_arg(invocation: &CommandInvocation, name: &str) -> Option<String> {
    invocation
        .arguments
        .iter()
        .find(|argument| argument.name == name)
        .and_then(|argument| match &argument.value {
            CommandArgumentValue::String(value) => Some(value.clone()),
            _ => None,
        })
}

/// The command bodies. The arguments are parsed and resolved by the server's
/// dispatcher, so a malformed command never reaches here; the answers are the
/// 0.1.0 text, byte for byte, so its e2e assertions still match.
fn command_line(
    host: &mut dyn ServerHost,
    source: &CommandSource,
    invocation: &CommandInvocation,
) -> Result<i32, Box<Text>> {
    let literals: Vec<&str> = invocation.literals.iter().map(String::as_str).collect();
    // The chemical readouts answer lines of their own, and two of them take
    // no position; every other usage resolves one before it runs.
    let line = match literals.as_slice() {
        ["mekanism", "chemical", "list"] => support::chemical_list(host),
        ["mekanism", "chemical", "dropper"] => support::chemical_dropper(host, source),
        literals => {
            let Some(pos) = pos_arg(invocation) else {
                return Err(Box::new(Text::literal("missing <pos>")));
            };
            match literals {
                ["mekanism", "info"] => {
                    let Some(level) = host.level(host.dimension()) else {
                        return Ok(0);
                    };
                    if !may_read(host, source, level, pos) {
                        let line = format!(
                            "You must be an operator or within {:.0} blocks of the machine.",
                            runtime::INSPECT_RANGE
                        );
                        let _ = host.commands().feedback(Text::literal(line), false);
                        return Ok(0);
                    }
                    if support::is_chemical_tank(host, pos) {
                        // A chemical tank has no FE buffer: its line is its tank's.
                        support::chemical_readout(host, pos)
                    } else {
                        support::info_line(host, pos)
                            .unwrap_or_else(|| "No block entity there.".to_owned())
                    }
                }
                ["mekanism", "energy"] => {
                    let Some(amount) = int_arg(invocation, "amount") else {
                        return Err(Box::new(Text::literal("missing <amount>")));
                    };
                    match support::set_energy(host, pos, amount) {
                        Some(after) => format!("Energy set to {after} FE."),
                        None => "No block entity there.".to_owned(),
                    }
                }
                ["mekanism", "progress"] => support::progress_line(host, pos)
                    .unwrap_or_else(|| "No block entity there.".to_owned()),
                ["mekanism", "mode"] => support::toggle_mode(host, pos),
                ["mekanism", "upgrade", "speed"] => {
                    support::install_upgrade(host, source, pos, runtime::UpgradeKind::Speed)
                }
                ["mekanism", "upgrade", "energy"] => {
                    support::install_upgrade(host, source, pos, runtime::UpgradeKind::Energy)
                }
                ["mekanism", "upgrade", "speed", "remove"] => {
                    support::remove_upgrade(host, source, pos, runtime::UpgradeKind::Speed)
                }
                ["mekanism", "upgrade", "energy", "remove"] => {
                    support::remove_upgrade(host, source, pos, runtime::UpgradeKind::Energy)
                }
                ["mekanism", "chemical", "read"] => support::chemical_readout(host, pos),
                ["mekanism", "chemical", "insert"] => {
                    let Some(amount) = int_arg(invocation, "amount") else {
                        return Err(Box::new(Text::literal("missing <amount>")));
                    };
                    let Some(chemical) = text_arg(invocation, "chemical") else {
                        return Err(Box::new(Text::literal("missing <chemical>")));
                    };
                    support::chemical_insert(host, pos, &chemical, u32::try_from(amount).unwrap_or(0))
                }
                ["mekanism", "chemical", "drain"] => {
                    let Some(amount) = int_arg(invocation, "amount") else {
                        return Err(Box::new(Text::literal("missing <amount>")));
                    };
                    support::chemical_drain(host, source, pos, u32::try_from(amount).unwrap_or(0))
                }
                ["mekanism", "chemical", "drain-tank"] => {
                    let (Some(amount), Some(tank)) = (
                        int_arg(invocation, "amount"),
                        int_arg(invocation, "tank"),
                    ) else {
                        return Err(Box::new(Text::literal("missing <amount> or <tank>")));
                    };
                    support::chemical_drain_tank(
                        host,
                        source,
                        pos,
                        usize::try_from(tank).unwrap_or(usize::MAX),
                        u32::try_from(amount).unwrap_or(0),
                    )
                }
                ["mekanism", "fluid", "read"] => support::fluid_read(host, pos),
                ["mekanism", "fluid", "insert"] => {
                    let Some(amount) = int_arg(invocation, "amount") else {
                        return Err(Box::new(Text::literal("missing <amount>")));
                    };
                    support::fluid_insert(host, pos, u32::try_from(amount).unwrap_or(0))
                }
                _ => return Ok(0),
            }
        }
    };
    let _ = host.commands().feedback(Text::literal(line), false);
    Ok(0)
}
