package nl.rug.aoop.messagequeue.handlingtests;

import nl.rug.aoop.command.util.CommandHandler;
import nl.rug.aoop.messagequeue.handling.MessageMaker;
import nl.rug.aoop.messagequeue.message.NetworkMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class MessageMakerTest {

    private CommandHandler commandHandler;
    private MessageMaker messageMaker;
    private NetworkMessage networkMessage;

    @BeforeEach
    void setUp() {
        commandHandler = mock(CommandHandler.class);
        messageMaker = new MessageMaker(commandHandler);
        networkMessage = new NetworkMessage("header", "body");
    }

    @Test
    void testMessageMakerConstructor() {
        assertEquals(commandHandler, messageMaker.getCommandHandler());
    }

    @Test
    void handleMessage() {
        String message = networkMessage.toJSON();
        messageMaker.handleMessage(message);
        verify(commandHandler, times(1)).executeAction(any(), any());
    }

    @Test
    void handleMessageWithEmptyString() {
        messageMaker.handleMessage("");
        verify(commandHandler, times(0)).executeAction(any(), any());
    }

    @Test
    void handleMessageWithInvalidJSON() {
        messageMaker.handleMessage("invalid json");
        verify(commandHandler, times(0)).executeAction(any(), any());
    }
}