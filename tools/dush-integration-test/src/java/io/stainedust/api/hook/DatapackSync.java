package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Collect recipe types once the joining player exists, after admission and before that player's recipes are sent. On reload, asked once per online player, at most once per player per reload, before their recipes are re-sent. With nobody online this hook is not asked. `player` always identifies the recipient. Configuration tags precede admission. Only this player's Sunrise client receives the selected recipes; vanilla clients receive nothing new. Recipes using a vanilla serializer carry the server's resolved item candidates, not the source's ingredient definitions or bound predicates. A mod serializer still writes its own recipe content. An empty answer retains the client's own recipes, or restores them after an earlier nonempty answer.
 */
@SideAnnotation(Side.SERVER)
public interface DatapackSync {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void datapackSync(java.lang.Object player, java.util.List<java.lang.String> recipetypes, CallbackInfo ci);
}