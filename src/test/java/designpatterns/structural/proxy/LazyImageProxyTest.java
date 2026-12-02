package designpatterns.structural.proxy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class LazyImageProxyTest {

    @Test
    void creatingTheProxyDoesNotLoadTheImage() {
        String output = StdOut.capture(() -> new LazyImageProxy("photo.png"));

        assertEquals("", output);
    }

    @Test
    void metadataIsAvailableWithoutLoading() {
        LazyImageProxy proxy = new LazyImageProxy("photo.png");

        assertEquals("photo.png", proxy.getFileName());
        assertFalse(proxy.isLoaded());
    }

    @Test
    void loadsOnFirstDisplayAndReusesTheRealImage() {
        LazyImageProxy proxy = new LazyImageProxy("photo.png");

        String output = StdOut.capture(() -> {
            proxy.display();
            proxy.display();
        });

        assertTrue(proxy.isLoaded());
        assertEquals(1, output.split("Loading photo.png", -1).length - 1, output);
        assertEquals(2, output.split("Displaying photo.png", -1).length - 1, output);
    }
}
