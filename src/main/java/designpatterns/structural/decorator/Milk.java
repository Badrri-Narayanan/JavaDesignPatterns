package designpatterns.structural.decorator;

public class Milk extends BeverageDecorator {

	public Milk(Beverage beverage) {
		super(beverage, "milk", 10);
	}
}
