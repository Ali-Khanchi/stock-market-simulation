package orderStrategieTester;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import nl.rug.aoop.application.orderstrategies.RandomLimitOrderGenerator;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.order.loading.Stock;
import nl.rug.aoop.order.loading.Trader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class RandomLimitOrderGeneratorTest {

    private RandomLimitOrderGenerator orderGenerator;
    private Trader trader;
    private Map<String, Stock> stocksMap;
    @BeforeEach
    public void setUp() {

        trader = mock(Trader.class);
        when(trader.getFunds()).thenReturn(1000.0);
        when(trader.getOwnedStocks()).thenReturn(new ArrayList<>(Arrays.asList("AAPL", "GOOG")));

        Stock stock1 = mock(Stock.class);
        when(stock1.getPrice()).thenReturn(157.2);

        Stock stock2 = mock(Stock.class);
        when(stock1.getPrice()).thenReturn(137.1);


        stocksMap = mock(HashMap.class);
        when(stocksMap.get("AAPL")).thenReturn(stock1);
        when(stocksMap.get("GOOG")).thenReturn(stock2);


        orderGenerator = new RandomLimitOrderGenerator(trader, stocksMap);
    }

    @Disabled
    public void testGenerateOrder() {
        assertNotNull(orderGenerator.generateOrder());
    }

    @Disabled
    public void testRandomBuyOrder() {
        Message buyOrder = orderGenerator.randomBuyOrder();
        assertNotNull(buyOrder);
    }

    @Disabled
    public void testRandomSellOrder() {
        trader.addStocks("AAPL", 10);
        Message sellOrder = orderGenerator.randomSellOrder();
        assertNotNull(sellOrder);
    }

}