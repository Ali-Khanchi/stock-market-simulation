module messagequeue {
    requires static lombok;
    requires com.google.gson;
    requires networking;
    requires command;
    requires org.slf4j;
    opens nl.rug.aoop.messagequeue.message to com.google.gson;
    exports nl.rug.aoop.messagequeue.messagequeues;
    exports nl.rug.aoop.messagequeue.message;
    exports nl.rug.aoop.messagequeue.producer;
    exports nl.rug.aoop.messagequeue.consumer;
    exports nl.rug.aoop.messagequeue.handling;
    exports nl.rug.aoop.messagequeue.messagecommands;
}
