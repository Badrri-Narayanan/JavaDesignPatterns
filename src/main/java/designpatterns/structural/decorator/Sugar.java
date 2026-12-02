package designpatterns.structural.decorator;

public class Sugar extends BeverageDecorator {

	public Sugar(Beverage beverage) {
		super(beverage, "sugar", 5);
	}
}
