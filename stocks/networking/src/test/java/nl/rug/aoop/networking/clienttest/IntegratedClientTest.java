package nl.rug.aoop.networking.clienttest;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.client.Client;
import nl.rug.aoop.networking.server.Server;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.*;

@Slf4j
public class IntegratedClientTest {

    InetSocketAddress serverAddress;

    Server server;

    @BeforeEach
    void setUpClient() {
        ExecutorService executorService = Executors.newCachedThreadPool();
        try {
            server = new Server(4587, null);
            executorService.submit(server);
            new Thread(server).start();
            log.info("Server started at port " + server.getPort());
        } catch (IOException e) {
            log.error("Error creating server: " + e.getMessage());
        }

        serverAddress = new InetSocketAddress("localhost", 4587);
    }

    @Disabled
    void testClientWithConnectedSocket() {
        Client connectedClient = null;
        try {
            connectedClient = new Client(serverAddress, null);
        } catch (IOException e) {
            fail();
        }

        assertNotNull(connectedClient);

        assertTrue(connectedClient.isConnected());
        assertFalse(connectedClient.isRunning());

        assertEquals(serverAddress, connectedClient.getServerAddress());
        assertNotNull(connectedClient.getSocket());
        assertNotNull(connectedClient.getIn());
        assertNotNull(connectedClient.getOut());
    }

    @Disabled
    void testClientRun() {

        Client runningClient = null;
        try {
            runningClient = new Client(serverAddress, null);
        } catch (IOException e) {
            fail();
        }

        new Thread(runningClient).start();

        await().atMost(Duration.ofSeconds(5)).until(runningClient::isRunning);

        assertTrue(runningClient.isRunning());
        assertTrue(runningClient.isConnected());

        try {
            runningClient.sendMessage("terminate");
        } catch (IOException e) {
            fail();
        }

        Client finalRunningClient = runningClient;
        await().atMost(Duration.ofSeconds(5)).until(() -> !finalRunningClient.isRunning());

        assertFalse(runningClient.isRunning());
        assertFalse(runningClient.isConnected());
    }
}
