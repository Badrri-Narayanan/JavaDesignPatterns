package designpatterns.behavioural.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {
	private final Deque<Command> executed = new ArrayDeque<>();

	public void push(Command command) {
		executed.push(command);
	}

	public void undo() {
		if(executed.isEmpty()) {
			System.out.println("Nothing to undo");
			return;
		}
		executed.pop().undo();
	}
}
