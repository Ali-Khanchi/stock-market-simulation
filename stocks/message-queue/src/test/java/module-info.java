module message.queue {
    opens nl.rug.aoop.messagequeue.handlingtests;
    requires networking;
    requires org.junit.jupiter.api;
    requires lombok;
    requires org.slf4j;
    requires messagequeue;
    requires command;
    requires com.google.gson;
    requires org.mockito;
    opens nl.rug.aoop.messagequeue.producertests to org.junit.platform.commons;
    opens nl.rug.aoop.messagequeue.consumertests to org.junit.platform.commons;
    opens nl.rug.aoop.messagequeue.messagequeuetests to org.junit.platform.commons;
    opens nl.rug.aoop.messagequeue.messagetests to org.junit.platform.commons;
}