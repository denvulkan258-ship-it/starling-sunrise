package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register namespaced NBT component types before content loads. Call [`ComponentTypesEvent::register`] with each [`crate::ComponentType`] (or explicit `namespace:path` via `.into()`, such as `"mymod:charge".into()`). Call [`crate::ComponentType::per_stack_instance_identity`] on a component type whose value is a per-stack instance identifier (ignored for stack merging, stripped from the new stack on partial split and slot clone, still synced to clients). Invalid and duplicate IDs, including IDs already used by built-in components, are refused before the component registry freezes.
 */
public final class ComponentTypes {
    public static final String ID = "component_types";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 5;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ComponentTypesEvent";

    private ComponentTypes() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
