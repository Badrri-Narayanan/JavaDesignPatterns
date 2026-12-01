package designpatterns.behavioural.state;

public class OrderedState implements PackageState {

	public void next(Parcel parcel) {
		parcel.setState(new ShippedState());
	}

	public void prev(Parcel parcel) {
		System.out.println("The parcel is in its root state.");
	}

	public void printStatus() {
		System.out.println("The order has been placed.");
	}

}
