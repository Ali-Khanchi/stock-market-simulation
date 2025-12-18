package nl.rug.aoop.application.tradercommands;

import nl.rug.aoop.application.orderstrategies.OrderTradeStrategy;
import nl.rug.aoop.command.util.Command;
import nl.rug.aoop.order.loading.Stock;
import nl.rug.aoop.order.loading.StockExchangeMap;

import java.util.Map;

/**
 * Command for updating the stocks information in order strategy.
 */
public class UpdateStocksCommand implements Command {
    private final OrderTradeStrategy orderTradeStrategy;

    /**
     * Creates a new command for updating the stocks information in order strategy.
     * @param orderTradeStrategy order strategy to be manipulated.
     */
    public UpdateStocksCommand(OrderTradeStrategy orderTradeStrategy) {
        this.orderTradeStrategy = orderTradeStrategy;
    }

    @Override
    public void execute(Map<String, Object> params) {
        Map<String, Stock> stocksMap = StockExchangeMap.stocksFromJSON((String) params.get("body"));
        orderTradeStrategy.updateStocksInfo(stocksMap);
    }
}
