package designpatterns.structural.bridge;

public final class BridgeDemo {

	private BridgeDemo() {
	}

	public static void main(String[] args) {
		Television tv = new Television();
		RemoteControl basic = new RemoteControl(tv);
		basic.togglePower();
		basic.volumeUp();
		basic.channelDown();
		System.out.println("Basic remote on TV:     " + tv);

		Radio radio = new Radio();
		AdvancedRemoteControl advanced = new AdvancedRemoteControl(radio);
		advanced.togglePower();
		advanced.goToChannel(7);
		advanced.mute();
		System.out.println("Advanced remote on radio: " + radio);
	}
}
