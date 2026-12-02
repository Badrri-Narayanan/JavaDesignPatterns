package designpatterns.structural.bridge;

public class AdvancedRemoteControl extends RemoteControl {

	public AdvancedRemoteControl(Device device) {
		super(device);
	}

	public void mute() {
		device.setVolume(0);
	}

	public void goToChannel(int channel) {
		device.setChannel(channel);
	}
}
