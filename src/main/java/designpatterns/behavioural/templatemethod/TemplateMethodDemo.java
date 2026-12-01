package designpatterns.behavioural.templatemethod;

public final class TemplateMethodDemo {

	private TemplateMethodDemo() {
	}

	public static void main(String[] args) {
		new Car(100).startVehicle();
		new Car(0).startVehicle();
		new Bicycle().startVehicle();
	}
}
