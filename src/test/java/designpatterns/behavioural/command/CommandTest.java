package designpatterns.behavioural.command;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class CommandTest {

    @Test
    void buttonsExecuteTheirConfiguredCommand() {
        Document document = new Document();
        CommandHistory history = new CommandHistory();
        ToolbarButton hello = new ToolbarButton("Hello", new AppendTextCommand(document, "Hello"), history);

        StdOut.capture(() -> {
            hello.click();
            hello.click();
        });

        assertEquals("HelloHello", document.getContent());
    }

    @Test
    void historyUndoesCommandsInReverseOrder() {
        Document document = new Document();
        CommandHistory history = new CommandHistory();
        ToolbarButton append = new ToolbarButton("Append", new AppendTextCommand(document, "abc"), history);
        ToolbarButton clear = new ToolbarButton("Clear", new ClearCommand(document), history);

        StdOut.capture(() -> {
            append.click();
            clear.click();
        });
        assertEquals("", document.getContent());

        history.undo();
        assertEquals("abc", document.getContent());

        history.undo();
        assertEquals("", document.getContent());

        assertEquals("Nothing to undo", StdOut.capture(history::undo).strip());
    }
}
