package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Block `block` at `pos` opens its mod menu type `menu` for server player `player`: set `data` to hand the menu's screen bytes of your own (a machine's tier, mode or recipes), up to the negotiated envelope budget (vanilla's 1 MiB clientbound custom payload limit minus up to 29 bytes), which the client reads only from `MenuScreenOpen::extra` during construction (NeoForge's `openMenu` with an extra-data writer). Oversize data is logged and refuses the menu open. For live values use the menu's data slots (`MenuScreenFrame::data` on the client). The first mod to set `data` wins, so answer only for your blocks. The player's state is not swapped in.
 */
@SideAnnotation(Side.SERVER)
public interface MenuExtraData {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void menuExtraData(java.math.BigInteger player, java.lang.String menu, java.lang.String block, java.lang.Object pos, java.util.Optional<java.util.List<java.lang.Byte>> data, CallbackInfo ci);
}