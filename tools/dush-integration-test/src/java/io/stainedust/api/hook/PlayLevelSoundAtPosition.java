package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A sound is about to play at `position` in `level` (NeoForge's `PlayLevelSoundEvent.AtPosition`, in `Level.playSeededSound`): every server sound not bound to an entity, mobs' own sounds included (`Entity.playSound` plays at the entity's position). A mod may change `sound`, `source`, `volume` and `pitch`, or set `cancel` and no player hears it; `original_volume` and `original_pitch` are as asked. The sound engine processes the supplied volume and pitch. Sounds the server's level plays during the tick are asked as they go out, at the end of the tick, with the state then. `/playsound` sends its packet directly and isn't asked, as in vanilla on the server. On the client, incoming sound packets ask before playback, including `/playsound`; client-predicted and game-event level requests ask here too. Canceling a sound does not cancel its action or prediction. Server and client requests are separate: `HostSide` identifies which one is being edited. UI and sound-engine-only playback do not ask this hook. For a transactional server request, the hook runs synchronously at the call; only the resolved effect is deferred. Sounds emitted by a level-sound listener are not re-dispatched to level-sound listeners. Both sides.
 */
@SideAnnotation(Side.BOTH)
public interface PlayLevelSoundAtPosition {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playLevelSoundAtPosition(java.lang.Object level, java.lang.Object position, java.lang.Object sound, java.lang.Object source, java.lang.Float volume, java.lang.Float pitch, java.lang.Float originalvolume, java.lang.Float originalpitch, java.lang.Boolean cancel, CallbackInfo ci);
}