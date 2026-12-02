package designpatterns.creational.factorymethod;

import java.util.List;

public final class FactoryMethodDemo {

	private FactoryMethodDemo() {
	}

	public static void main(String[] args) {
		List<NotificationService> services = List.of(
				new EmailNotificationService(),
				new SmsNotificationService(),
				new PushNotificationService());

		for(NotificationService service : services) {
			service.notify("priya", "Your order has shipped");
		}
	}
}
