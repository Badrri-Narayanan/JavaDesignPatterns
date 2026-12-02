package designpatterns.structural.flyweight;

import java.util.Random;

public final class FlyweightDemo {

	private FlyweightDemo() {
	}

	public static void main(String[] args) {
		String[][] species = {
				{"Neem", "dark green", "rough bark"},
				{"Coconut palm", "light green", "ringed trunk"},
				{"Gulmohar", "flame red", "smooth bark"}};

		Forest forest = new Forest();
		Random random = new Random(42);
		for(int i = 0; i < 10_000; i++) {
			String[] s = species[random.nextInt(species.length)];
			forest.plantTree(random.nextInt(1_000), random.nextInt(1_000), s[0], s[1], s[2]);
		}

		forest.draw(3).forEach(System.out::println);
		System.out.println("...");
		System.out.println(forest.treeCount() + " trees share " + forest.treeTypeCount() + " TreeType objects");
	}
}
