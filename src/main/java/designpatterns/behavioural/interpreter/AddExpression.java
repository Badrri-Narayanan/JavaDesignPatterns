package designpatterns.behavioural.interpreter;

public class AddExpression extends BinaryExpression {

	public AddExpression(Expression left, Expression right) {
		super(left, right, "+", (a, b) -> a + b);
	}
}
