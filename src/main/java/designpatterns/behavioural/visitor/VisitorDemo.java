package designpatterns.behavioural.visitor;

public final class VisitorDemo {

	private VisitorDemo() {
	}

	public static void main(String[] args) {
		ComputerPart computer = new Computer();
		computer.accept(new ComputerPartDisplayVisitor());
	}
}
