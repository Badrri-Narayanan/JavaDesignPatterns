package designpatterns.structural.decorator;

public abstract class BeverageDecorator implements Beverage {
	private final Beverage beverage;
	private final String addOn;
	private final int addOnCost;

	protected BeverageDecorator(Beverage beverage, String addOn, int addOnCost) {
		this.beverage = beverage;
		this.addOn = addOn;
		this.addOnCost = addOnCost;
	}

	@Override
	public String getDescription() {
		return beverage.getDescription() + ", " + addOn;
	}

	@Override
	public int getCostInRupees() {
		return beverage.getCostInRupees() + addOnCost;
	}
}
