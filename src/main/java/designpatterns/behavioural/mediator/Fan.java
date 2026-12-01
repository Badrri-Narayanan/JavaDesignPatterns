package designpatterns.behavioural.mediator;

public class Fan {
	private Mediator mediator;
	private boolean isOn = false;

	public void setMediator(Mediator mediator) {
		this.mediator = mediator;
	}

	public boolean isOn() {
		return isOn;
	}

	public void turnOn() {
		isOn = true;
		mediator.fanTurnedOn();
	}

	public void turnOff() {
		isOn = false;
		mediator.fanTurnedOff();
	}
}
