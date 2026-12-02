package designpatterns.structural.adapter;

import java.util.List;

public class ClimateMonitor {
	private final List<TemperatureSensor> sensors;

	public ClimateMonitor(List<TemperatureSensor> sensors) {
		this.sensors = List.copyOf(sensors);
	}

	public double averageCelsius() {
		return sensors.stream().mapToDouble(TemperatureSensor::readCelsius).average().orElse(Double.NaN);
	}

	public void printReport() {
		for(TemperatureSensor sensor : sensors) {
			System.out.println(String.format("%-12s %.1f °C", sensor.getLocation(), sensor.readCelsius()));
		}
		System.out.println(String.format("%-12s %.1f °C", "Average", averageCelsius()));
	}
}
