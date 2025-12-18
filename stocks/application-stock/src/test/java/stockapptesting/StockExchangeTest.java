//package stockapptesting;
//
//import nl.rug.aoop.application.stockapp.StockExchange;
//import nl.rug.aoop.messagequeue.message.Message;
//import nl.rug.aoop.messagequeue.messagequeues.PriorityBlockingMessageQueue;
//import nl.rug.aoop.order.loading.StockExchangeMap;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.io.IOException;
//import java.util.concurrent.ScheduledExecutorService;
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//public class StockExchangeTest {
//
//    private StockExchange stockExchange;
//
//    @BeforeEach
//    void setUp() throws IOException {
//        StockExchangeMap stockExchangeMap = mock(StockExchangeMap.class);
//        stockExchange = new StockExchange(stockExchangeMap);
//    }
//
//    @AfterEach
//    void tearDown() throws IOException {
//        stockExchange.terminate();
//    }
//
//    @Test
//    void testStartStockExchange() {
//        assertFalse(stockExchange.isStarted());
//        stockExchange.startStockExchange();
//        assertTrue(stockExchange.isStarted());
//    }
//
//    @Test
//    void testGetPort() {
//        assertNotNull(stockExchange.getPort());
//    }
//
//    @Test
//    void testGetStockExchangeMap() {
//        assertNotNull(stockExchange.getStockExchangeMap());
//    }
//}
