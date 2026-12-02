package designpatterns.creational.abstractfactory;

public class DarkThemeFactory implements ThemeFactory {

	@Override
	public Button createButton(String label) {
		return new DarkButton(label);
	}

	@Override
	public Checkbox createCheckbox(String label) {
		return new DarkCheckbox(label);
	}
}
