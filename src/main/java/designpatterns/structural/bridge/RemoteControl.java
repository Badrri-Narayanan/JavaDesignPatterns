package designpatterns.structural.bridge;

public class RemoteControl {
	private static final int VOLUME_STEP = 10;

	protected final Device device;

	public RemoteControl(Device device) {
		this.device = device;
	}

	public void togglePower() {
		if(device.isEnabled()) {
			device.disable();
		} else {
			device.enable();
		}
	}

	public void volumeUp() {
		device.setVolume(device.getVolume() + VOLUME_STEP);
	}

	public void volumeDown() {
		device.setVolume(device.getVolume() - VOLUME_STEP);
	}

	public void channelUp() {
		device.setChannel(device.getChannel() + 1);
	}

	public void channelDown() {
		device.setChannel(device.getChannel() - 1);
	}
}
