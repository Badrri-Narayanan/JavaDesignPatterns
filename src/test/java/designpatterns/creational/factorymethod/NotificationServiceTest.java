package designpatterns.creational.factorymethod;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class NotificationServiceTest {

    @Test
    void eachServiceCreatesItsOwnNotifier() {
        assertInstanceOf(EmailNotifier.class, new EmailNotificationService().createNotifier());
        assertInstanceOf(SmsNotifier.class, new SmsNotificationService().createNotifier());
        assertInstanceOf(PushNotifier.class, new PushNotificationService().createNotifier());
    }

    @Test
    void sharedWorkflowUsesTheSubclassProduct() {
        String[] receipt = new String[1];
        StdOut.capture(() -> receipt[0] = new SmsNotificationService().notify("arjun", "OTP 1234"));

        assertEquals("Sent SMS to arjun: OTP 1234", receipt[0]);
    }

    @Test
    void subclassesCanSupplyAnyNotifier() {
        NotificationService custom = new NotificationService() {
            @Override
            protected Notifier createNotifier() {
                return (recipient, message) -> "Logged for " + recipient;
            }
        };

        String output = StdOut.capture(() -> custom.notify("ops", "disk full")).strip();

        assertEquals("Logged for ops", output);
    }

    @Test
    void rejectsAMissingRecipient() {
        assertThrows(IllegalArgumentException.class, () -> new EmailNotificationService().notify(" ", "hi"));
    }
}
