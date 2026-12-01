package designpatterns.creational.singleton;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

class AppConfigurationTest {

    @Test
    void everyThreadGetsTheSameInstance() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        try {
            List<Callable<AppConfiguration>> tasks =
                    IntStream.range(0, 64).<Callable<AppConfiguration>>mapToObj(i -> AppConfiguration::getInstance).toList();
            AppConfiguration expected = AppConfiguration.getInstance();
            for (Future<AppConfiguration> result : pool.invokeAll(tasks)) {
                assertSame(expected, result.get());
            }
        } finally {
            pool.shutdownNow();
        }
    }

    @Test
    void changesAreVisibleThroughAnyReference() {
        AppConfiguration.getInstance().set("test.key", "value");

        assertEquals("value", AppConfiguration.getInstance().get("test.key").orElseThrow());
    }
}
