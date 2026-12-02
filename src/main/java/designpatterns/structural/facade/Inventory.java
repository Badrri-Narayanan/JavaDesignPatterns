package designpatterns.structural.facade;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
	private final Map<String, Integer> stock = new HashMap<>();
	private final Map<String, Integer> prices = new HashMap<>();

	public void addProduct(String sku, int priceInRupees, int quantity) {
		prices.put(sku, priceInRupees);
		stock.merge(sku, quantity, Integer::sum);
	}

	public boolean isAvailable(String sku, int quantity) {
		return stock.getOrDefault(sku, 0) >= quantity;
	}

	public int priceOf(String sku) {
		Integer price = prices.get(sku);
		if(price == null)
			throw new IllegalArgumentException("Unknown product: " + sku);
		return price;
	}

	public void reserve(String sku, int quantity) {
		if(!isAvailable(sku, quantity))
			throw new IllegalStateException("Not enough stock for " + sku);
		stock.merge(sku, -quantity, Integer::sum);
		System.out.println("Inventory: reserved " + quantity + " x " + sku);
	}

	public void release(String sku, int quantity) {
		stock.merge(sku, quantity, Integer::sum);
		System.out.println("Inventory: released " + quantity + " x " + sku);
	}

	public int stockOf(String sku) {
		return stock.getOrDefault(sku, 0);
	}
}
