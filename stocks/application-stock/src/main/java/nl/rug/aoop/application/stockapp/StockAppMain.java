package nl.rug.aoop.application.stockapp;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.initialization.AbstractViewFactory;
import nl.rug.aoop.initialization.SimpleViewFactory;
import nl.rug.aoop.initialization.WebViewFactory;
import nl.rug.aoop.order.loading.StockExchangeMap;

import java.io.IOException;

/**
 * Main class for the stock application.
 */

@Slf4j
public class StockAppMain {

    /**
     * Starts the stock application.
     * @param args command line arguments.
     */

    public static void main(String[] args) {
        try {
            StockExchangeMap map = new StockExchangeMap(true);
            AbstractViewFactory view = new WebViewFactory();
            view.createView(map);
            StockExchange exchange = new StockExchange(map);
            exchange.startStockExchange();

        } catch (IOException e) {
            log.error("Failed to start stock exchange");
        }
    }
}
