package nothing.its.real.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.network.Ashes1ashesModVariables;

import java.util.List;
import java.util.Locale;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class Ashes1ashesDebugCommands {
    private static final List<String> TIMER_NAMES = List.of(
            "spawn", "sounds", "night", "entities", "structures", "n_spawn", "glass"
    );

    private static final List<String> TRIGGER_NAMES = List.of(
            "spawn",
            "sounds",
            "sounds_invisible",
            "night",
            "jar",
            "balloon",
            "n_entity",
            "villager",
            "vila",
            "glass",
            "dark",
            "door",
            "structure",
            "structure_base",
            "structure_village",
            "spawn_block",
            "global_spawn",
            "global_sounds",
            "global_night",
            "global_entities",
            "global_structures",
            "global_n_spawn",
            "global_glass",
            "global_jar"
    );

    private static final SuggestionProvider<CommandSourceStack> TIMER_SUGGESTIONS =
            (ctx, builder) -> SharedSuggestionProvider.suggest(TIMER_NAMES, builder);

    private static final SuggestionProvider<CommandSourceStack> TRIGGER_SUGGESTIONS =
            (ctx, builder) -> SharedSuggestionProvider.suggest(TRIGGER_NAMES, builder);

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        dispatcher.register(
                Commands.literal("ashes1ashes")
                        .requires(source -> source.hasPermission(2))
                        .then(Commands.literal("debug")
                                .then(Commands.literal("timers")
                                        .executes(Ashes1ashesDebugCommands::showTimers)
                                        .then(Commands.literal("zero")
                                                .executes(Ashes1ashesDebugCommands::zeroTimers))
                                        .then(Commands.literal("set")
                                                .then(Commands.argument("timer", StringArgumentType.word())
                                                        .suggests(TIMER_SUGGESTIONS)
                                                        .then(Commands.argument("value", DoubleArgumentType.doubleArg(0))
                                                                .executes(Ashes1ashesDebugCommands::setTimer)))))
                                .then(Commands.literal("player")
                                        .executes(Ashes1ashesDebugCommands::showPlayerVars)))
                        .then(Commands.literal("trigger")
                                .then(Commands.literal("list")
                                        .executes(Ashes1ashesDebugCommands::listTriggers))
                                .then(Commands.literal("natural")
                                        .then(Commands.argument("event", StringArgumentType.word())
                                                .suggests(TRIGGER_SUGGESTIONS)
                                                .executes(Ashes1ashesDebugCommands::triggerNatural)))
                                .then(Commands.argument("event", StringArgumentType.word())
                                        .suggests(TRIGGER_SUGGESTIONS)
                                        .executes(Ashes1ashesDebugCommands::triggerForce)))
        );
    }

    private static int showTimers(CommandContext<CommandSourceStack> ctx) {
        LevelAccessor world = ctx.getSource().getLevel();
        Ashes1ashesModVariables.MapVariables vars = Ashes1ashesModVariables.MapVariables.get(world);
        ctx.getSource().sendSuccess(() -> Component.literal(
                "[ashes1ashes] Map timers (0 = ready to fire on next player tick):\n"
                        + "  spawn: " + vars.tiempoSpawn + "\n"
                        + "  sounds: " + vars.tiempoSonidos + "\n"
                        + "  night: " + vars.tiempoNoche + "\n"
                        + "  entities: " + vars.tiempoEntidades + "\n"
                        + "  structures: " + vars.tiempoEstructuras + "\n"
                        + "  n_spawn: " + vars.spawnNGlobal + "\n"
                        + "  glass: " + vars.tiempoRompeVidrios
        ), false);
        return 1;
    }

    private static int zeroTimers(CommandContext<CommandSourceStack> ctx) {
        LevelAccessor world = ctx.getSource().getLevel();
        Ashes1ashesModVariables.MapVariables vars = Ashes1ashesModVariables.MapVariables.get(world);
        vars.tiempoSpawn = 0;
        vars.tiempoSonidos = 0;
        vars.tiempoNoche = 0;
        vars.tiempoEntidades = 0;
        vars.tiempoEstructuras = 0;
        vars.spawnNGlobal = 0;
        vars.tiempoRompeVidrios = 0;
        vars.syncData(world);
        ctx.getSource().sendSuccess(() -> Component.literal("[ashes1ashes] All map timers set to 0."), true);
        return 1;
    }

    private static int setTimer(CommandContext<CommandSourceStack> ctx) {
        String name = StringArgumentType.getString(ctx, "timer").toLowerCase(Locale.ROOT);
        double value = DoubleArgumentType.getDouble(ctx, "value");
        LevelAccessor world = ctx.getSource().getLevel();
        Ashes1ashesModVariables.MapVariables vars = Ashes1ashesModVariables.MapVariables.get(world);

        if (!applyTimerValue(vars, name, value)) {
            ctx.getSource().sendFailure(Component.literal(
                    "Unknown timer '" + name + "'. Valid: " + String.join(", ", TIMER_NAMES)
            ));
            return 0;
        }

        vars.syncData(world);
        ctx.getSource().sendSuccess(() -> Component.literal(
                "[ashes1ashes] Timer '" + name + "' set to " + value + "."
        ), true);
        return 1;
    }

    private static boolean applyTimerValue(Ashes1ashesModVariables.MapVariables vars, String name, double value) {
        return switch (name) {
            case "spawn" -> {
                vars.tiempoSpawn = value;
                yield true;
            }
            case "sounds" -> {
                vars.tiempoSonidos = value;
                yield true;
            }
            case "night" -> {
                vars.tiempoNoche = value;
                yield true;
            }
            case "entities" -> {
                vars.tiempoEntidades = value;
                yield true;
            }
            case "structures" -> {
                vars.tiempoEstructuras = value;
                yield true;
            }
            case "n_spawn" -> {
                vars.spawnNGlobal = value;
                yield true;
            }
            case "glass" -> {
                vars.tiempoRompeVidrios = value;
                yield true;
            }
            default -> false;
        };
    }

    private static int showPlayerVars(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            ctx.getSource().sendFailure(Component.literal("Must be run by a player."));
            return 0;
        }
        Ashes1ashesModVariables.PlayerVariables vars = Ashes1ashesModVariables.getPlayerVariables(player);
        ctx.getSource().sendSuccess(() -> Component.literal(
                "[ashes1ashes] Player variables for " + player.getGameProfile().getName() + ":\n"
                        + "  PlayerEntra: " + vars.PlayerEntra + "\n"
                        + "  PlayerEntraBloque: " + vars.PlayerEntraBloque + "\n"
                        + "  playerPosicion: ("
                        + vars.playerPosicionX + ", "
                        + vars.playerPosicionY + ", "
                        + vars.playerPosicionZ + ")"
        ), false);
        return 1;
    }

    private static int listTriggers(CommandContext<CommandSourceStack> ctx) {
        ctx.getSource().sendSuccess(() -> Component.literal(
                "[ashes1ashes] Triggers:\n  "
                        + String.join(", ", TRIGGER_NAMES)
                        + "\n/ashes1ashes trigger <name> — guaranteed effect"
                        + "\n/ashes1ashes trigger natural <name> — original procedure (may silently fail)"
        ), false);
        return 1;
    }

    private static int triggerForce(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            ctx.getSource().sendFailure(Component.literal("Must be run by a player."));
            return 0;
        }

        String event = StringArgumentType.getString(ctx, "event").toLowerCase(Locale.ROOT);
        String result = Ashes1ashesDebugForce.force(event, player);
        if (result == null) {
            ctx.getSource().sendFailure(Component.literal(
                    "Unknown trigger '" + event + "'. Use /ashes1ashes trigger list"
            ));
            return 0;
        }

        String message = result;
        ctx.getSource().sendSuccess(() -> Component.literal("[ashes1ashes] " + message), true);
        return 1;
    }

    private static int triggerNatural(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            ctx.getSource().sendFailure(Component.literal("Must be run by a player."));
            return 0;
        }

        String event = StringArgumentType.getString(ctx, "event").toLowerCase(Locale.ROOT);
        String result = Ashes1ashesDebugForce.natural(event, player);
        if (result == null) {
            ctx.getSource().sendFailure(Component.literal(
                    "Unknown trigger '" + event + "'. Use /ashes1ashes trigger list"
            ));
            return 0;
        }

        String message = result;
        ctx.getSource().sendSuccess(() -> Component.literal("[ashes1ashes] " + message), true);
        return 1;
    }
}
