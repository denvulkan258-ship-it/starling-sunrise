package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether the block state this part is attached to stops a sneaking player's slide down a climbable as scaffolding does (`IBlockExtension.isScaffolding`, which `LivingEntity.handleOnClimbable` asks of the block the player stands in). `entity` is the player's id and `pos` the block the player's position is in; `state` is that block's state. `scaffolding` starts with vanilla's answer, whether the state is `minecraft:scaffolding`, and a part may set either value: `true` lets a sneaking player keep sliding down a climbable in the block, as in scaffolding, and `false` stops the slide there though it is scaffolding. It is asked whenever the player is on a climbable and moving down, sneaking or not; the answer only matters while sneaking, and vanilla asks it of a `Player` only, so mobs never ask it. It fires on both sides and on the client's replayed ticks, so register the mod on both and keep the listener a pure function of its inputs. It is given the loop `context` of the side that ticks the player, and takes no `Host`. With no part attached to the state, the owning game checks the hook subscription and prepared API block key before any event conversion, so the cost is one table lookup. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.BOTH)
public interface IsScaffolding {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void isScaffolding(java.lang.Integer entity, java.lang.Object pos, java.lang.Object state, java.lang.Boolean scaffolding, CallbackInfo ci);
}