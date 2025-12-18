package nl.rug.aoop.order.loading;

import com.google.gson.Gson;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.model.TraderDataModel;
import nl.rug.aoop.order.limitorder.LimitOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Implementation of a trader.
 */

@Slf4j
public class Trader implements TraderDataModel {
    private String id;
    private String name;
    private Double funds;
    @Getter @Setter
    private Shares stockPortfolio;
    private final ArrayList<LimitOrder> limitOrders = new ArrayList<>();
    private static final Gson GSON = new Gson();

    public Map<String, Long> getOwnedShares() {
        return stockPortfolio.ownedShares;
    }

    /**
     * adds funds to the trader.
     * @param v the amount of funds to add.
     */

    public void addFunds(double v) {
        funds += v;
    }

    /**
     * removes funds from the trader.
     * @param v the amount of funds to remove.
     */

    public void removeFunds(double v) {
        funds -= v;
    }

    /**
     * Allows a trader to buy stocks.
     * @param stock the stock to buy.
     * @param amount the amount of stocks to buy.
     */

    public void sellStocks(String stock, long amount) {
        //TODO: Finish up on actually selling stocks
        log.info(this.id +  " Selling " + amount + " stocks of " + stock);
        if(stockPortfolio.ownedShares.containsKey(stock)) {
            if(stockPortfolio.ownedShares.containsKey(stock)) {
                stockPortfolio.ownedShares.put(stock, stockPortfolio.ownedShares.get(stock) - amount);
            }
        } else {
            stockPortfolio.ownedShares.put(stock, -amount);
        }
    }

    /**
     * Retrieves the (unique) ID of the trader.
     *
     * @return The ID of the trader.
     */

    @Override
    public String getId() {
        return id;
    }

    /**
     * Retrieves the name of the trader.
     *
     * @return The name of the trader.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Retrieves the total amount of funds this trader has available for trading.
     *
     * @return The total number of funds.
     */
    @Override
    public double getFunds() {
        return funds;
    }

    /**
     * Retrieves a collection of stocks that the trader owns.
     *
     * @return A list of stock symbols that the trader owns.
     */

    @Override
    public List<String> getOwnedStocks() {
        try{
            return new ArrayList<>(stockPortfolio.ownedShares.keySet());
        } catch (NullPointerException e) {
            return null;
        }
    }

    /**
     * Retrieves the number of shares a trader has of a given stock.
     *
     * @param stockSymbol The symbol representing the stock.
     * @return The number of shares the trader has of a given stock.
     * If the trader has none, or the symbol does not exist, it returns 0.
     */
    @Override
    public int getNumberOfOwnedShares(String stockSymbol) {
        return getOwnedShares().get(stockSymbol).intValue();
    }

    /**
     * Adds stocks to a trader's portfolio.
     * @param stock the stock to add.
     * @param amount the amount of stocks to add.
     */

    public void addStocks(String stock, long amount) {
        log.info(this.id + " buying " + amount + " stocks of " + stock);
        if (this.getOwnedStocks().contains(stock)) {
            if(this.getOwnedStocks().contains(stock)) {
                stockPortfolio.ownedShares.put(stock, stockPortfolio.ownedShares.get(stock) + amount);
            }
        } else {
            stockPortfolio.ownedShares.put(stock, amount);
        }
    }

    /**
     * Adds a limit order to the trader.
     * @param limitOrder the limit order to add.
     */
    public void addLimitOrder(LimitOrder limitOrder) {
        limitOrders.add(limitOrder);
    }

    /**
     * Converts a trader to a json string.
     * @return json string representing the trader.
     */
    public String toJSON() {
        return GSON.toJson(this);
    }

    /**
     * Converts a json string to a trader.
     * @param json json string representing the trader.
     * @return the trader.
     */

    public static Trader fromJSON(String json) {
        return GSON.fromJson(json, Trader.class);
    }

    @Getter
    private static class Shares {
        @Setter
        private Map<String, Long> ownedShares = null;
    }
}
