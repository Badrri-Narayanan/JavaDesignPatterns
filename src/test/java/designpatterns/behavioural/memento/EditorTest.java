package designpatterns.behavioural.memento;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EditorTest {

    @Test
    void undoRestoresThePreviousSnapshot() {
        Editor editor = new Editor();
        editor.write("first");
        editor.write("second");

        editor.undo();

        assertEquals("first", editor.getContent());
    }

    @Test
    void undoAfterOneWriteRestoresTheEmptyDocument() {
        Editor editor = new Editor();
        editor.write("only");

        editor.undo();

        assertEquals("", editor.getContent());
    }

    @Test
    void undoWithNothingWrittenIsANoOp() {
        Editor editor = new Editor();

        editor.undo();
        editor.undo();

        assertEquals("", editor.getContent());
    }
}
