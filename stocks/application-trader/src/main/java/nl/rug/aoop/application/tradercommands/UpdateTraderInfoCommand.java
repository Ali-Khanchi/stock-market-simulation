package nl.rug.aoop.application.tradercommands;

import com.google.gson.JsonParseException;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.application.orderstrategies.OrderTradeStrategy;
import nl.rug.aoop.command.util.Command;
import nl.rug.aoop.order.loading.Trader;
import java.util.Map;

/**
 * Command for updating the trader information in order strategy.
 */
@Slf4j
public class UpdateTraderInfoCommand implements Command {
    private final OrderTradeStrategy orderTradeStrategy;

    /**
     * Creates a new command for updating the trader information in order strategy.
     * @param orderTradeStrategy order strategy to be manipulated.
     */
    public UpdateTraderInfoCommand(OrderTradeStrategy orderTradeStrategy) {
        this.orderTradeStrategy = orderTradeStrategy;
    }

    /**
     * Executes the command.
     *
     * @param params The parameters for the command.
     */
    @Override
    public void execute(Map<String, Object> params) {
        Trader trader = null;
        try {
            trader = Trader.fromJSON((String) params.get("body"));
        } catch (JsonParseException e) {
            log.error("Error deserializing trader JSON " + e.getMessage());
        }
        orderTradeStrategy.updateTraderInfo(trader);
    }
}
