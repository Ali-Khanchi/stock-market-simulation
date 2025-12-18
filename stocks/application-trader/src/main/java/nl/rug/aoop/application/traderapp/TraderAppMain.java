package nl.rug.aoop.application.traderapp;

import lombok.extern.slf4j.Slf4j;

/**
 * Main class for the trader app.
 */
@Slf4j
public class TraderAppMain {
    /**
     * Main method starts bot manager which initialises bots.
     * @param args command line arguments.
     */
    public static void main(String[] args) {
        int numberOfBots = 11;
        TraderBotManager botManager = new TraderBotManager(numberOfBots);
        log.info("Starting trader app");
        botManager.startBots();
    }
}
