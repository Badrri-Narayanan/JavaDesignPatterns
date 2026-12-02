package designpatterns.behavioural.memento;

import java.util.Stack;

import designpatterns.behavioural.memento.TextArea.Memento;

public class Editor {
	private Stack<Memento> history;
	private TextArea textArea;
	
	public Editor() {
		history = new Stack<>();
		textArea = new TextArea();
		history.push(textArea.takeSnapshot());
	}
	
	public void write(String text) {
		textArea.setText(text);
		history.add(textArea.takeSnapshot());
	}
	
	public void undo() {
		if(history.size() <= 1) {
			System.out.println("Nothing to undo");
			return;
		}
		System.out.println("Undoing...");
		history.pop();
		textArea.restore(history.peek());
	}
	
	public String getContent() {
		return textArea.getText();
	}
}
