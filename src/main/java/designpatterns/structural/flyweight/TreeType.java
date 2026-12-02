package designpatterns.structural.flyweight;

public final class TreeType {
	private final String species;
	private final String color;
	private final String texture;

	TreeType(String species, String color, String texture) {
		this.species = species;
		this.color = color;
		this.texture = texture;
	}

	public String draw(int x, int y) {
		return String.format("%s (%s, %s) at (%d, %d)", species, color, texture, x, y);
	}

	public String getSpecies() {
		return species;
	}
}
