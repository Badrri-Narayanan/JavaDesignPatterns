package designpatterns.creational.abstractfactory;

public class DarkButton implements Button {
	private final String label;

	public DarkButton(String label) {
		this.label = label;
	}

	@Override
	public String render() {
		return "<< " + label + " >>";
	}
}
