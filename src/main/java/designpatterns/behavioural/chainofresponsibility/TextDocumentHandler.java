package designpatterns.behavioural.chainofresponsibility;

public class TextDocumentHandler extends DocumentHandler {

	public TextDocumentHandler(DocumentHandler next) {
		super(next);
	}

	@Override
	public void openDocument(String fileName) {
		if(hasExtension(fileName, "txt"))
			System.out.println("Opening the Text document " + fileName + "...");
		else
			super.openDocument(fileName);
	}

}
