package designpatterns.behavioural.interpreter;

import java.util.Map;

public interface Expression {
	int interpret(Map<String, Integer> variables);
}
