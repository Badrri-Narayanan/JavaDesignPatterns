package designpatterns.behavioural.interpreter;

import java.util.Map;

public final class InterpreterDemo {

	private InterpreterDemo() {
	}

	public static void main(String[] args) {
		Expression expression = new MultiplyExpression(
				new AddExpression(new VariableExpression("x"), new NumberExpression(2)),
				new VariableExpression("y"));
		System.out.println(expression + " with x=3, y=4 = " + expression.interpret(Map.of("x", 3, "y", 4)));

		Expression parsed = ExpressionParser.parse("price qty * discount -");
		System.out.println(parsed + " with price=25, qty=4, discount=10 = "
				+ parsed.interpret(Map.of("price", 25, "qty", 4, "discount", 10)));
	}
}
