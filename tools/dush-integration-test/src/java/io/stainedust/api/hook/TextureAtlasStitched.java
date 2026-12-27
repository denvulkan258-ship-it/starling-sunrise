package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An atlas was stitched and published (`TextureAtlasStitchedEvent`): `atlas` names it. Fires once per atlas, the blocks' first and then the GUI's, during atlas publication before the model manager applies. Model lookups still see the previous generation (none at startup). It precedes `client_setup` on startup and `client_resources_reloaded` on later reloads. Listeners ordered after the model manager apply after both stitches. A refused prepare fires nothing. Look the sprites a mod draws up here, once, and keep what it finds until the next stitch of that atlas: `texture_sprites` for [`TextureAtlas::Blocks`], `gui_sprite` for [`TextureAtlas::Gui`]. Never look them up by name every frame. A sprite of an atlas the mod registered (`register_texture_atlases`) is stitched into its own texture, not the shared GUI atlas: the [`AtlasRegion`] `gui_sprite` answers for it holds UVs local to that texture, so draw it by its name (`TextureAtlasRegistration::sprite_name`), which selects the owning texture, and never combine its UVs with another sprite's atlas. Client-side. A panic rolls back the callback's journaled writes; the mod is reported and its callback skipped for the session without suppressing other mods' notifications.
 */
@SideAnnotation(Side.CLIENT)
public interface TextureAtlasStitched {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void textureAtlasStitched(java.lang.Object atlas, CallbackInfo ci);
}