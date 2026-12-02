package designpatterns;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void runsEveryDemoWhenNoPatternIsNamed() {
        String output = StdOut.capture(() -> App.main(new String[0]));

        assertTrue(output.contains("===== singleton ====="), output);
        assertTrue(output.contains("===== visitor ====="), output);
    }

    @Test
    void runsOnlyTheNamedDemo() {
        String output = StdOut.capture(() -> App.main(new String[] {"memento"}));

        assertTrue(output.contains("===== memento ====="), output);
        assertTrue(!output.contains("===== visitor ====="), output);
    }

    @Test
    void listsAvailableDemosForAnUnknownName() {
        String output = StdOut.capture(() -> App.main(new String[] {"not-a-pattern"}));

        assertTrue(output.contains("Unknown pattern 'not-a-pattern'"), output);
    }
}
