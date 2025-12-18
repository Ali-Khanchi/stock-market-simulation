//package nl.rug.aoop.order.limitorder;
//
//import lombok.Getter;
//
//@Getter
//public class BuyOrder extends LimitOrder {
//
//    public BuyOrder(String stock, long sharesAmount, double price, int traderIndex) {
//        super(stock, sharesAmount, price, traderIndex);
//    }
//
//    /**
//     * convert json string to message.
//     *
//     * @param json json string to be converted.
//     * @return message converted from json string.
//     */
//
//
//    public static BuyOrder fromJSON(String json) {
//        return GSON.fromJson(json, BuyOrder.class);
//    }
//}
