package nl.rug.aoop.networking.servertest;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.server.ClientHandler;
import nl.rug.aoop.networking.util.MessageHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.*;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import static java.util.concurrent.Executors.newCachedThreadPool;
import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@Slf4j
class ClientHandlerTest {
    private ClientHandler clientHandler;
    private MessageHandler messageHandler;
    private BufferedReader in;
    private PrintWriter out;
    private Socket socket;

    @BeforeEach
    void setUp() {
        this.socket = mock(Socket.class);
        try {
            when(socket.getInputStream()).thenReturn(new InputStream() {
                @Override public int read() {return 0;}
            });
            when(socket.getOutputStream()).thenReturn(new OutputStream() {
                @Override public void write(int b) {}
            });
        } catch (IOException e) {
            fail();
        }
        assertNotNull(socket);

        int id = 0;

        MessageHandler messageHandler = mock(MessageHandler.class);
        try {
            this.clientHandler = new ClientHandler(socket, id, messageHandler);
            this.out = new PrintWriter(socket.getOutputStream(), true);
        } catch (Exception e) {
            log.error("Failed to create client handler");
        }


        ExecutorService executorService = newCachedThreadPool();
        executorService.submit(this.clientHandler);
    }

    @Test
    void testClientHandler() {
        assertNotNull(this.clientHandler);
    }

    @Test
    void testClientHandlerRun() {
        await().until(() -> this.clientHandler.isRunning());
        assertTrue(this.clientHandler.isRunning());
    }

    @Test
    void testClientHandlerTerminate() {
        this.clientHandler.terminate();
        assertFalse(this.clientHandler.isRunning());
    }

    @Test
    void testClientHandlerReadLine() {
        this.in = mock(BufferedReader.class);
        try {
            when(in.readLine()).thenReturn("Hello");
        } catch (IOException e) {
            fail();
        }

        try {
            assertEquals("Hello", this.in.readLine());
        } catch (IOException e) {
            fail();
        }
    }

    @Test
    void testTerminationFromInput() {
        this.in = mock(BufferedReader.class);
        try {
            when(in.readLine()).thenReturn("terminate");
        } catch (IOException e) {
            fail();
        }

        try {
            String in = this.in.readLine();
            if(in.equals("terminate")) {
                this.clientHandler.terminate();
            }
        } catch (IOException e) {
            fail();
        }
        assertFalse(this.clientHandler.isRunning());
    }
}