package designpatterns.behavioural.chainofresponsibility;

public class SlideshowDocumentHandler extends DocumentHandler {

	public SlideshowDocumentHandler(DocumentHandler next) {
		super(next);
	}

	@Override
	public void openDocument(String fileName) {
		if(hasExtension(fileName, "ppt"))
			System.out.println("Opening the Slideshow document " + fileName + "...");
		else
			super.openDocument(fileName);
	}

}
