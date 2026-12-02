package designpatterns.creational.abstractfactory;

public class LightButton implements Button {
	private final String label;

	public LightButton(String label) {
		this.label = label;
	}

	@Override
	public String render() {
		return "[ " + label + " ]";
	}
}
