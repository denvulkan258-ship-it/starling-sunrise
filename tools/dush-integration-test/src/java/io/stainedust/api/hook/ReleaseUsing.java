package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `Item.releaseUsing` of `stack`: `entity` let it go with `time_left` ticks of its `use_duration` left, so it was held for `duration - time_left` (a bow-like item shoots by that charge). Set `used` as vanilla's return, and the stack's use cooldown starts (`ItemStack.releaseUsing`). After the vanilla item's own release, once `living_entity_use_item_stop` let it through. Both sides, as vanilla's: change the world only where this `Game` runs the world, not on a server's client. Vanilla's, with no NeoForge counterpart (`LivingEntityUseItemEvent.Stop` is `living_entity_use_item_stop`); `on_stop_using` hears every stop, this one included.
 */
@SideAnnotation(Side.BOTH)
public interface ReleaseUsing {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void releaseUsing(java.lang.Object stack, java.util.Optional<java.lang.Integer> entity, java.lang.Integer timeleft, java.lang.Boolean used, CallbackInfo ci);
}