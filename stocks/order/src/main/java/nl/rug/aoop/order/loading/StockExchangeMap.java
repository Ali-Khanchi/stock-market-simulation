package nl.rug.aoop.order.loading;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.model.StockDataModel;
import nl.rug.aoop.model.StockExchangeDataModel;
import nl.rug.aoop.model.TraderDataModel;
import nl.rug.aoop.util.YamlLoader;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Path;
import java.util.*;

/**
 * Implementation of a stock exchange.
 */

@Slf4j
public class StockExchangeMap implements StockExchangeDataModel {
    @Getter @Setter
    private volatile Map<String, Stock> stocks;
    @Getter @Setter
    private volatile List<Trader> traders;
    private final Map<String, Trader> traderMap;
    private static final Type STOCK_MAP_TYPE = new TypeToken<Map<String, Stock>>(){}.getType();
    private static final Gson GSON = new GsonBuilder()
            .registerTypeAdapter(STOCK_MAP_TYPE, new StringStockMapDeserializer())
            .create();
    @Getter
    private static final YamlLoader STOCKSLOADER = new YamlLoader(Path.of("data/stocks.yaml"));
    @Getter
    private static final YamlLoader TRADERSLOADER = new YamlLoader(Path.of("data/traders.yaml"));

    /**
     * Constructs a stock exchange.
     */

    public StockExchangeMap() {
        this(false);
    }

    /**
     * Constructs a stock exchange.
     * @param loadImmediately Whether the stock exchange should be loaded immediately.
     */

    public StockExchangeMap(boolean loadImmediately) {
        this.stocks = new LinkedHashMap<>();
        this.traders = new ArrayList<>();
        this.traderMap = new HashMap<>();
        if (loadImmediately) {
            load();
        }
    }

    /**
     * Loads the stock exchange from a yaml file.
     */

    public void load() {
        stocks = stocksMap();
        traders = tradersMap();
        if (traders != null) {
            traders.forEach(trader -> traderMap.put(trader.getId(), trader));
        }
    }

    private static Map<String, Stock> stocksMap() {
        try {
            return STOCKSLOADER.load(StockExchangeMap.class).getStocks();
        } catch (IOException e) {
            log.error("Error loading stocks: " + e.getMessage());
            return null;
        }
    }

    private static List<Trader> tradersMap() {
        try {
            return TRADERSLOADER.load(StockExchangeMap.class).getTraders();
        } catch (IOException e) {
            log.error("Error loading traders: " + e.getMessage());
            return null;
        }
    }

    /**
     * Retrieves a stock from the stock exchange by its index.
     *
     * @param index The index of the stock that should be accessed.
     * @return The stock at that index.
     */
    @Override
    public StockDataModel getStockByIndex(int index) {
        try {
            return new ArrayList<>(stocks.values()).get(index);
        } catch (NullPointerException e) {
            return null;
        }
    }

    /**
     * Retrieves the number of different stocks that can be traded on this stock exchange. Not to be confused with the
     * total number of shares.
     *
     * @return The total number of different stock symbols available at this stock exchange.
     */
    @Override
    public int getNumberOfStocks() {
        try {
            return stocks.values().size();
        } catch (NullPointerException e) {
            return 0;
        }
    }

    /**
     * Retrieves a trader from the stock exchange by its index.
     *
     * @param index The index of the trader that should be accessed.
     * @return The trader at that index.
     */

    @Override
    public TraderDataModel getTraderByIndex(int index) {
        try {
            return traders.get(index);
        } catch (NullPointerException e) {
            log.error("Trader at index " + index + " is null");
            return null;
        }
    }

    /**
     * Retrieves a trader from the stock exchange by its ID.
     * @param id The ID of the trader that should be accessed.
     * @return The trader with that ID.
     */

    public Trader getTraderById(String id) {
        return traderMap.get(id);
    }

    /**
     * Retrieves the total number of traders trading on this stock exchange.
     * @return The total number of traders trading on this stock exchange.
     */

    @Override
    public int getNumberOfTraders() {
        try {
            return traders.size();
        } catch (NullPointerException e) {
            return 0;
        }
    }

    /**
     * Retrieves a stock from the stock exchange by its symbol.
     * @param stock The symbol of the stock that should be accessed.
     * @return The stock with that symbol.
     */

    public Stock getStock(String stock) {
        for (Stock stock1 : stocks.values()) {
            if (stock1.getSymbol().equals(stock)) {
                return stock1;
            }
        }
        return null;
    }

    /**
     * Converts the stock exchange to a json string.
     * @return json string representing the stock exchange.
     */

    public String stocksToJSON() {
        return GSON.toJson(stocks);
    }

    /**
     * Converts a json string to a stock exchange.
     * @param json json string representing the stock exchange.
     * @return stock exchange represented by the json string.
     */

    public static Map<String, Stock> stocksFromJSON(String json) {
        return GSON.fromJson(json, STOCK_MAP_TYPE);
    }
}
