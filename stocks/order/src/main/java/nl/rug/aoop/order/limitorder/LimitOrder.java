package nl.rug.aoop.order.limitorder;

import lombok.Getter;
import com.google.gson.Gson;

/**
 * Implementation of a limit order.
 */

@Getter
public class LimitOrder {

    /**
     * The stock that is being traded.
     */
    protected final String stock;
    /**
     * The amount of shares that are being traded.
     */
    protected long sharesAmount;
    /**
     * The price of the shares.
     */
    protected final double price;
    /**
     * The ID of the trader that placed the order.
     */
    protected final String traderId;
    /**
     * The Gson object used to convert the message to json.
     */
    protected static final Gson GSON = new Gson();

    /**
     * Constructs a limit order.
     * @param stock The stock that is being traded.
     * @param sharesAmount The amount of shares that are being traded.
     * @param price The price of the shares.
     * @param traderId The ID of the trader that placed the order.
     */

    public LimitOrder(String stock, long sharesAmount, double price, String traderId) {
        this.stock = stock;
        this.sharesAmount = sharesAmount;
        this.price = price;
        this.traderId = traderId;
    }

    /**
     * Resolves the order.
     * @param Amount the amount of shares to resolve.
     */

    public void partiallyResolve(Long Amount) {
        sharesAmount -= Amount;
    }

    public boolean isResolved() {
        return sharesAmount==0;
    }

    /**
     * convert a message to json string.
     * @return json string representing the message.
     */
    public String toJSON() {
        return GSON.toJson(this);
    }

    /**
     * convert a json string to a message.
     * @param json json string representing the message.
     * @return the message.
     */

    public static LimitOrder fromJSON(String json) {
        return GSON.fromJson(json, LimitOrder.class);
    }
}
