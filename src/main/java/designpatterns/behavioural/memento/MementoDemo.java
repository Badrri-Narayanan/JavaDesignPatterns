package designpatterns.behavioural.memento;

public final class MementoDemo {

	private MementoDemo() {
	}

	public static void main(String[] args) {
		Editor editor = new Editor();
		editor.write("Hello");
		editor.write("Hello, World");
		editor.write("Hello, World!!!");
		System.out.println("Current: " + editor.getContent());

		editor.undo();
		System.out.println("Current: " + editor.getContent());

		editor.undo();
		System.out.println("Current: " + editor.getContent());
	}
}
