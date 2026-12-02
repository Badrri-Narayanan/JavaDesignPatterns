package designpatterns.structural.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Forest {
	private final TreeTypeFactory factory = new TreeTypeFactory();
	private final List<Tree> trees = new ArrayList<>();

	public Tree plantTree(int x, int y, String species, String color, String texture) {
		Tree tree = new Tree(x, y, factory.getTreeType(species, color, texture));
		trees.add(tree);
		return tree;
	}

	public int treeCount() {
		return trees.size();
	}

	public int treeTypeCount() {
		return factory.cachedTypeCount();
	}

	public List<String> draw(int limit) {
		return trees.stream().limit(limit).map(Tree::draw).toList();
	}
}
