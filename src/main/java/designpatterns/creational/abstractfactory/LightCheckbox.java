package designpatterns.creational.abstractfactory;

public class LightCheckbox implements Checkbox {
	private final String label;

	public LightCheckbox(String label) {
		this.label = label;
	}

	@Override
	public String render(boolean checked) {
		return (checked ? "[x] " : "[ ] ") + label;
	}
}
