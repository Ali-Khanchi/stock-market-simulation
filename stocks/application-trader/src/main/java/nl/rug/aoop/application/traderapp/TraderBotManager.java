package nl.rug.aoop.application.traderapp;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.application.orderstrategies.OrderTradeStrategy;
import nl.rug.aoop.application.orderstrategies.RandomLimitOrderGenerator;
import nl.rug.aoop.application.tradercommands.TraderCommandFactory;
import nl.rug.aoop.networking.util.MessageHandler;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Manager for the trader bots.
 */
@Slf4j
public class TraderBotManager {
    private final int numberOfBots;
    private final List<TraderBot> botList;
    private boolean botsStarted;

    /**
     * Creates a new manager for the trader bots.
     * @param numberOfBots bots to instantiate.
     */
    public TraderBotManager(int numberOfBots) {
        botsStarted = false;
        botList = new ArrayList<>(numberOfBots);
        this.numberOfBots = numberOfBots;
        initBotList();
    }

    /**
     * initialise list of bots.
     */
    private void initBotList() {
        for (int i = 0 ; i < numberOfBots ; i++) {
            try {
                OrderTradeStrategy orderTradeStrategy = new RandomLimitOrderGenerator(null, null);
                MessageHandler messageHandler = new MessageReturned(
                        new TraderCommandFactory(orderTradeStrategy).createCommandHandler());
                botList.add(new TraderBot(i, messageHandler, orderTradeStrategy));
            } catch (IOException e) {
                log.error(e.getMessage());
            }
        }
        botsStarted = true;
    }

    /**
     * Start all bots by connecting them to stock exchange.
     */
    public void startBots() {
        for (TraderBot bot : botList) {
            bot.connect();
        }
    }

    /**
     * stops all bots by disconnecting them from stock exchange.
     */
    public void stopBots() {
        for (TraderBot bot : botList) {
            bot.disconnect();
        }
        botsStarted = false;
    }
}
