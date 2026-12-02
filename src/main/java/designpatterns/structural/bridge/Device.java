package designpatterns.structural.bridge;

public interface Device {
	String getName();
	boolean isEnabled();
	void enable();
	void disable();
	int getVolume();
	void setVolume(int volume);
	int getChannel();
	void setChannel(int channel);
}
