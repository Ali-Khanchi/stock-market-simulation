package nl.rug.aoop.order.util;

/**
 * Interface for handling orders.
 */

public interface OrderHandler {

    /**
     * Handles an order.
     *
     * @param command   The command that was sent.
     * @param orderJSON The order that was sent.
     * @return return handled order.
     */

    String handleOrder(String command, String orderJSON);
}
