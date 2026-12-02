package designpatterns.structural.facade;

public class ShippingService {
	private int nextTrackingNumber = 1001;

	public String schedule(String sku, int quantity, String address) {
		String trackingId = "TRK-" + nextTrackingNumber++;
		System.out.println("Shipping: " + quantity + " x " + sku + " to " + address + " (" + trackingId + ")");
		return trackingId;
	}
}
