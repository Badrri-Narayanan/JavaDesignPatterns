package designpatterns.creational.abstractfactory;

public class SettingsScreen {
	private final Button saveButton;
	private final Checkbox notificationsCheckbox;

	public SettingsScreen(ThemeFactory factory) {
		this.saveButton = factory.createButton("Save");
		this.notificationsCheckbox = factory.createCheckbox("Enable notifications");
	}

	public String render() {
		return notificationsCheckbox.render(true) + System.lineSeparator() + saveButton.render();
	}
}
