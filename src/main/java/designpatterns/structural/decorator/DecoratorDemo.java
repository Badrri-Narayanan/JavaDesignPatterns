package designpatterns.structural.decorator;

import java.util.List;

public final class DecoratorDemo {

	private DecoratorDemo() {
	}

	public static void main(String[] args) {
		List<Beverage> orders = List.of(
				new Tea(),
				new Cardamom(new Sugar(new Milk(new Tea()))),
				new ExtraShot(new Milk(new Coffee())),
				new Sugar(new Sugar(new Coffee())));

		for(Beverage beverage : orders) {
			System.out.println(String.format("%-40s Rs. %d", beverage.getDescription(), beverage.getCostInRupees()));
		}
	}
}
