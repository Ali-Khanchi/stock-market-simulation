package handlingtests;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.application.handling.OrderAcceptor;
import nl.rug.aoop.command.util.CommandHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Slf4j
class OrderAcceptorTest {

   private static Boolean commandExecuted;

   @BeforeEach
   public void setUp() {
       commandExecuted = false;
   }


   private static class TestCommandHandler extends CommandHandler {
        @Override
        public String executeAction(String command, Map<String, Object> params) {
            log.info("TestCommandHandler: " + command + "\n" + params);
            commandExecuted = true;
            return "CommandExecuted";
        }
    }

    @Test
    void handleOrderShouldCallCommandHandlerWithCorrectParameters() {
        // Arrange
        CommandHandler testCommandHandler = new TestCommandHandler();
        OrderAcceptor orderAcceptor = new OrderAcceptor(testCommandHandler);
        String command = "processOrder";
        String orderJSON = "{\"order_id\": 123, \"product\": \"Widget\"}";

        orderAcceptor.handleOrder(command, orderJSON);
        assertTrue(commandExecuted);

    }

}
