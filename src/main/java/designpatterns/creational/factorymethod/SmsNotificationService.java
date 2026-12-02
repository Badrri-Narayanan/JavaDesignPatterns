package designpatterns.creational.factorymethod;

public class SmsNotificationService extends NotificationService {

	@Override
	protected Notifier createNotifier() {
		return new SmsNotifier();
	}
}
