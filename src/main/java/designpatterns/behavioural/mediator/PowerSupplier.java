package designpatterns.behavioural.mediator;

public class PowerSupplier {
	private boolean supplying = false;

	public boolean isSupplying() {
		return supplying;
	}

	public void turnOn() {
		supplying = true;
		System.out.println("Power supply on");
	}

	public void turnOff() {
		supplying = false;
		System.out.println("Power supply off");
	}
}
