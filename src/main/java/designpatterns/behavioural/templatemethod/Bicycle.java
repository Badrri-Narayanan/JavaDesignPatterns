package designpatterns.behavioural.templatemethod;

public class Bicycle extends Vehicle {

	@Override
	protected boolean checkFuel() {
		return true;
	}

	@Override
	protected boolean checkIfKeyInIgnition() {
		System.out.println("Unlocking safety lock");
		return true;
	}

	@Override
	protected void startEngine() {
		System.out.println("Bicycle is now ready to start pedalling!!");
	}

}
