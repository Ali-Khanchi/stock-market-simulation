package nl.rug.aoop.application.traderapp;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.application.orderstrategies.OrderTradeStrategy;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.networking.client.Client;
import nl.rug.aoop.networking.util.MessageHandler;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import static org.awaitility.Awaitility.await;

/**
 * Trader bot that connects to the stock exchange.
 */
@Slf4j
public class TraderBot extends Client {
    private final int traderIx;
    private final OrderTradeStrategy orderTradeStrategy;
    private final int randomlySend;
    private final ScheduledExecutorService executor;

    /**
     * Creates a new trader bot.
     * @param traderIx trader index.
     * @param mH message handler.
     * @param oTS order trade strategy.
     * @throws IOException if the connection fails.
     */
    public TraderBot(int traderIx, MessageHandler mH, OrderTradeStrategy oTS) throws IOException {
        super(new InetSocketAddress(getStockExchangeHost(), getStockExchangePort()), mH);
        this.traderIx = traderIx;
        this.randomlySend = ThreadLocalRandom.current().nextInt(20, 50);
        this.executor = Executors.newScheduledThreadPool(1);
        this.orderTradeStrategy = oTS;
    }



    /**
     * connects to the stock exchange.
     */
    public void connect() {
        new Thread(this).start();
        executor.scheduleAtFixedRate(this::sendOrder, 500, randomlySend, TimeUnit.MILLISECONDS);
        try {
            await().atMost(Duration.ofSeconds(1)).until(this::isRunning);
            sendMessage(String.valueOf(traderIx));
        } catch (IOException e) {
            log.error(e.getMessage());
        }
    }

    /**
     * disconnects from the stock exchange.
     */
    public void disconnect() {
        executor.shutdown();
        terminate();
    }

    /**
     * sends an order to the stock exchange.
     */
    private void sendOrder() {
        try {
            Message message = orderTradeStrategy.generateOrder();
            if (message != null) {
                sendMessage(message.createPutMessage().toJSON());
            }
        } catch (IOException e) {
            log.error("Sending order failed " + e.getMessage());
        }
    }

    /**
     * gets the port of the stock exchange from the environment variable.
     * @return port of the stock exchange.
     */
    private static int getStockExchangePort() {
        try {
            return Integer.parseInt(System.getenv("STOCK_EXCHANGE_PORT"));
        } catch (NumberFormatException e) {
            log.error("STOCK_EXCHANGE_PORT environment variable not set");
            return 6372;
        }
    }

    private static String getStockExchangeHost() {
        try {
            return System.getenv("STOCK_EXCHANGE_HOST");
        } catch (NumberFormatException e) {
            log.error("STOCK_EXCHANGE_HOST environment variable not set");
            return "localhost";
        }
    }
}
