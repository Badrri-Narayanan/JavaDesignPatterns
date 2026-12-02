package designpatterns.structural.facade;

public class OrderFacade {
	private final Inventory inventory;
	private final PaymentGateway payments;
	private final ShippingService shipping;

	public OrderFacade(Inventory inventory, PaymentGateway payments, ShippingService shipping) {
		this.inventory = inventory;
		this.payments = payments;
		this.shipping = shipping;
	}

	public OrderResult placeOrder(String sku, int quantity, String cardNumber, String address) {
		if(!inventory.isAvailable(sku, quantity))
			return new OrderResult(false, "Out of stock: " + sku);

		inventory.reserve(sku, quantity);
		int amount = inventory.priceOf(sku) * quantity;
		if(!payments.charge(cardNumber, amount)) {
			inventory.release(sku, quantity);
			return new OrderResult(false, "Payment declined");
		}

		String trackingId = shipping.schedule(sku, quantity, address);
		return new OrderResult(true, "Order placed, tracking " + trackingId);
	}
}
