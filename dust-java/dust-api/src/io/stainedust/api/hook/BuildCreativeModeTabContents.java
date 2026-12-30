package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Edit a creative mode tab's ordered parent and search lists after its generator and before feature-flag filtering (NeoForge's `BuildCreativeModeTabContentsEvent`). Runs once for every registered tab, including Search, Hotbar and Inventory, on the logical side that requests the build. The event gives the tab id, enabled feature flags, permission profile and lends [`CreativeTabOutput`] for this tab's build. Entries borrow the output and edits are visible to later listeners in dispatch order. Sunrise keeps one last-build cache per logical side and world; opening the screen or reading through `ItemsHost::creative_tabs` may build it. Within a build, a same-parameter Host read sees completed tabs and the prior contents of tabs yet to be built, including the current tab. Different parameters are refused. Tag-only reloads do not rebuild. Invalid edits return typed errors and are logged. Both-list edits check and change parent before search without undoing parent on a search error. A panicking listener is reported and disabled for this session; completed edits stand, the next listener still runs, and the action that requested the catalog is not aborted.
 */
public final class BuildCreativeModeTabContents {
    public static final String ID = "build_creative_mode_tab_contents";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BuildCreativeModeTabContentsEvent";

    private BuildCreativeModeTabContents() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
