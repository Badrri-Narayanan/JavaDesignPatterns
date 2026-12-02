package designpatterns.creational.abstractfactory;

public interface ThemeFactory {
	Button createButton(String label);
	Checkbox createCheckbox(String label);
}
