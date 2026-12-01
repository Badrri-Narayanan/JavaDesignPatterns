package designpatterns.behavioural.chainofresponsibility;

import java.util.Locale;

public abstract class DocumentHandler {
	private final DocumentHandler next;

	protected DocumentHandler(DocumentHandler next) {
		this.next = next;
	}

	public void openDocument(String fileName) {
		if(next != null) {
			next.openDocument(fileName);
		} else {
			System.out.println("No handler can open " + fileName);
		}
	}

	protected static boolean hasExtension(String fileName, String extension) {
		return fileName.toLowerCase(Locale.ROOT).endsWith("." + extension);
	}
}
