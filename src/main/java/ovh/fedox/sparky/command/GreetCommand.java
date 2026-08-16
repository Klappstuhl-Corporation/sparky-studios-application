package ovh.fedox.sparky.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver;
import org.bukkit.entity.Player;
import ovh.fedox.sparky.SparkyApplication;

public class GreetCommand {

    private final SparkyApplication sparkyApplication;

    /**
     * Creating an instance of GreetCommand with our main class
     *
     * @param sparkyApplication Our main class :)
     */
    public GreetCommand(SparkyApplication sparkyApplication) {
        this.sparkyApplication = sparkyApplication;
    }

    /**
     * Creates a instance of a {@link LiteralCommandNode} for the {@code greet} command.
     * This command will read the config value and send a message to the player specified in the command.
     *
     * @return a {@link LiteralCommandNode} with a required player dependency.
     */
    public LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("greet")
                .requires(source -> source.getSender() instanceof Player)
                .then(
                        Commands.argument("player", ArgumentTypes.player())
                                .executes(context -> {
                                    greet(context);
                                    return 1;
                                })
                ).build();
    }

    /**
     * This will be executed when the command is run, it will send a message to the player specified in the command.
     * The message will be read from the config file, and will replace the {player} placeholder with the name of the player that executed the command.
     *
     * @param context The {@link CommandContext} of the command, used to get the player that executed the command and the player that will receive the message.
     */
    public void greet(CommandContext<CommandSourceStack> context) {
        var greetMessage = sparkyApplication.greetMessage;

        var resolver = context.getArgument("player", PlayerSelectorArgumentResolver.class);

        var executer = (Player) context.getSource().getSender();

        try {
            if (greetMessage == null) {
                executer.sendRichMessage("<red>Greet message is not set in config!");
                return;
            }

            var target = resolver.resolve(context.getSource()).getFirst();
            target.sendRichMessage(greetMessage.replace("{player}", executer.getName()));
        } catch (Exception ex) {
            executer.sendRichMessage("<red>An error occured!");
        }
    }

}
