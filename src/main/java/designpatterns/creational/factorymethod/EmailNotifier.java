package designpatterns.creational.factorymethod;

public class EmailNotifier implements Notifier {

	@Override
	public String deliver(String recipient, String message) {
		return String.format("Sent email to %s: %s", recipient, message);
	}
}
