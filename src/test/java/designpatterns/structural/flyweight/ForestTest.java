package designpatterns.structural.flyweight;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class ForestTest {

    @Test
    void factoryReturnsTheSameFlyweightForTheSameIntrinsicState() {
        TreeTypeFactory factory = new TreeTypeFactory();

        TreeType first = factory.getTreeType("Neem", "green", "rough");
        TreeType second = factory.getTreeType("Neem", "green", "rough");
        TreeType other = factory.getTreeType("Neem", "yellow", "rough");

        assertSame(first, second);
        assertNotSame(first, other);
        assertEquals(2, factory.cachedTypeCount());
    }

    @Test
    void manyTreesShareAFewTypes() {
        Forest forest = new Forest();
        for (int i = 0; i < 1_000; i++) {
            forest.plantTree(i, i, i % 2 == 0 ? "Neem" : "Gulmohar", "green", "rough");
        }

        assertEquals(1_000, forest.treeCount());
        assertEquals(2, forest.treeTypeCount());
    }

    @Test
    void extrinsicStateStaysWithEachTree() {
        Forest forest = new Forest();
        Tree a = forest.plantTree(1, 2, "Neem", "green", "rough");
        Tree b = forest.plantTree(30, 40, "Neem", "green", "rough");

        assertSame(a.getType(), b.getType());
        assertEquals("Neem (green, rough) at (1, 2)", a.draw());
        assertEquals("Neem (green, rough) at (30, 40)", b.draw());
    }
}
