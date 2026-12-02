package designpatterns.creational.singleton;

public final class SingletonDemo {

	private SingletonDemo() {
	}

	public static void main(String[] args) {
		AppConfiguration.getInstance().set("log.level", "DEBUG");

		AppConfiguration elsewhere = AppConfiguration.getInstance();
		System.out.println("log.level seen elsewhere: " + elsewhere.get("log.level").orElse("unset"));
		System.out.println("Same instance: " + (elsewhere == AppConfiguration.getInstance()));
	}
}
