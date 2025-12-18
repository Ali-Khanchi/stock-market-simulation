package nl.rug.aoop.application.orderstrategies;

import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.order.loading.Stock;
import nl.rug.aoop.order.loading.Trader;

import java.util.Map;

/**
 * Interface for the order strategies.
 */
public interface OrderTradeStrategy {
    /**
     * Generates an order for the trader to send.
     * @return message wrapping order.
     */
    Message generateOrder();

    /**
     * Updates the trader information in the order strategy.
     * @param trader new trader information.
     */
    void updateTraderInfo(Trader trader);

    /**
     * Updates the stocks information in the order strategy.
     * @param stockMap new stocks information.
     */
    void updateStocksInfo(Map<String, Stock> stockMap);
}
