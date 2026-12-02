package designpatterns.creational.factorymethod;

public class SmsNotifier implements Notifier {

	@Override
	public String deliver(String recipient, String message) {
		return String.format("Sent SMS to %s: %s", recipient, message);
	}
}
