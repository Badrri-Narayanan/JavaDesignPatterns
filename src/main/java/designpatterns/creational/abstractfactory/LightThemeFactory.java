package designpatterns.creational.abstractfactory;

public class LightThemeFactory implements ThemeFactory {

	@Override
	public Button createButton(String label) {
		return new LightButton(label);
	}

	@Override
	public Checkbox createCheckbox(String label) {
		return new LightCheckbox(label);
	}
}
