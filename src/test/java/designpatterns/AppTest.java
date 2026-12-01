package designpatterns;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void mainRunsTheSelectedDemo() {
        assertFalse(StdOut.capture(() -> App.main(new String[0])).isBlank());
    }
}
