package designpatterns.behavioural.mediator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class FanMediatorTest {

    @Test
    void pressingTheButtonTogglesFanAndPowerThroughTheMediator() {
        Button button = new Button();
        Fan fan = new Fan();
        PowerSupplier power = new PowerSupplier();
        new FanMediator(button, fan, power);

        StdOut.capture(button::press);
        assertTrue(fan.isOn());
        assertTrue(power.isSupplying());

        StdOut.capture(button::press);
        assertFalse(fan.isOn());
        assertFalse(power.isSupplying());
    }
}
