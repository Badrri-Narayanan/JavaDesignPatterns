package designpatterns.behavioural.templatemethod;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class VehicleTest {

    private static String start(Vehicle vehicle) {
        return StdOut.capture(vehicle::startVehicle).strip();
    }

    @Test
    void carWithFuelRunsEveryStep() {
        assertEquals("Inserting key into the ignition\nCar engine started!",
                start(new Car(10)).replace("\r\n", "\n"));
    }

    @Test
    void carWithoutFuelStopsAtTheFirstStep() {
        assertEquals("Unable to start", start(new Car(0)));
    }

    @Test
    void bicycleSuppliesItsOwnSteps() {
        assertEquals("Unlocking safety lock\nBicycle is now ready to start pedalling!!",
                start(new Bicycle()).replace("\r\n", "\n"));
    }
}
