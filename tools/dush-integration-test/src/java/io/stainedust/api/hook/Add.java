package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Extra geometry in chunk section meshes (NeoForge's `AddSectionGeometryEvent`): `register(renderer)` adds the mod's own `SectionGeometry`, which the mesher asks to add its quads every time it meshes a section, on its worker threads. The quads are part of that section's mesh: they follow its rebuilds, are never drawn twice, and go when it unloads. Asked once at start on the client, before resources load. A registration callback that panics or incurs a phase refusal contributes no renderers.
 */
@SideAnnotation(Side.BOTH)
public interface Add {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void add(java.lang.Object origin, java.lang.Object context, java.lang.Object _0, java.lang.Object _0_2, java.lang.Object sectionquad, java.lang.Object uvs, java.lang.Object color, java.lang.Object translucent, CallbackInfo ci);
}