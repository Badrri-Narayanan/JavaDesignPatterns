package designpatterns.creational.abstractfactory;

public final class AbstractFactoryDemo {

	private AbstractFactoryDemo() {
	}

	public static void main(String[] args) {
		System.out.println("Light theme:");
		System.out.println(new SettingsScreen(new LightThemeFactory()).render());

		System.out.println("\nDark theme:");
		System.out.println(new SettingsScreen(new DarkThemeFactory()).render());
	}
}
