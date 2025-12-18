module application {
    requires static lombok;
    requires command;
    requires messagequeue;
    requires networking;
    requires stock.market.ui;
    requires com.google.gson;
    requires org.slf4j;
    requires order;
    requires org.mockito;
    opens nl.rug.aoop.application.stockapp to com.google.gson;
}
