package designpatterns.structural.adapter;

/**
 * Stands in for a third-party class whose interface we cannot change.
 */
public class ImportedFahrenheitThermometer {
	private final String roomId;
	private final double fahrenheit;

	public ImportedFahrenheitThermometer(String roomId, double fahrenheit) {
		this.roomId = roomId;
		this.fahrenheit = fahrenheit;
	}

	public String roomId() {
		return roomId;
	}

	public double getTemperatureInFahrenheit() {
		return fahrenheit;
	}
}
