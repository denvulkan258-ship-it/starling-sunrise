package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register namespaced NBT component types before content loads. Call [`ComponentTypesEvent::register`] with each [`crate::ComponentType`] (or explicit `namespace:path` via `.into()`, such as `"mymod:charge".into()`). Call [`crate::ComponentType::per_stack_instance_identity`] on a component type whose value is a per-stack instance identifier (ignored for stack merging, stripped from the new stack on partial split and slot clone, still synced to clients). Invalid and duplicate IDs, including IDs already used by built-in components, are refused before the component registry freezes.
 */
@SideAnnotation(Side.BOTH)
public interface ComponentTypes {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void componentTypes(java.util.List<java.lang.Object> types, CallbackInfo ci);
}