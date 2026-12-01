package designpatterns.behavioural.interpreter;

import java.util.Map;

public class VariableExpression implements Expression {
	private final String name;

	public VariableExpression(String name) {
		this.name = name;
	}

	@Override
	public int interpret(Map<String, Integer> variables) {
		Integer value = variables.get(name);
		if(value == null)
			throw new IllegalArgumentException("No value given for variable '" + name + "'");
		return value;
	}

	@Override
	public String toString() {
		return name;
	}
}
