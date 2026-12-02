package designpatterns.behavioural.command;

public final class CommandDemo {

	private CommandDemo() {
	}

	public static void main(String[] args) {
		Document letter = new Document();
		CommandHistory history = new CommandHistory();

		ToolbarButton greet = new ToolbarButton("Insert greeting", new AppendTextCommand(letter, "Dear team, "), history);
		ToolbarButton sign = new ToolbarButton("Insert signature", new AppendTextCommand(letter, "Regards"), history);
		ToolbarButton clear = new ToolbarButton("Clear", new ClearCommand(letter), history);

		greet.click();
		sign.click();
		System.out.println("Document: " + letter.getContent());

		clear.click();
		System.out.println("Document: " + letter.getContent());

		history.undo();
		System.out.println("After undo: " + letter.getContent());
		history.undo();
		System.out.println("After undo: " + letter.getContent());
	}
}
