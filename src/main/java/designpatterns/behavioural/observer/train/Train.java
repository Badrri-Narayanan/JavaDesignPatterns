package designpatterns.behavioural.observer.train;

import java.util.ArrayList;
import java.util.List;

public class Train {
	private final List<String> route;
	private final List<TrainObserver> observers = new ArrayList<>();
	private int currentStationIndex = 0;

	public Train(List<String> route) {
		if(route.size() < 2)
			throw new IllegalArgumentException("A route needs at least two stations");
		this.route = List.copyOf(route);
	}

	public void notifyChange() {
		for(TrainObserver observer : List.copyOf(observers)) {
			observer.notifyChange(this);
		}
	}

	public void depart() {
		System.out.println(String.format("Train departing from %s", getCurrentStation()));
		notifyChange();
	}

	public void nextStation() {
		if(hasTrainReachedFinalHalt()) {
			System.err.println("Train has reached final station");
			return;
		}
		String from = getCurrentStation();
		currentStationIndex++;
		System.out.println(String.format("Train going from %s to %s", from, getCurrentStation()));
		notifyChange();
	}

	public boolean hasTrainReachedFinalHalt() {
		return currentStationIndex == route.size() - 1;
	}

	public void registerObserver(TrainObserver observer) {
		observers.add(observer);
	}

	public void deregisterObserver(TrainObserver observer) {
		observers.remove(observer);
	}

	public String getCurrentStation() {
		return route.get(currentStationIndex);
	}
}
