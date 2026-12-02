package designpatterns.structural.facade;

public final class FacadeDemo {

	private FacadeDemo() {
	}

	public static void main(String[] args) {
		Inventory inventory = new Inventory();
		inventory.addProduct("BOOK-42", 499, 3);
		OrderFacade store = new OrderFacade(inventory, new PaymentGateway(), new ShippingService());

		System.out.println(store.placeOrder("BOOK-42", 2, "4111111111111111", "Chennai").message());
		System.out.println();
		System.out.println(store.placeOrder("BOOK-42", 1, "4111111111110000", "Madurai").message());
		System.out.println();
		System.out.println(store.placeOrder("BOOK-42", 5, "4111111111111111", "Coimbatore").message());
	}
}
