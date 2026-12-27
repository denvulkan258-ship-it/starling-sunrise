package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Additional ingredient containers for server player `player` placing or checking a recipe in the mod crafting menu `menu` (`namespace:path`) at `pos`. The player's state is not swapped in. Push block positions to `sources`; containers are used after the player's inventory, in mod order and then push order. The engine silently skips `pos`, duplicates (first wins), and unavailable or non-lendable containers. No separate container-count cap applies. Chest-like block entities and mod containers with declared slots are lendable. No answer preserves vanilla placement. The engine takes ingredients and writes changed containers back, firing `container_changed`; this hook only names sources. Asked once per recipe-book placement/apply or server transfer check, not per tick.
 */
@SideAnnotation(Side.SERVER)
public interface RecipeSources {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void recipeSources(java.math.BigInteger player, java.lang.String menu, java.lang.Object pos, java.util.List<java.lang.Object> sources, CallbackInfo ci);
}