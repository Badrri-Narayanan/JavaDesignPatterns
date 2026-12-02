package designpatterns.structural.decorator;

public class Tea implements Beverage {

	@Override
	public String getDescription() {
		return "Tea";
	}

	@Override
	public int getCostInRupees() {
		return 20;
	}
}
