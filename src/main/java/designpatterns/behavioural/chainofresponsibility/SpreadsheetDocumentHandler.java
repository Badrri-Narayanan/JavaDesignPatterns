package designpatterns.behavioural.chainofresponsibility;

public class SpreadsheetDocumentHandler extends DocumentHandler {

	public SpreadsheetDocumentHandler(DocumentHandler next) {
		super(next);
	}

	@Override
	public void openDocument(String fileName) {
		if(hasExtension(fileName, "xlsx"))
			System.out.println("Opening the Spreadsheet document " + fileName + "...");
		else
			super.openDocument(fileName);
	}

}
