package designpatterns.creational.abstractfactory;

public class DarkCheckbox implements Checkbox {
	private final String label;

	public DarkCheckbox(String label) {
		this.label = label;
	}

	@Override
	public String render(boolean checked) {
		return (checked ? "(*) " : "( ) ") + label;
	}
}
