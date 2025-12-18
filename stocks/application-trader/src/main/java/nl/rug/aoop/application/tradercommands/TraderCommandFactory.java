package nl.rug.aoop.application.tradercommands;

import nl.rug.aoop.application.orderstrategies.OrderTradeStrategy;
import nl.rug.aoop.command.util.CommandHandler;

/**
 * Factory for creating commands for the trader application.
 */
public class TraderCommandFactory {
    private final OrderTradeStrategy orderTradeStrategy;

    /**
     * Creates a new factory for trader commands.
     * @param orderTradeStrategy order strategy to be manipulated.
     */
    public TraderCommandFactory(OrderTradeStrategy orderTradeStrategy) {
        this.orderTradeStrategy = orderTradeStrategy;
    }

    /**
     * Gets the instance of the factory.
     * @return The instance of the factory.
     */
    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("traderUpdate", new UpdateTraderInfoCommand(orderTradeStrategy));
        commandHandler.registerCommand("stocksUpdate", new UpdateStocksCommand(orderTradeStrategy));
        return commandHandler;
    }
}
