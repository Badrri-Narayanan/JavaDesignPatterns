package designpatterns.behavioural.observer.website;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class CompanyWebsiteTest {

    @Test
    void notifiesSubscribersUntilTheyUnsubscribe() {
        CompanyWebsite website = new CompanyWebsite();
        List<WebsiteStatus> received = new ArrayList<>();
        WebsiteObserver observer = received::add;

        website.subscribe(observer);
        website.setStatus(WebsiteStatus.UP);
        website.setStatus(WebsiteStatus.DOWN);
        website.unsubscribe(observer);
        website.setStatus(WebsiteStatus.UP);

        assertEquals(List.of(WebsiteStatus.UP, WebsiteStatus.DOWN), received);
    }
}
