package designpatterns.behavioural.strategy;

public final class StrategyDemo {

	private StrategyDemo() {
	}

	public static void main(String[] args) {
		Context context = new Context(new AddOperation());
		System.out.println("4 + 5 = " + context.execute(4, 5));

		context.setStrategy(new SubtractOperation());
		System.out.println("10 - 4 - 2 = " + context.execute(10, 4, 2));

		context.setStrategy(new MultiplyOperation());
		System.out.println("6 * 5 * 4 * 3 * 2 = " + context.execute(6, 5, 4, 3, 2));
	}
}
