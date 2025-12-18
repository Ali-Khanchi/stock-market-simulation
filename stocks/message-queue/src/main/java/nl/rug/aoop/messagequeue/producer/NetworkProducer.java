package nl.rug.aoop.messagequeue.producer;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.message.NetworkMessage;
import nl.rug.aoop.networking.client.Client;

import java.io.IOException;

/**
 * Implementation of a producer.
 */

@Slf4j
public class NetworkProducer implements MQProducer {

    private final Client client;

    /**
     * Creates a producer that produces messages to a message queue.
     * @param client client to send messages to.
     */

    public NetworkProducer(Client client) {
        this.client = client;
    }

    /**
     * Puts a message in the message queue.
     * @param message message to put in the message queue.
     */

    @Override
    public void put(Message message) {
        NetworkMessage netMsg = message.createPutMessage();
        String json = netMsg.toJSON();
        try {
            client.sendMessage(json);
        } catch (IOException e) {
            log.info("Ran into IO exception.");
        }
    }
}
