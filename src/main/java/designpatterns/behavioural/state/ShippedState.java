package designpatterns.behavioural.state;

public class ShippedState implements PackageState {

	public void next(Parcel parcel) {
		parcel.setState(new DeliveredState());
	}

	public void prev(Parcel parcel) {
		parcel.setState(new OrderedState());
	}

	public void printStatus() {
		System.out.println("The parcel has been shipped and is on its way.");
	}

}
