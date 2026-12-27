package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The enchanting power the supplied `state` at `pos` gives the table at `table_pos` (`IBlockExtension.getEnchantPowerBonus`). `power` starts at 1.0 for a block in `#minecraft:enchantment_power_provider`, 0.0 otherwise. Explicit reads return the answer unchanged; offers and particle sampling ignore a non-finite override. `level` is the read-only level for a live offer or explicit query. An explicit query can occur during another callback and can ask about a state that doesn't occupy `pos`, with either position outside the table's usual bookshelf scan. A nested query for a state already answering enchanting power is refused regardless of level or position. Offers and particle sampling apply the offset and transmitter checks. Only offers convert the sum to a cost. `level` is `None` when rebuilding the client particle snapshot at world entry, parts reload or after received tags and their listeners have been published. Both positions are the origin for this state-only snapshot. Particles use the cached answers, not a per-frame dispatch. Any nonzero answer qualifies its state when the intervening block transmits.
 */
@SideAnnotation(Side.BOTH)
public interface EnchantPowerBonus {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void enchantPowerBonus(java.util.Optional<java.lang.Object> level, java.lang.Object state, java.lang.Object pos, java.lang.Object tablepos, java.lang.Float power, CallbackInfo ci);
}