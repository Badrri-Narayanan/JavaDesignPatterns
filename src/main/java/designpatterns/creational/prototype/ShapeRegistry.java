package designpatterns.creational.prototype;

import java.util.HashMap;
import java.util.Map;

public class ShapeRegistry {
	private final Map<String, Shape> prototypes = new HashMap<>();

	public void register(String name, Shape prototype) {
		prototypes.put(name, prototype);
	}

	public Shape create(String name) {
		Shape prototype = prototypes.get(name);
		if(prototype == null)
			throw new IllegalArgumentException("No prototype registered as '" + name + "'");
		return prototype.copy();
	}
}
