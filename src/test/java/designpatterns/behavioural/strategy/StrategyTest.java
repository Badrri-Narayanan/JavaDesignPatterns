package designpatterns.behavioural.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StrategyTest {

    @Test
    void eachOperationComputesItsResult() {
        assertEquals(9, new AddOperation().performOperation(4, 5));
        assertEquals(4, new SubtractOperation().performOperation(10, 4, 2));
        assertEquals(720, new MultiplyOperation().performOperation(6, 5, 4, 3, 2));
    }

    @Test
    void subtractWithNoOperandsIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new SubtractOperation().performOperation());
    }

    @Test
    void contextDelegatesToTheCurrentStrategy() {
        Context context = new Context(new AddOperation());
        assertEquals(5, context.execute(2, 3));

        context.setStrategy(new MultiplyOperation());
        assertEquals(6, context.execute(2, 3));
    }
}
