package designpatterns.structural.flyweight;

public class Tree {
	private final int x;
	private final int y;
	private final TreeType type;

	public Tree(int x, int y, TreeType type) {
		this.x = x;
		this.y = y;
		this.type = type;
	}

	public TreeType getType() {
		return type;
	}

	public String draw() {
		return type.draw(x, y);
	}
}
