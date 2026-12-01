package designpatterns.behavioural.interpreter;

import java.util.Map;
import java.util.function.IntBinaryOperator;

public abstract class BinaryExpression implements Expression {
	private final Expression left;
	private final Expression right;
	private final String symbol;
	private final IntBinaryOperator operator;

	protected BinaryExpression(Expression left, Expression right, String symbol, IntBinaryOperator operator) {
		this.left = left;
		this.right = right;
		this.symbol = symbol;
		this.operator = operator;
	}

	@Override
	public int interpret(Map<String, Integer> variables) {
		return operator.applyAsInt(left.interpret(variables), right.interpret(variables));
	}

	@Override
	public String toString() {
		return "(" + left + " " + symbol + " " + right + ")";
	}
}
