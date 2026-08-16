package ovh.fedox.sparky;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;
import ovh.fedox.sparky.command.GreetCommand;
import ovh.fedox.sparky.command.TimeCheckCommand;

public class SparkyApplication extends JavaPlugin {

    // A simple cache to hold the message, instead of reading it everytime from the config again :p
    public String greetMessage;

    /**
     * {@inheritDoc}
     */
    @Override
    public void onEnable() {
        getLogger().info("Starting plugin...");
        saveDefaultConfig();
        registerCommands();

        this.greetMessage = getConfig().getString("greet-message");
    }

    /**
     * This method will register all brigadier commands
     */
    public void registerCommands() {
        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            var commands = event.registrar();
            commands.register(new GreetCommand(this).create());
            commands.register(new TimeCheckCommand().create());
        });
    }
}
