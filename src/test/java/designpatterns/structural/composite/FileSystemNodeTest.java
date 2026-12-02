package designpatterns.structural.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class FileSystemNodeTest {

    private static Directory sampleTree() {
        return new Directory("root")
                .add(new File("a.txt", 10))
                .add(new Directory("docs")
                        .add(new File("b.txt", 20))
                        .add(new Directory("empty")));
    }

    @Test
    void leafAndCompositeShareTheSameOperations() {
        FileSystemNode file = new File("solo.txt", 5);
        FileSystemNode tree = sampleTree();

        assertEquals(5, file.getSizeInBytes());
        assertEquals(1, file.countFiles());
        assertEquals(30, tree.getSizeInBytes());
        assertEquals(2, tree.countFiles());
    }

    @Test
    void rendersTheWholeTreeRecursively() {
        assertEquals(List.of(
                "root/ (30 B)",
                "  a.txt (10 B)",
                "  docs/ (20 B)",
                "    b.txt (20 B)",
                "    empty/ (0 B)"), sampleTree().render(""));
    }

    @Test
    void removingAChildUpdatesTotals() {
        Directory dir = new Directory("dir");
        File big = new File("big.bin", 1_000);
        dir.add(big).add(new File("small.txt", 1));

        dir.remove(big);

        assertEquals(1, dir.getSizeInBytes());
        assertEquals(1, dir.getChildren().size());
    }
}
