package designpatterns.behavioural.observer.train;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class TrainTest {

    @Test
    void everyPassengerAlightingAtTheSameStationIsNotified() {
        Train train = new Train(List.of("A", "B", "C"));
        train.registerObserver(new Passenger("Asha", "A", "C"));
        train.registerObserver(new Passenger("Ravi", "A", "C"));

        String output = StdOut.capture(() -> {
            train.nextStation();
            train.nextStation();
        });

        assertTrue(output.contains("Asha getting off the train"), output);
        assertTrue(output.contains("Ravi getting off the train"), output);
    }

    @Test
    void passengerBoardingAtTheFirstStationIsNotifiedOnDeparture() {
        Train train = new Train(List.of("A", "B"));
        train.registerObserver(new Passenger("Asha", "A", "B"));

        String output = StdOut.capture(train::depart);

        assertTrue(output.contains("Asha getting into the train"), output);
    }

    @Test
    void observersAreNotNotifiedAgainOnceTheTrainHasStopped() {
        Train train = new Train(List.of("A", "B"));
        int[] notifications = {0};
        train.registerObserver(t -> notifications[0]++);

        train.nextStation();
        train.nextStation();
        train.nextStation();

        assertEquals(1, notifications[0]);
        assertEquals("B", train.getCurrentStation());
    }
}
