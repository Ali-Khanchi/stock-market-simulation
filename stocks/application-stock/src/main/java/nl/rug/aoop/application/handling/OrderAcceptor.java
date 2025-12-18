package nl.rug.aoop.application.handling;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.util.CommandHandler;
import nl.rug.aoop.order.util.OrderHandler;
import java.util.Map;

/**
 * This class is responsible for handling orders.
 */

@Slf4j
public class OrderAcceptor implements OrderHandler {

    private CommandHandler commandHandler;

    /**
     * Constructor for the OrderAcceptor class.
     * @param commandHandler The command handler that will handle the orders.
     */

    public OrderAcceptor(CommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    /**
     * This method handles an order.
     *
     * @param command   The command that will be executed.
     * @param orderJSON The order that will be handled.
     * @return The handled order.
     */

    @Override
    public String handleOrder(String command, String orderJSON) {
        System.out.println("OrderAcceptor: " + command + "\n" + orderJSON);
        Map<String, Object> params;
        params = Map.of("order", orderJSON);
        commandHandler.executeAction(command, params);
        return command;
    }

    //For testing purposes
    public void setCommandHandler(CommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }
}
