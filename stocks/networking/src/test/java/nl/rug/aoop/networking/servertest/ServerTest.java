package nl.rug.aoop.networking.servertest;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.server.Server;
import nl.rug.aoop.networking.util.MessageHandler;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class ServerTest {

    private Server server;
    private ExecutorService executorService;

    @BeforeEach
    void setUp() {
        executorService = Executors.newCachedThreadPool();
        MessageHandler messageHandler = message -> log.info("Handling...");
        try {
            server = new Server(4587, messageHandler);
        } catch (IOException e) {
            log.error("Error creating server: " + e.getMessage());
            fail();
        }
    }

    @Disabled
    void testServerConstructor() {
        assertNotNull(server.getMessageHandler());
        assertNotNull(server.getServerSocket());
        assertFalse(server.isRunning());
    }

    @Disabled
    void run() {
        executorService.submit(server);
        new Thread(server).start();
        await().until(server::isRunning);
        assertTrue(server.isRunning());
        assertEquals(0, server.getId());

        try {
            server.terminate();
        } catch (IOException e) {
            fail();
        }
    }

    @AfterEach
    void testServerTermination() {
        try {
            server.terminate();
        } catch (IOException e) {
            fail();
        }
    }
}
