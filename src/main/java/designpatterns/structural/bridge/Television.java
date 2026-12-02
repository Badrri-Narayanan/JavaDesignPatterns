package designpatterns.structural.bridge;

public class Television extends AbstractDevice {

	@Override
	public String getName() {
		return "Television";
	}

	@Override
	protected int channelCount() {
		return 200;
	}
}
