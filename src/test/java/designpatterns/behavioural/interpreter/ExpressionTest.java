package designpatterns.behavioural.interpreter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class ExpressionTest {

    @Test
    void interpretsAHandBuiltTree() {
        Expression expression = new MultiplyExpression(
                new AddExpression(new VariableExpression("x"), new NumberExpression(2)),
                new VariableExpression("y"));

        assertEquals(20, expression.interpret(Map.of("x", 3, "y", 4)));
        assertEquals("((x + 2) * y)", expression.toString());
    }

    @Test
    void parsesPostfixIntoTheSameTree() {
        Expression expression = ExpressionParser.parse("x 2 + y *");

        assertEquals("((x + 2) * y)", expression.toString());
        assertEquals(20, expression.interpret(Map.of("x", 3, "y", 4)));
    }

    @Test
    void subtractionKeepsOperandOrder() {
        assertEquals(7, ExpressionParser.parse("10 3 -").interpret(Map.of()));
    }

    @Test
    void rejectsMalformedInput() {
        assertThrows(IllegalArgumentException.class, () -> ExpressionParser.parse("1 +"));
        assertThrows(IllegalArgumentException.class, () -> ExpressionParser.parse("1 2"));
        assertThrows(IllegalArgumentException.class, () -> ExpressionParser.parse(""));
        assertThrows(IllegalArgumentException.class, () -> ExpressionParser.parse("1 2 /"));
    }

    @Test
    void reportsMissingVariables() {
        assertThrows(IllegalArgumentException.class, () -> ExpressionParser.parse("x 1 +").interpret(Map.of()));
    }
}
