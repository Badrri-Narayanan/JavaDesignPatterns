package designpatterns.structural.adapter;

public class FahrenheitThermometerAdapter implements TemperatureSensor {
	private final ImportedFahrenheitThermometer thermometer;

	public FahrenheitThermometerAdapter(ImportedFahrenheitThermometer thermometer) {
		this.thermometer = thermometer;
	}

	@Override
	public String getLocation() {
		return thermometer.roomId();
	}

	@Override
	public double readCelsius() {
		return (thermometer.getTemperatureInFahrenheit() - 32) * 5 / 9;
	}
}
