package designpatterns.behavioural.templatemethod;

public class Car extends Vehicle {
	private int remainingFuel;

	public Car(int remainingFuel) {
		this.remainingFuel = remainingFuel;
	}

	@Override
	protected boolean checkFuel() {
		return remainingFuel > 0;
	}

	@Override
	protected boolean checkIfKeyInIgnition() {
		System.out.println("Inserting key into the ignition");
		return true;
	}

	@Override
	protected void startEngine() {
		System.out.println("Car engine started!");
	}

}
