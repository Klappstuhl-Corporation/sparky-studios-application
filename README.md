# Sparky Application

> This project is a simple task that i'm doing for a application at **Spark Studios**

## Commands

This plugin has **2 commands**:

- `/greet` - This command will greet the specified player, with the message from the config.
- `/timecheck` - This command will check the current server time (with timezone) and send it to the player.

### Note:

- This plugin is built with Brigadier commands, so there is no need to register the commands in the `plugin.yml` file,
  also the error handling is done automatically by Minecraft, so you don't need to worry about that.

## Build

Just run the following command to build the plugin:

```bash
./gradlew build
```