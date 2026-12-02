package designpatterns.creational.factorymethod;

public abstract class NotificationService {

	protected abstract Notifier createNotifier();

	public final String notify(String recipient, String message) {
		if(recipient == null || recipient.isBlank())
			throw new IllegalArgumentException("A recipient is required");
		String receipt = createNotifier().deliver(recipient, message);
		System.out.println(receipt);
		return receipt;
	}
}
