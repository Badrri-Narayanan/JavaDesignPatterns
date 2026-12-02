package designpatterns.structural.decorator;

public class Cardamom extends BeverageDecorator {

	public Cardamom(Beverage beverage) {
		super(beverage, "cardamom", 8);
	}
}
