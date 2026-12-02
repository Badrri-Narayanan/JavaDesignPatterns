package designpatterns.creational.prototype;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

class ShapeRegistryTest {

    @Test
    void copyKeepsTheConcreteTypeAndState() {
        Rectangle original = new Rectangle("blue", 4, 5);
        original.moveTo(1, 2);
        original.getTags().add("header");

        Shape copy = original.copy();

        assertInstanceOf(Rectangle.class, copy);
        assertNotSame(original, copy);
        assertEquals(20, copy.area());
        assertEquals("blue", copy.getColor());
        assertEquals(1, copy.getX());
        assertEquals(2, copy.getY());
        assertEquals(List.of("header"), copy.getTags());
    }

    @Test
    void copiesAreDeepSoChangesDoNotLeakBack() {
        Circle original = new Circle("red", 1);
        original.getTags().add("logo");

        Shape copy = original.copy();
        copy.setColor("green");
        copy.moveTo(9, 9);
        copy.getTags().add("footer");

        assertEquals("red", original.getColor());
        assertEquals(0, original.getX());
        assertEquals(List.of("logo"), original.getTags());
    }

    @Test
    void registryHandsOutFreshCopies() {
        ShapeRegistry registry = new ShapeRegistry();
        registry.register("dot", new Circle("black", 0.5));

        Shape a = registry.create("dot");
        Shape b = registry.create("dot");

        assertNotSame(a, b);
        assertInstanceOf(Circle.class, a);
    }

    @Test
    void unknownPrototypeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new ShapeRegistry().create("hexagon"));
    }
}
