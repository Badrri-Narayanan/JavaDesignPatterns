package designpatterns.creational.prototype;

public final class PrototypeDemo {

	private PrototypeDemo() {
	}

	public static void main(String[] args) {
		Circle bigRedCircle = new Circle("red", 10);
		bigRedCircle.getTags().add("logo");

		ShapeRegistry registry = new ShapeRegistry();
		registry.register("logo-circle", bigRedCircle);
		registry.register("banner", new Rectangle("blue", 40, 8));

		Shape first = registry.create("logo-circle");
		first.moveTo(5, 5);
		Shape second = registry.create("logo-circle");
		second.moveTo(50, 5);
		second.setColor("green");
		second.getTags().add("footer");

		System.out.println("Prototype: " + bigRedCircle);
		System.out.println("Copy 1:    " + first);
		System.out.println("Copy 2:    " + second);
		System.out.println("Banner:    " + registry.create("banner"));
	}
}
