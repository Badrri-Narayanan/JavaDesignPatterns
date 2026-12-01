package designpatterns.behavioural.command;

public class Document {
	private final StringBuilder content = new StringBuilder();

	public void append(String text) {
		content.append(text);
	}

	public void removeLast(int length) {
		content.setLength(content.length() - length);
	}

	public String getContent() {
		return content.toString();
	}

	public void setContent(String text) {
		content.setLength(0);
		content.append(text);
	}
}
