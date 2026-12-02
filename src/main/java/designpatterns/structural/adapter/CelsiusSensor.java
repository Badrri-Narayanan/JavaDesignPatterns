package designpatterns.structural.adapter;

public class CelsiusSensor implements TemperatureSensor {
	private final String location;
	private final double celsius;

	public CelsiusSensor(String location, double celsius) {
		this.location = location;
		this.celsius = celsius;
	}

	@Override
	public String getLocation() {
		return location;
	}

	@Override
	public double readCelsius() {
		return celsius;
	}
}
