package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `BlockDropsEvent`: `Block.dropResources` has prepared the item entities but has not joined them to the level. Fires for player and mob block breaks using this path, and level-side breaks (pistons, water, neighbour updates, `/setblock destroy`). Not fired for explosions, dispensers or other loot-table drops. Use `can_drop_from_explosion` to decide whether a blasted block drops, and `loot_drops` to edit its stacks before the blast merges them. Player and mob loot also runs `loot_drops` first; other level-side breaks do not. `breaker` is the breaking player's UUID, if any; `breaker_entity` is the player or mob that broke the block, if known. `tool` lends the breaking stack as an [`ItemStackView`]; it is absent if empty or unrepresentable. Call [`ItemStackView::project`] to copy components on demand. `block_entity` is the original break subject's resident handle, never a replacement. If the original was removed or stored only in the chunk, `block_entity_data` lends its read-only payload, including `CustomName` but not identity or position. A break of a block without a block entity has neither field. `drops` is a live [`PreparedBlockDrops`] view. Positions and motion have already been drawn. Inspect scalar fields without projecting components, edit in place with [`PreparedDropMut`] to keep each item's constructor RNG, or copy/add/replace entries with owned [`ItemDrop`] captures. Stack writes validate per edit with [`StackWriteError`], leaving other entries, experience, and cancellation unchanged if an edit is refused. `experience` is the award at the centre after enchantments. When accepted, item entities join before the experience award. Cancel to suppress the items, experience and other `spawnAfterBreak` effects (such as silverfish); bees from `playerDestroy` still come out. With the `block_drops` gamerule off, positions are still drawn but the initial list is empty and neither items nor experience spawn. Authoritative server only; uses a read-only level host.
 */
public final class BlockDrops {
    public static final String ID = "block_drops";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockDropsEvent";

    private BlockDrops() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
