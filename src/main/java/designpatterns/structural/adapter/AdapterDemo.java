package designpatterns.structural.adapter;

import java.util.List;

public final class AdapterDemo {

	private AdapterDemo() {
	}

	public static void main(String[] args) {
		ImportedFahrenheitThermometer serverRoom = new ImportedFahrenheitThermometer("Server room", 68);

		ClimateMonitor monitor = new ClimateMonitor(List.of(
				new CelsiusSensor("Living room", 26.5),
				new CelsiusSensor("Kitchen", 29),
				new FahrenheitThermometerAdapter(serverRoom)));

		monitor.printReport();
	}
}
