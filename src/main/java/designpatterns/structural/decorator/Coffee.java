package designpatterns.structural.decorator;

public class Coffee implements Beverage {

	@Override
	public String getDescription() {
		return "Filter coffee";
	}

	@Override
	public int getCostInRupees() {
		return 30;
	}
}
