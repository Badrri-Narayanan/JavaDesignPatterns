package designpatterns.creational.builder;

public final class BuilderDemo {

	private BuilderDemo() {
	}

	public static void main(String[] args) {
		Pizza margherita = Pizza.builder(Pizza.Size.SMALL).build();
		System.out.println(margherita);

		Pizza loaded = Pizza.builder(Pizza.Size.LARGE)
				.crust(Pizza.Crust.CHEESE_BURST)
				.topping("paneer")
				.topping("capsicum")
				.topping("onion")
				.extraCheese()
				.build();
		System.out.println(loaded);

		try {
			Pizza.builder(Pizza.Size.SMALL).crust(Pizza.Crust.CHEESE_BURST).build();
		} catch(IllegalStateException e) {
			System.out.println("Rejected: " + e.getMessage());
		}
	}
}
