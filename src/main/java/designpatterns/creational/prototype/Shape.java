package designpatterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

public abstract class Shape {
	private int x;
	private int y;
	private String color;
	private final List<String> tags;

	protected Shape(String color) {
		this.color = color;
		this.tags = new ArrayList<>();
	}

	protected Shape(Shape source) {
		this.x = source.x;
		this.y = source.y;
		this.color = source.color;
		this.tags = new ArrayList<>(source.tags);
	}

	public abstract Shape copy();

	public abstract double area();

	public void moveTo(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public List<String> getTags() {
		return tags;
	}

	@Override
	public String toString() {
		return String.format("%s %s at (%d, %d), area %.2f, tags %s", color, getClass().getSimpleName(), x, y, area(), tags);
	}
}
