package designpatterns.behavioural.interpreter;

public class MultiplyExpression extends BinaryExpression {

	public MultiplyExpression(Expression left, Expression right) {
		super(left, right, "*", (a, b) -> a * b);
	}
}
