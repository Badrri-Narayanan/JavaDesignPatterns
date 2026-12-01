package designpatterns.behavioural.command;

public class AppendTextCommand implements Command {
	private final Document document;
	private final String text;

	public AppendTextCommand(Document document, String text) {
		this.document = document;
		this.text = text;
	}

	@Override
	public void execute() {
		document.append(text);
	}

	@Override
	public void undo() {
		document.removeLast(text.length());
	}
}
