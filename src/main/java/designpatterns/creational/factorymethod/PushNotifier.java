package designpatterns.creational.factorymethod;

public class PushNotifier implements Notifier {

	@Override
	public String deliver(String recipient, String message) {
		return String.format("Sent push notification to %s: %s", recipient, message);
	}
}
