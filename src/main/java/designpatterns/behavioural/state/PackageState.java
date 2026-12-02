package designpatterns.behavioural.state;

public interface PackageState {
	void next(Parcel parcel);
	void prev(Parcel parcel);
	void printStatus();
}
