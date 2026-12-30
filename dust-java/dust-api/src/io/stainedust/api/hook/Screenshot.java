package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An F2 screenshot has been read back, before either PNG is written (`ScreenshotEvent`). Runs on the client thread with a `ClientHost`. `image` is the in-memory frame (`getImage`): RGBA8, top to bottom, `width * height * 4` bytes. Change it and the normal PNG is that image. A length other than `width * height * 4` writes nothing and reports screenshot failure. The HDR copy is not this image. Change `file_name`, a relative path inside the player's screenshots folder, or set `message` to replace the success chat line. `None` uses the normal translated, clickable line for the final file name. Return `Flow::Cancel` to write no files and post `message`, or the translated cancellation line when `message` is `None`. Invalid paths (including symlinks) report screenshot failure; parent folders are created. HDR copies follow the final name with `-hdr.png`. Agent captures and world icons do not fire this hook.
 */
public final class Screenshot {
    public static final String ID = "screenshot";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenshotEvent";

    private Screenshot() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
