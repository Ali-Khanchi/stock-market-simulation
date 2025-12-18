package nl.rug.aoop.order.loading;

import lombok.Getter;
import lombok.Setter;
import nl.rug.aoop.model.StockDataModel;

/**
 * Implementation of a stock.
 */

@Getter @Setter
public class Stock implements StockDataModel {

    private String symbol;
    private String name;
    private Long sharesOutstanding;
    private Double initialPrice;

    /**
     * Retrieves the symbol of a stock. Usually a 3-letter string of all upper-case letters.
     *
     * @return The symbol of the stock.
     */
    @Override
    public String getSymbol() {
        return symbol;
    }

    /**
     * Retrieves the name of the company associated with the stock.
     *
     * @return Name of the company.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Retrieves the number of shares available for trading.
     *
     * @return Total number of shares outstanding.
     */
    @Override
    public long getSharesOutstanding() {
        return sharesOutstanding;
    }

    /**
     * Retrieves the total market cap of the company. Calculated as sharesOutstanding * price
     *
     * @return Market cap of the company.
     */

    @Override
    public double getMarketCap() {
        return sharesOutstanding*initialPrice;
    }

    /**
     * Retrieves the price of a single share. Represents the latest price a share was traded at.
     *
     * @return The price of a single share.
     */
    @Override
    public double getPrice() {
        return initialPrice;
    }

    public void setPrice(double price) {
        this.initialPrice = price;
    }

    @Override
    public String toString() {
        return symbol + " " + name + " " + sharesOutstanding + " " + initialPrice;
    }
}
