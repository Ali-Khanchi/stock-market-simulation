package nl.rug.aoop.application.stockcommands;

import nl.rug.aoop.application.stockapp.StockExchange;
import nl.rug.aoop.command.util.CommandHandler;

/**
 * Factory class for creating a CommandHandler for the order commands.
 */
public class OrderCommandHandlerFactory {
    private final StockExchange stockExchange;

    /**
     * Constructor for order command handler factory, forwards stockexchange.
     * @param stockExchange stockexchange to forward to the commands.
     */
    public OrderCommandHandlerFactory(StockExchange stockExchange) {
        this.stockExchange = stockExchange;
    }

    /**
     * creates the command handler.
     * @return command handler.
     */
    public CommandHandler createOrderCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("buy", new BuyCommand(stockExchange));
        commandHandler.registerCommand("sell", new SellCommand(stockExchange));
        return commandHandler;
    }
}
