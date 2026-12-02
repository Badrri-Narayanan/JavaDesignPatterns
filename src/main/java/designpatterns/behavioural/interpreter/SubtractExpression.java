package designpatterns.behavioural.interpreter;

public class SubtractExpression extends BinaryExpression {

	public SubtractExpression(Expression left, Expression right) {
		super(left, right, "-", (a, b) -> a - b);
	}
}
