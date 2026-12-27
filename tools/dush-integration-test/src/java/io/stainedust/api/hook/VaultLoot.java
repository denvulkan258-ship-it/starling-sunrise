package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A vault at `pos` is about to eject a loot item.
 */
@SideAnnotation(Side.SERVER)
public interface VaultLoot {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void vaultLoot(java.lang.Object pos, java.lang.String item, CallbackInfo ci);
}