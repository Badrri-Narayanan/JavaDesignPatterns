package designpatterns.structural.facade;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class OrderFacadeTest {

    private Inventory inventory;
    private OrderFacade facade;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        inventory.addProduct("PEN", 20, 5);
        facade = new OrderFacade(inventory, new PaymentGateway(), new ShippingService());
    }

    private OrderResult order(int quantity, String card) {
        OrderResult[] result = new OrderResult[1];
        StdOut.capture(() -> result[0] = facade.placeOrder("PEN", quantity, card, "Chennai"));
        return result[0];
    }

    @Test
    void successfulOrderReservesStockAndShips() {
        OrderResult result = order(2, "4111111111111111");

        assertTrue(result.successful());
        assertEquals("Order placed, tracking TRK-1001", result.message());
        assertEquals(3, inventory.stockOf("PEN"));
    }

    @Test
    void declinedPaymentReleasesTheReservedStock() {
        OrderResult result = order(2, "4111111111110000");

        assertFalse(result.successful());
        assertEquals("Payment declined", result.message());
        assertEquals(5, inventory.stockOf("PEN"));
    }

    @Test
    void insufficientStockFailsWithoutCharging() {
        String output = StdOut.capture(() -> facade.placeOrder("PEN", 9, "4111111111111111", "Chennai"));

        assertEquals("", output);
        assertEquals(5, inventory.stockOf("PEN"));
    }
}
