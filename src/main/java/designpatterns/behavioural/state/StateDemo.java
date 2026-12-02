package designpatterns.behavioural.state;

public final class StateDemo {

	private StateDemo() {
	}

	public static void main(String[] args) {
		Parcel laptop = new Parcel();
		System.out.println("Thanks for ordering a new laptop");
		laptop.printStatus();
		laptop.nextState();
		laptop.printStatus();
		laptop.nextState();
		laptop.printStatus();
		laptop.nextState();
	}
}
