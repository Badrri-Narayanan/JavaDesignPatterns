package designpatterns.behavioural.chainofresponsibility;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class DocumentHandlerTest {

    private final DocumentHandler chain =
            new SlideshowDocumentHandler(new SpreadsheetDocumentHandler(new TextDocumentHandler(null)));

    private String open(String fileName) {
        return StdOut.capture(() -> chain.openDocument(fileName)).strip();
    }

    @Test
    void eachHandlerOpensItsOwnType() {
        assertEquals("Opening the Slideshow document deck.ppt...", open("deck.ppt"));
        assertEquals("Opening the Spreadsheet document sheet.xlsx...", open("sheet.xlsx"));
        assertEquals("Opening the Text document notes.txt...", open("notes.txt"));
    }

    @Test
    void usesOnlyTheLastExtensionOfADottedName() {
        assertEquals("Opening the Spreadsheet document budget.v2.XLSX...", open("budget.v2.XLSX"));
    }

    @Test
    void reportsFilesNoHandlerSupports() {
        assertEquals("No handler can open README", open("README"));
        assertEquals("No handler can open photo.png", open("photo.png"));
    }
}
