package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The mob's mod goals, added to its two selectors as `GoalSelector.addGoal` does in vanilla's `registerGoals`: fresh at every construction, so a goal's state is never saved. Branch on the mob with `event.goals.mob()`. Staged at `Mob` construction and dispatched with a scoped server host at the owning server boundary; the listener's transactional writes and the staged goals apply together, and apply refuses without recomputing if the mob or its selectors changed while listeners ran. Server-side.
 */
public final class RegisterGoals {
    public static final String ID = "register_goals";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "EntityPart";
    public static final String EVENT = "";

    private RegisterGoals() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
