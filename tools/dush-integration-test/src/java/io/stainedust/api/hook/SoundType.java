package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A block state's contextual sound type (`IBlockExtension.getSoundType`) is being read. `pos` and `state` describe the block; `entity` is the id and type of the entity stepping, landing, placing or digging, or `None` for a break or a dispenser placement. `cause` names the action, and `sound` starts with the state's base sound type. Edit its event keys or base volume and pitch without affecting the sound type's identity. The placing item may supply its own placement event, and a horse's hoof sound uses the returned type's identity. The game applies the action's normal factors and lets the sound engine resolve it. An event absent from the sound resources plays nothing. Supply keys parsed at load time, not raw names parsed again on every call. The read-only level host (`LevelSide`) reads the side that asked, at the shared selection sites and in client prediction alike: a part can pick a sound from a neighbouring block (`IBlockExtension.getSoundType` receives a `LevelReader`). It reads blocks, states, light, fluids, weather, enabled features, tags and resident block entities without loading chunks, and has no container, shape or signal view. Runs on the side that plays the sound. Keep answers a pure function of the inputs: the placer's client and the server must agree. Mining hits and sculk growth do not ask this hook. A mod that panics in this callback is reported and skipped by this hook for the rest of the session; its unfinished edit is not used.
 */
@SideAnnotation(Side.BOTH)
public interface SoundType {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void soundType(java.lang.Object pos, java.lang.Object state, java.util.Optional<io.stainedust.api.tuple.Pair<java.lang.Integer,java.lang.String>> entity, java.lang.Object cause, java.lang.Object sound, CallbackInfo ci);
}