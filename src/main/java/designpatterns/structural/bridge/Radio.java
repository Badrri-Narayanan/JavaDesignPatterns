package designpatterns.structural.bridge;

public class Radio extends AbstractDevice {

	@Override
	public String getName() {
		return "Radio";
	}

	@Override
	protected int channelCount() {
		return 12;
	}
}
