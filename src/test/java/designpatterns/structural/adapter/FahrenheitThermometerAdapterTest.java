package designpatterns.structural.adapter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class FahrenheitThermometerAdapterTest {

    @Test
    void convertsReadingsToCelsius() {
        TemperatureSensor freezing = new FahrenheitThermometerAdapter(new ImportedFahrenheitThermometer("Freezer", 32));
        TemperatureSensor boiling = new FahrenheitThermometerAdapter(new ImportedFahrenheitThermometer("Kettle", 212));

        assertEquals(0.0, freezing.readCelsius(), 1e-9);
        assertEquals(100.0, boiling.readCelsius(), 1e-9);
    }

    @Test
    void exposesTheAdapteeRoomAsLocation() {
        TemperatureSensor sensor = new FahrenheitThermometerAdapter(new ImportedFahrenheitThermometer("Lab", 50));

        assertEquals("Lab", sensor.getLocation());
    }

    @Test
    void clientTreatsAdaptedAndNativeSensorsAlike() {
        ClimateMonitor monitor = new ClimateMonitor(List.of(
                new CelsiusSensor("Hall", 20),
                new FahrenheitThermometerAdapter(new ImportedFahrenheitThermometer("Attic", 86))));

        assertEquals(25.0, monitor.averageCelsius(), 1e-9);
    }
}
