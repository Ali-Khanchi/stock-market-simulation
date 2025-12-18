package nl.rug.aoop.command.util;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import java.util.HashMap;
import java.util.Map;

/**
 * Class that handles commands.
 */

@Slf4j
@Getter
public class CommandHandler {
    private final Map<String, Command> commandMap;

    /**
     * Constructor for the command handler.
     */

    public CommandHandler() {
        this.commandMap = new HashMap<>();
    }

    /**
     * Registers a command.
     * @param commandName The name of the command.
     * @param command The command.
     */

    public void registerCommand(String commandName, Command command) {
        commandMap.put(commandName, command);
    }

    /**
     * Executes a command.
     * @param command The name of the command.
     * @param options The options for the command.
     * @return A string with the result of the command.
     */

    public String executeAction(String command, Map<String, Object> options) {
        if (commandMap.containsKey(command)) {
            commandMap.get(command).execute(options);
            return "Command executed";
        } else {
            return "Command not found";
        }
    }
}
