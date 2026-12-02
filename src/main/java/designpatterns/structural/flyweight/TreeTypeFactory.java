package designpatterns.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class TreeTypeFactory {
	private final Map<String, TreeType> cache = new HashMap<>();

	public TreeType getTreeType(String species, String color, String texture) {
		String key = species + "|" + color + "|" + texture;
		return cache.computeIfAbsent(key, k -> new TreeType(species, color, texture));
	}

	public int cachedTypeCount() {
		return cache.size();
	}
}
