package designpatterns.structural.bridge;

public abstract class AbstractDevice implements Device {
	private static final int MAX_VOLUME = 100;

	private boolean enabled = false;
	private int volume = 30;
	private int channel = 1;

	protected abstract int channelCount();

	@Override
	public boolean isEnabled() {
		return enabled;
	}

	@Override
	public void enable() {
		enabled = true;
	}

	@Override
	public void disable() {
		enabled = false;
	}

	@Override
	public int getVolume() {
		return volume;
	}

	@Override
	public void setVolume(int volume) {
		this.volume = Math.max(0, Math.min(MAX_VOLUME, volume));
	}

	@Override
	public int getChannel() {
		return channel;
	}

	@Override
	public void setChannel(int channel) {
		this.channel = Math.floorMod(channel - 1, channelCount()) + 1;
	}

	@Override
	public String toString() {
		return getName() + (enabled ? " [on, volume " + volume + ", channel " + channel + "]" : " [off]");
	}
}
