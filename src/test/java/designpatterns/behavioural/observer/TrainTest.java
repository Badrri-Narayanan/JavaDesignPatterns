package designpatterns.behavioural.observer;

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
}
