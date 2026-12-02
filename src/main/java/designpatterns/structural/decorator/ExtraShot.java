package designpatterns.structural.decorator;

public class ExtraShot extends BeverageDecorator {

	public ExtraShot(Beverage beverage) {
		super(beverage, "extra shot", 15);
	}
}
