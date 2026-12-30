package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Extra geometry in chunk section meshes (NeoForge's `AddSectionGeometryEvent`): `register(renderer)` adds the mod's own `SectionGeometry`, which the mesher asks to add its quads every time it meshes a section, on its worker threads. The quads are part of that section's mesh: they follow its rebuilds, are never drawn twice, and go when it unloads. Asked once at start on the client, before resources load. A registration callback that panics or incurs a phase refusal contributes no renderers.
 */
public final class Add {
    public static final String ID = "add";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private Add() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
