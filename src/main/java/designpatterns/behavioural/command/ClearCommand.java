package designpatterns.behavioural.command;

public class ClearCommand implements Command {
	private final Document document;
	private String previousContent = "";

	public ClearCommand(Document document) {
		this.document = document;
	}

	@Override
	public void execute() {
		previousContent = document.getContent();
		document.setContent("");
	}

	@Override
	public void undo() {
		document.setContent(previousContent);
	}
}
