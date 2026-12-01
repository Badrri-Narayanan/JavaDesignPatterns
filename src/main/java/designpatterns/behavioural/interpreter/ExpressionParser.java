package designpatterns.behavioural.interpreter;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Builds an expression tree from postfix (reverse Polish) notation, e.g. "x 2 + y *" for (x + 2) * y.
 */
public final class ExpressionParser {

	private ExpressionParser() {
	}

	public static Expression parse(String postfix) {
		Deque<Expression> stack = new ArrayDeque<>();
		for(String token : postfix.trim().split("\\s+")) {
			switch(token) {
			case "+", "-", "*" -> {
				if(stack.size() < 2)
					throw new IllegalArgumentException("Operator '" + token + "' needs two operands");
				Expression right = stack.pop();
				Expression left = stack.pop();
				stack.push(combine(token, left, right));
			}
			default -> stack.push(operand(token));
			}
		}
		if(stack.size() != 1)
			throw new IllegalArgumentException("Malformed expression: '" + postfix + "'");
		return stack.pop();
	}

	private static Expression combine(String operator, Expression left, Expression right) {
		return switch(operator) {
		case "+" -> new AddExpression(left, right);
		case "-" -> new SubtractExpression(left, right);
		default -> new MultiplyExpression(left, right);
		};
	}

	private static Expression operand(String token) {
		if(token.matches("-?\\d+"))
			return new NumberExpression(Integer.parseInt(token));
		if(token.matches("[A-Za-z]\\w*"))
			return new VariableExpression(token);
		throw new IllegalArgumentException("Unexpected token: '" + token + "'");
	}
}
