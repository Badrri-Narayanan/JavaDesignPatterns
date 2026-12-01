package designpatterns.behavioural.mediator;

public class FanMediator implements Mediator {
	private final Fan fan;
	private final PowerSupplier powerSupplier;

	public FanMediator(Button button, Fan fan, PowerSupplier powerSupplier) {
		this.fan = fan;
		this.powerSupplier = powerSupplier;
		button.setMediator(this);
		fan.setMediator(this);
	}

	@Override
	public void buttonPressed() {
		if(fan.isOn()) {
			fan.turnOff();
		} else {
			fan.turnOn();
		}
	}

	@Override
	public void fanTurnedOn() {
		powerSupplier.turnOn();
	}

	@Override
	public void fanTurnedOff() {
		powerSupplier.turnOff();
	}
}
