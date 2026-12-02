package designpatterns.creational.abstractfactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.Test;

class ThemeFactoryTest {

    @Test
    void lightFactoryCreatesOnlyLightWidgets() {
        ThemeFactory factory = new LightThemeFactory();

        assertInstanceOf(LightButton.class, factory.createButton("OK"));
        assertInstanceOf(LightCheckbox.class, factory.createCheckbox("Remember me"));
    }

    @Test
    void darkFactoryCreatesOnlyDarkWidgets() {
        ThemeFactory factory = new DarkThemeFactory();

        assertInstanceOf(DarkButton.class, factory.createButton("OK"));
        assertInstanceOf(DarkCheckbox.class, factory.createCheckbox("Remember me"));
    }

    @Test
    void clientRendersConsistentlyWithWhicheverFamilyItIsGiven() {
        String nl = System.lineSeparator();

        assertEquals("[x] Enable notifications" + nl + "[ Save ]", new SettingsScreen(new LightThemeFactory()).render());
        assertEquals("(*) Enable notifications" + nl + "<< Save >>", new SettingsScreen(new DarkThemeFactory()).render());
    }
}
