package designpatterns.structural.bridge;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemoteControlTest {

    @Test
    void anyRemoteWorksWithAnyDevice() {
        for (Device device : new Device[] {new Television(), new Radio()}) {
            AdvancedRemoteControl remote = new AdvancedRemoteControl(device);

            remote.togglePower();
            remote.volumeUp();
            assertTrue(device.isEnabled());
            assertEquals(40, device.getVolume());

            remote.mute();
            assertEquals(0, device.getVolume());

            remote.togglePower();
            assertFalse(device.isEnabled());
        }
    }

    @Test
    void volumeStaysWithinBounds() {
        Television tv = new Television();
        RemoteControl remote = new RemoteControl(tv);

        for (int i = 0; i < 20; i++) {
            remote.volumeUp();
        }
        assertEquals(100, tv.getVolume());

        for (int i = 0; i < 20; i++) {
            remote.volumeDown();
        }
        assertEquals(0, tv.getVolume());
    }

    @Test
    void channelsWrapAccordingToTheDevice() {
        Radio radio = new Radio();
        RemoteControl remote = new RemoteControl(radio);

        remote.channelDown();
        assertEquals(12, radio.getChannel());

        remote.channelUp();
        assertEquals(1, radio.getChannel());

        Television tv = new Television();
        new RemoteControl(tv).channelDown();
        assertEquals(200, tv.getChannel());
    }
}
