module application.trader {
    requires static lombok;
    requires order;
    requires messagequeue;
    requires networking;
    requires command;
    requires org.slf4j;
    requires com.google.gson;
    requires awaitility;
}