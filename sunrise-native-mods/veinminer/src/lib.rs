use std::collections::{HashSet, VecDeque};

use mod_api::{BreakBlockEvent, Flow, Hooks, ServerHost};

const MAX_VEIN_BLOCKS: usize = 64;

#[derive(Default)]
struct Mod;

fn is_ore_id(id: &str) -> bool {
    id.ends_with("_ore")
        || id == "minecraft:ancient_debris"
        || id == "minecraft:gilded_blackstone"
}

#[mod_api::sunrise_mod]
impl Hooks for Mod {
    fn break_block(&self, host: &mut dyn ServerHost, event: &mut BreakBlockEvent<'_>) -> Flow {
        if event.cancelled {
            return Flow::Continue;
        }
        let target_key = event.state.block();
        let Some(block_id) = target_key.id(&*host) else {
            return Flow::Continue;
        };
        if !is_ore_id(block_id) {
            return Flow::Continue;
        }
        let Some(level) = host.level(host.dimension()) else {
            return Flow::Continue;
        };

        let mut visited = HashSet::new();
        let mut queue = VecDeque::new();
        let mut to_break = Vec::new();

        visited.insert(event.pos);
        queue.push_back(event.pos);

        while let Some(pos) = queue.pop_front() {
            if to_break.len() >= MAX_VEIN_BLOCKS {
                break;
            }
            for dx in -1..=1 {
                for dy in -1..=1 {
                    for dz in -1..=1 {
                        if dx == 0 && dy == 0 && dz == 0 {
                            continue;
                        }
                        let next = [pos[0] + dx, pos[1] + dy, pos[2] + dz];
                        if !visited.insert(next) {
                            continue;
                        }
                        let Some(state) = level.block_state(&*host, next) else {
                            continue;
                        };
                        if state.block() == target_key {
                            to_break.push(next);
                            queue.push_back(next);
                            if to_break.len() >= MAX_VEIN_BLOCKS {
                                break;
                            }
                        }
                    }
                    if to_break.len() >= MAX_VEIN_BLOCKS {
                        break;
                    }
                }
                if to_break.len() >= MAX_VEIN_BLOCKS {
                    break;
                }
            }
        }

        for p in to_break {
            let _ = level.destroy_block(host, p, true, None, None, false);
        }

        Flow::Continue
    }
}
