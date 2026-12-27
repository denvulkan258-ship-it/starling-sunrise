package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The commands native mods add to the server's command tree: push each usage with its executor attached by [`Command::executes`]. Asked whenever the server builds its command tree, as the reference loader's `Commands` does: when a world opens (a dedicated server, a LAN host, single player's server thread), before its functions load, so a function line may name your command; on each `/reload` and data pack change, so a command you stop pushing is refused by the next functions loaded; and after a mod calls `host.commands().refresh_commands()`. Every player's chat box completes them as vanilla's, within their level. A usage under a root vanilla owns merges into it, as `RegisterCommandsEvent` registers into vanilla's `CommandDispatcher` (Brigadier's `CommandNode.addChild`): vanilla's usages and permissions stay, the mod's children are added beside them, and an executor at a vanilla node replaces vanilla's (see [`Command`]). A lower-level child opens traversal through a prefix without changing that prefix's own execution permission. When accepted usages execute at the same node (including optional prefixes), each later accepted registration overwrites that node's executor (matching Brigadier's `CommandNode.addChild`, which sets `child.command = node.getCommand()`) together with Sunrise's paired execution permission level for that node. Only that node's executor runs, attributed to its mod; if the owner is disabled, execution is refused rather than handed to another mod. Clients get the command tree, not executors. An argument's kind is one of `word`, `string` (a word or a quoted phrase), `text`, `integer`, `integer(min,max)`, `long`, `long(min,max)`, `number`, `boolean`, `player`, `item`, `block_pos`, `vec3` and `vec2`, or a command argument type a mod registered (`Registrar::register_command_argument`), named by its namespaced id.
 */
@SideAnnotation(Side.SERVER)
public interface RegisterCommands {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerCommands(java.util.List<java.lang.Object> commands, CallbackInfo ci);
}