package nl.rug.aoop.messagequeue.producertests;

import nl.rug.aoop.command.util.CommandHandler;
import nl.rug.aoop.messagequeue.handling.MessageMaker;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.messagecommands.MessageQueueCommandFactory;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;
import nl.rug.aoop.messagequeue.messagequeues.PriorityBlockingMessageQueue;
import nl.rug.aoop.messagequeue.producer.NetworkProducer;
import nl.rug.aoop.networking.client.Client;
import nl.rug.aoop.networking.server.Server;
import nl.rug.aoop.networking.util.MessageHandler;
import org.junit.jupiter.api.BeforeEach;

import nl.rug.aoop.messagequeue.producer.MQProducer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class NetworkProducerTest {

    private MQProducer producer;
    private Client client;
    private Server server;
    private MessageQueue mq;

    @BeforeEach
    void setUp() {
        ExecutorService executorService = Executors.newCachedThreadPool();

        mq = new PriorityBlockingMessageQueue();

        CommandHandler commandHandler = (new MessageQueueCommandFactory(mq)).createCommandHandler();
        MessageHandler messageHandler = new MessageMaker(commandHandler);

        try {
            server = new Server(4587, messageHandler);
            executorService.submit(server);
            new Thread(server).start();
            log.info("Server started at port " + server.getPort());
        } catch (IOException e) {
            log.error("Error creating server: " + e.getMessage());
        }

        try {
            client = new Client(new InetSocketAddress("localhost", 4587), null);
            new Thread(client).start();
            log.info("Client started");
            log.info("Client connected");
        } catch (IOException e) {
            log.error("Error creating client: " + Arrays.toString(e.getStackTrace()));
        }

        producer = new NetworkProducer(client);
    }


    @Disabled
    void testProducerSending() {
        Message message = new Message("header", "body");

        producer.put(message);

        Message message1 = null;
        while (message1 == null) {
            message1 = mq.dequeue();
        }

        assertEquals(message1.getHeader(), message.getHeader());
        assertEquals(message1.getBody(), message.getBody());
        System.out.println(message1.getTimestamp());
        System.out.println(message.getTimestamp());
        assertTrue(message1.getTimestamp().isEqual(message.getTimestamp()));
        client.terminate();
        try {
            server.terminate();
        } catch (IOException ignored) {
        }
    }
}
