package designpatterns.behavioural.mediator;

public final class MediatorDemo {

	private MediatorDemo() {
	}

	public static void main(String[] args) {
		Button button = new Button();
		Fan fan = new Fan();
		new FanMediator(button, fan, new PowerSupplier());

		button.press();
		button.press();
	}
}
