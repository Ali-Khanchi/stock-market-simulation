package nl.rug.aoop.command.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CommandHandlerTest {

    private CommandHandler commandHandler;
    private Command command;
    private Integer testInt;

    @BeforeEach
    void setUp() {
        commandHandler = new CommandHandler();
        testInt = 0;
        this.command = params -> testInt=1;
    }

    @Test
    void testConstructor() {
        assertNotNull(commandHandler);
    }

    @Test
    void testCommandMap() {
        assertNotNull(commandHandler.getCommandMap());
    }

    @Test
    void registerCommand() {
        commandHandler.registerCommand("test", command);
        assertTrue(commandHandler.getCommandMap().containsKey("test"));
    }

    @Test
    void assertGetCommand() {
        commandHandler.registerCommand("test", command);
        assertTrue(commandHandler.getCommandMap().containsKey("test"));
        assertEquals(commandHandler.getCommandMap().get("test"), command);
    }

    @Test
    void executeAction() {
        commandHandler.registerCommand("test", command);
        String res = commandHandler.executeAction("test", null);
        assertEquals("Command executed", res);
    }


    @Test
    public void testForNonContainedKey() {
        commandHandler.registerCommand("test", command);
        String res = commandHandler.executeAction("test2", null);
        assertEquals("Command not found", res);
        assertEquals(0, testInt);
    }
}