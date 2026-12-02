package designpatterns.creational.prototype;

public class Circle extends Shape {
	private final double radius;

	public Circle(String color, double radius) {
		super(color);
		this.radius = radius;
	}

	private Circle(Circle source) {
		super(source);
		this.radius = source.radius;
	}

	@Override
	public Circle copy() {
		return new Circle(this);
	}

	@Override
	public double area() {
		return Math.PI * radius * radius;
	}
}
