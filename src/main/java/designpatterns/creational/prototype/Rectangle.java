package designpatterns.creational.prototype;

public class Rectangle extends Shape {
	private final double width;
	private final double height;

	public Rectangle(String color, double width, double height) {
		super(color);
		this.width = width;
		this.height = height;
	}

	private Rectangle(Rectangle source) {
		super(source);
		this.width = source.width;
		this.height = source.height;
	}

	@Override
	public Rectangle copy() {
		return new Rectangle(this);
	}

	@Override
	public double area() {
		return width * height;
	}
}
