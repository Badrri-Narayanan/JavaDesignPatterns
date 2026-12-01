package designpatterns.behavioural.chainofresponsibility;

public final class ChainOfResponsibilityDemo {

	private ChainOfResponsibilityDemo() {
	}

	public static void main(String[] args) {
		DocumentHandler documentHandler = new SlideshowDocumentHandler(
				new SpreadsheetDocumentHandler(new TextDocumentHandler(null)));

		documentHandler.openDocument("budget.v2.xlsx");
		documentHandler.openDocument("notes.txt");
		documentHandler.openDocument("README");
	}
}
