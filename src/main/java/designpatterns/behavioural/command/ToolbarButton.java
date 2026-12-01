package designpatterns.behavioural.command;

public class ToolbarButton {
	private final String label;
	private final Command command;
	private final CommandHistory history;

	public ToolbarButton(String label, Command command, CommandHistory history) {
		this.label = label;
		this.command = command;
		this.history = history;
	}

	public void click() {
		System.out.println("[" + label + "] clicked");
		command.execute();
		history.push(command);
	}
}
