package nl.rug.aoop.application.orderstrategies;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.order.limitorder.LimitOrder;
import nl.rug.aoop.order.loading.Stock;
import nl.rug.aoop.order.loading.Trader;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Random order strategy for the trader.
 */
@Slf4j
public class RandomLimitOrderGenerator implements OrderTradeStrategy {
    private Map<String, Stock> stocksMap;
    private Trader trader;
    private final Random rand;

    /**
     * Creates a new random order strategy.
     * @param trader trader to generate orders for.
     * @param stocksMap stocks information.
     */
    public RandomLimitOrderGenerator(Trader trader, Map<String, Stock> stocksMap) {
        this.trader = trader;
        this.stocksMap = stocksMap;
        rand = new Random();
    }

    @Override
    public Message generateOrder() {
        if (stocksMap == null || trader == null) {
            return null;
        }
        if (rand.nextBoolean()) {
            return randomBuyOrder();
        } else {
            return randomSellOrder();
        }
    }

    /**
     * random buy order to generate.
     * @return message wrapping buy order.
     */
    public Message randomBuyOrder() {
        if (trader.getFunds() == 0) {
            return null;
        }
        List<String> stocks = new ArrayList<>(stocksMap.keySet());
        String randStock = stocks.get(rand.nextInt(stocks.size()));
        double price = stocksMap.get(randStock).getPrice() + rand.nextDouble(2.1, 7.2);
        long shares = (long) (rand.nextDouble(0.01, 0.801)*trader.getFunds()/price) + 1;
        return new Message("buy", new LimitOrder(randStock, shares, price, trader.getId()).toJSON());

    }

    /**
     * random sell order to generate.
     * @return message wrapping sell order.
     */
    public Message randomSellOrder() {
        List<String> owned = trader.getOwnedStocks().stream().filter(s -> trader.getOwnedShares().get(s) > 0).toList();
        if (owned.size() == 0) {
            return null;
        }
        String randStock = owned.get(rand.nextInt(owned.size()));
        double price = stocksMap.get(randStock).getPrice() - rand.nextDouble(2.1, 7.2);
        long sharesOwned = trader.getOwnedShares().get(randStock);
        long shares = (long) (rand.nextDouble(0.01, 0.801)*sharesOwned) + 1;
        return new Message("sell", new LimitOrder(randStock, shares, price, trader.getId()).toJSON());
    }

    @Override
    public void updateTraderInfo(Trader trader) {
        this.trader = trader;
    }

    @Override
    public void updateStocksInfo(Map<String, Stock> stockMap) {
        this.stocksMap = stockMap;
    }
}
