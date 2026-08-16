package ovh.fedox.sparky.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.Player;

import java.time.Clock;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class TimeCheckCommand {

    /**
     * This will create the {@link LiteralCommandNode} for the timecheck command
     *
     * @return a {@link LiteralCommandNode} with a required player dependency.
     */
    public LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("timecheck")
                .requires(source -> source.getSender() instanceof Player)
                .executes(context -> {
                    timecheck(context);
                    return 1;
                }).build();
    }

    /**
     * This will be executed when the command is run, it will send the current server time to the player.
     * It automatically detects the time zone of the server (should be?)
     *
     * @param context The {@link CommandContext} of the command, used to get the player that executed the command.
     */
    public void timecheck(CommandContext<CommandSourceStack> context) {
        var executer = (Player) context.getSource().getSender();

        var clock = Clock.systemDefaultZone();
        var instant = clock.instant();

        var formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());
        executer.sendRichMessage("<green>Current server time: <white>" + formatter.format(instant));
    }

}
