package designpatterns.behavioural.state;

public class DeliveredState implements PackageState {

	public void next(Parcel parcel) {
		System.out.println("The parcel has already been delivered.");
	}

	public void prev(Parcel parcel) {
		parcel.setState(new ShippedState());
	}

	public void printStatus() {
		System.out.println("The parcel has been delivered to the customer.");
	}

}
