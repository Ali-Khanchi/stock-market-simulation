package nl.rug.aoop.command.util;

import java.util.Map;

/**
 * Interface for commands.
 */
public interface Command {
    /**
     * Executes the command.
     * @param params The parameters for the command.
     */
    void execute(Map<String, Object> params);
}
