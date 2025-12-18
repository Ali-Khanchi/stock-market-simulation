package nl.rug.aoop.application.stockcommands;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.application.stockapp.StockExchange;
import nl.rug.aoop.command.util.Command;
import nl.rug.aoop.order.limitorder.LimitOrder;
import nl.rug.aoop.order.loading.Stock;
import nl.rug.aoop.order.loading.StockExchangeMap;
import nl.rug.aoop.order.loading.Trader;

import java.util.List;
import java.util.Map;

/**
 * Executed when buy order is processed.
 */
@Slf4j
public class BuyCommand implements Command {
    private final StockExchange stockExchange;

    /**
     * Constructor for buy command takes in stockexchange.
     * @param stockExchange stockexchange instance.
     */
    public BuyCommand(StockExchange stockExchange) {
        this.stockExchange = stockExchange;
    }

    @Override
    public void execute(Map<String, Object> params) {
        StockExchangeMap stockExchangeMap = stockExchange.getStockExchangeMap();
        LimitOrder order = LimitOrder.fromJSON((String) params.get("order"));
        Trader bTrader = stockExchangeMap.getTraderById(order.getTraderId());
        List<LimitOrder> asks = stockExchange.getAsks();
        Stock stock = stockExchangeMap.getStock(order.getStock());
        for (LimitOrder sellOrder : asks) {
            Trader saleOrderTrader = stockExchangeMap.getTraderById(sellOrder.getTraderId());
            if(sellOrder.getPrice() <= order.getPrice() && sellOrder.getStock().equals(order.getStock())) {
                LimitOrder limitingOrder = sellOrder.getSharesAmount() > order.getSharesAmount() ? order : sellOrder;
                bTrader.addLimitOrder(new LimitOrder(stock.getSymbol(), limitingOrder.getSharesAmount(),
                    sellOrder.getPrice(), sellOrder.getTraderId()));
                saleOrderTrader.addLimitOrder(new LimitOrder(stock.getSymbol(), limitingOrder.getSharesAmount(),
                    sellOrder.getPrice(), order.getTraderId()));
                bTrader.addStocks(stock.getSymbol(), limitingOrder.getSharesAmount());
                saleOrderTrader.sellStocks(stock.getSymbol(), limitingOrder.getSharesAmount());
                stock.setPrice(sellOrder.getPrice());
                sellOrder.partiallyResolve(limitingOrder.getSharesAmount());
                order.partiallyResolve(limitingOrder.getSharesAmount());
                if(order.getSharesAmount() == 0) {
                    break;
                }
            }
        }
        if(order.getSharesAmount() > 0) {
            stockExchange.addBid(order);
        }
        stockExchange.refreshOrderLists();
    }
}
