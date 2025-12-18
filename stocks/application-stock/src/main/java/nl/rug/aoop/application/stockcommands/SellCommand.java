package nl.rug.aoop.application.stockcommands;

import nl.rug.aoop.application.stockapp.StockExchange;
import nl.rug.aoop.command.util.Command;
import nl.rug.aoop.order.limitorder.LimitOrder;
import nl.rug.aoop.order.loading.Stock;
import nl.rug.aoop.order.loading.StockExchangeMap;
import nl.rug.aoop.order.loading.Trader;
import java.util.List;
import java.util.Map;

/**
 * sell command executed when sell order is processed.
 */
public class SellCommand implements Command {
    private final StockExchange stockExchange;

    /**
     * Constructor for sellcommand takes in stockexchange.
     * @param stockExchange stockexchange instance.
     */
    public SellCommand(StockExchange stockExchange) {
        this.stockExchange = stockExchange;
    }

    @Override
    public void execute(Map<String, Object> params) {
        StockExchangeMap stockExchangeMap = stockExchange.getStockExchangeMap();
        LimitOrder order = LimitOrder.fromJSON((String) params.get("order"));
        Trader sellOrderTrader = stockExchangeMap.getTraderById(order.getTraderId());
        List<LimitOrder> bids = stockExchange.getBids();
        Stock stock = stockExchangeMap.getStock(order.getStock());
        for (LimitOrder buyOrder: bids) {
            Trader buyOrderTrader = stockExchangeMap.getTraderById(buyOrder.getTraderId());
            if (buyOrder.getPrice() >= order.getPrice() && buyOrder.getStock().equals(order.getStock())) {
                LimitOrder limitingOrder = order.getSharesAmount() > buyOrder.getSharesAmount() ? buyOrder : order;
                buyOrderTrader.addLimitOrder(new LimitOrder(stock.getSymbol(), limitingOrder.getSharesAmount(),
                        buyOrder.getPrice(), buyOrder.getTraderId()));
                sellOrderTrader.addLimitOrder(new LimitOrder(stock.getSymbol(), limitingOrder.getSharesAmount(),
                        buyOrder.getPrice(), order.getTraderId()));
                sellOrderTrader.sellStocks(stock.getSymbol(), limitingOrder.getSharesAmount());
                buyOrderTrader.addStocks(stock.getSymbol(), limitingOrder.getSharesAmount());
                stock.setPrice(buyOrder.getPrice());
                order.partiallyResolve(limitingOrder.getSharesAmount());
                buyOrder.partiallyResolve(limitingOrder.getSharesAmount());
            }
            if (buyOrder.getSharesAmount() == 0) {
                break;
            }
        }
        if(order.getSharesAmount() > 0) {
            stockExchange.addAsk(order);
        }
        stockExchange.refreshOrderLists();
    }
}
