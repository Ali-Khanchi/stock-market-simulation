module order {
    requires stock.market.ui;
    requires lombok;
    requires org.slf4j;
    requires com.google.gson;
    requires util;
    opens nl.rug.aoop.order.limitorder to com.google.gson;
    exports nl.rug.aoop.order.limitorder;
    exports nl.rug.aoop.order.util;
    opens nl.rug.aoop.order.loading to com.fasterxml.jackson.databind, com.google.gson;
    exports nl.rug.aoop.order.loading;
}
