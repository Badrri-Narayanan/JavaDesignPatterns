package designpatterns.behavioural.observer.train;

import java.util.List;

public final class TrainObserverDemo {

	private TrainObserverDemo() {
	}

	public static void main(String[] args) {
		Passenger priya = new Passenger("Priya", "Korattur", "Chennai Central");
		Passenger arjun = new Passenger("Arjun", "Pattabiram", "Basin Bridge");

		Train suburban = new Train(List.of("Pattabiram", "Avadi", "Ambattur", "Korattur", "Perambur",
				"Basin Bridge", "Chennai Central"));
		suburban.registerObserver(priya);
		suburban.registerObserver(arjun);

		suburban.depart();
		while(!suburban.hasTrainReachedFinalHalt()) {
			suburban.nextStation();
		}
	}
}
