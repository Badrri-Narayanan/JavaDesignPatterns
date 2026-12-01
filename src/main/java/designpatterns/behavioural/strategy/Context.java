package designpatterns.behavioural.strategy;

public class Context {
	private Strategy strategy;

	public Context(Strategy strategy) {
		this.strategy = strategy;
	}

	public void setStrategy(Strategy strategy) {
		this.strategy = strategy;
	}

	public int execute(int... operands) {
		return strategy.performOperation(operands);
	}
}
