package designpatterns.behavioural.templatemethod;

public abstract class Vehicle {

	protected abstract boolean checkFuel();
	protected abstract boolean checkIfKeyInIgnition();
	protected abstract void startEngine();

	public final void startVehicle() {
		if(checkFuel() && checkIfKeyInIgnition()) {
			startEngine();
		} else {
			System.out.println("Unable to start");
		}
	}
}
