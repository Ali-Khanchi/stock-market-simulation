package nl.rug.aoop.application.stockapp;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.application.handling.OrderAcceptor;
import nl.rug.aoop.messagequeue.consumer.MQConsumer;
import nl.rug.aoop.messagequeue.consumer.SimpleConsumer;
import nl.rug.aoop.messagequeue.message.NetworkMessage;
import nl.rug.aoop.order.loading.StockExchangeMap;
import nl.rug.aoop.application.stockcommands.OrderCommandHandlerFactory;
import nl.rug.aoop.command.util.CommandHandler;
import nl.rug.aoop.messagequeue.handling.MessageMaker;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.messagecommands.MessageQueueCommandFactory;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;
import nl.rug.aoop.messagequeue.messagequeues.PriorityBlockingMessageQueue;
import nl.rug.aoop.networking.server.Server;
import nl.rug.aoop.order.limitorder.LimitOrder;
import nl.rug.aoop.order.loading.Trader;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Main class for stock app.
 */
@Slf4j
public class StockExchange extends Server {
    @Getter
    private final StockExchangeMap stockExchangeMap;
    private OrderAcceptor orderAcceptor;
    private final MQConsumer consumer;
    @Getter
    private final List<LimitOrder> bids;
    @Getter
    private final List<LimitOrder> asks;
    private final Map<Integer, TraderBotHandler> botHandlerMap;
    private final ScheduledExecutorService exe;
    private Boolean isStarted;

    /**
     * Constructor for the stock exchange.
     * @param stockExchangeMap map of the stock exchange containing stock and trader information.
     * @throws IOException if the server could not be created.
     */
    public StockExchange(StockExchangeMap stockExchangeMap) throws IOException {
        super(getStockExchangePort(), null);
        //TODO: Check if this is the correct way to create the message queue
        MessageQueue mq = new PriorityBlockingMessageQueue();
        CommandHandler orderCommandHandler = new OrderCommandHandlerFactory(this).createOrderCommandHandler();
        CommandHandler messageCommandHandler = new MessageQueueCommandFactory(mq).createCommandHandler();
        this.orderAcceptor = new OrderAcceptor(orderCommandHandler);
        messageHandler = new MessageMaker(messageCommandHandler);
        this.consumer = new SimpleConsumer(mq);
        this.stockExchangeMap = stockExchangeMap;
        botHandlerMap = new HashMap<>();
        this.bids = new ArrayList<>();
        this.asks = new ArrayList<>();
        exe = Executors.newScheduledThreadPool(1);
        isStarted = false;
    }

    @Override
    public void run() {
        log.info("Running server");
        exe.scheduleAtFixedRate(this::updateTraders, 1000, 1000, TimeUnit.MILLISECONDS);
        running = true;
        while(running) {
            try {
                Socket socket = serverSocket.accept();
                log.info("New connection from client");
                TraderBotHandler traderBotHandler = new TraderBotHandler(socket, id, messageHandler);
                clientHandlers.add(traderBotHandler);
                botHandlerMap.put(traderBotHandler.getTraderIx(), traderBotHandler);
                executorService.submit(traderBotHandler);
                id++;
            } catch (IOException e) {
                log.error("Error accepting client: " + e.getMessage());
            }
        }
    }

    /**
     * starts the stock exchange and server.
     */
    public void startStockExchange() {
        log.info("Starting server + message queue");
        executorService.submit(this);
        log.info("Server started at port " + super.getPort());
        exe.scheduleAtFixedRate(this::fetchTask, 1000, 10, TimeUnit.MILLISECONDS);
        isStarted = true;
    }

    /**
     * fetches a message from the message queue.
     */
    public void fetchTask() {
        Message message = consumer.poll();
        if(message != null) {
            orderAcceptor.handleOrder(message.getHeader(), message.getBody());
        }
    }

    /**
     * returns status of the stock exchange.
     * @return true if the stock exchange is started, false otherwise.
     */
    public boolean isStarted() {
        return isStarted;
    }

    /**
     * updates the trader with stock information.
     */
    public void updateTraders() {
        String stocksInfo = stockExchangeMap.stocksToJSON();
        for (Map.Entry<Integer, TraderBotHandler> entry : botHandlerMap.entrySet()) {
            Trader trader = (Trader) stockExchangeMap.getTraderByIndex(entry.getKey());
            try {
                entry.getValue().sendMessage(new NetworkMessage("traderUpdate", trader.toJSON()).toJSON());
                entry.getValue().sendMessage(new NetworkMessage("stocksUpdate", stocksInfo).toJSON());
            } catch (IOException e) {
                log.error("Error sending trader to bot: " + e.getMessage());
            }
        }
    }

    /**
     * adds a bid to the bids list.
     * @param order order to add.
     */
    public void addBid(LimitOrder order) {
        bids.add(order);

    }

    /**
     * adds an ask to the asks list.
     * @param order order to add.
     */
    public void addAsk(LimitOrder order) {
        asks.add(order);
    }

    /**
     * refresh the lists of bids and asks by resorting and removing completed orders.
     */
    public void refreshOrderLists() {
        //Sorting so that the highest bid and lowest ask are at the top of the list each time.
        bids.sort((o1, o2) -> (int) (o2.getPrice() - o1.getPrice()));
        asks.sort((o1, o2) -> (int) (o1.getPrice() - o2.getPrice()));
        //remove all asks that have a quantity of 0
        asks.removeIf(limitOrder -> limitOrder.getSharesAmount() == 0);
        bids.removeIf(limitOrder -> limitOrder.getSharesAmount() == 0);
    }

    /**
     * gets port to connect to in the environment variables.
     * @return port to connect to.
     */
    public static int getStockExchangePort() {
        try {
            return Integer.parseInt(System.getenv("STOCK_EXCHANGE_PORT"));
        } catch (NullPointerException | NumberFormatException e) {
            log.error("Failed to fetch server port from environment variables" +
                    "returning default port 6372 " + e.getMessage());
            return 6372;
        }
    }
}
