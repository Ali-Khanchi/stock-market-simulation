package nl.rug.aoop.networking.clienttest;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.client.Client;
import nl.rug.aoop.networking.util.MessageHandler;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.time.Duration;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Slf4j
class UnitClientTest {

    MessageHandler messageHandler;
    InetSocketAddress serverAddress;
    Socket sock;
    Client client;

    @BeforeEach
    void setUpClient() {
        serverAddress = new InetSocketAddress("localhost", 4587);
        messageHandler = message -> log.info("Handling...");
        sock = mock(Socket.class);
        try {
            when(sock.getInputStream()).thenReturn(new InputStream() {
                @Override public int read() {return 0;}
            });
            when(sock.getOutputStream()).thenReturn(new OutputStream() {
                @Override public void write(int b) {}
            });
            when(sock.isConnected()).thenReturn(true);
            client = new Client(serverAddress, messageHandler, sock);
        } catch (IOException e) {
            fail();
        }

    }

    @Test
    void testClientConstructor() {
        assertFalse(client.isRunning());
        assertTrue(client.isConnected());
        assertNotNull(client.getSocket());
        assertNotNull(client.getIn());
        assertNotNull(client.getOut());
        assertEquals(messageHandler, client.getMessageHandler());
        assertEquals(serverAddress, client.getServerAddress());
        client.terminate();
        assertFalse(client.isRunning());
        assertFalse(client.isConnected());
    }

    @Test
    void testClientRun() {
        Client runningClient = null;
        when(sock.isConnected()).thenReturn(true);
        try {
            runningClient = new Client(serverAddress, messageHandler, sock);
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
        runningClient.terminate();

        assertFalse(runningClient.isRunning());
        assertFalse(runningClient.isConnected());
    }

    @AfterEach
    void testClientTermination() {
        client.terminate();
    }
}
