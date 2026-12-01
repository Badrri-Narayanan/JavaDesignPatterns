package designpatterns.behavioural.interpreter;

import java.util.Map;

public class NumberExpression implements Expression {
	private final int value;

	public NumberExpression(int value) {
		this.value = value;
	}

	@Override
	public int interpret(Map<String, Integer> variables) {
		return value;
	}

	@Override
	public String toString() {
		return String.valueOf(value);
	}
}
