package designpatterns.creational.builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Pizza {
	public enum Size { SMALL, MEDIUM, LARGE }
	public enum Crust { THIN, REGULAR, CHEESE_BURST }

	private final Size size;
	private final Crust crust;
	private final List<String> toppings;
	private final boolean extraCheese;

	private Pizza(Builder builder) {
		this.size = builder.size;
		this.crust = builder.crust;
		this.toppings = List.copyOf(builder.toppings);
		this.extraCheese = builder.extraCheese;
	}

	public static Builder builder(Size size) {
		return new Builder(size);
	}

	public Size getSize() {
		return size;
	}

	public Crust getCrust() {
		return crust;
	}

	public List<String> getToppings() {
		return toppings;
	}

	public boolean hasExtraCheese() {
		return extraCheese;
	}

	@Override
	public String toString() {
		return size + " " + crust + " crust pizza with " + (toppings.isEmpty() ? "no toppings" : String.join(", ", toppings))
				+ (extraCheese ? " and extra cheese" : "");
	}

	public static final class Builder {
		private static final int MAX_TOPPINGS = 5;

		private final Size size;
		private Crust crust = Crust.REGULAR;
		private final List<String> toppings = new ArrayList<>();
		private boolean extraCheese = false;

		private Builder(Size size) {
			this.size = Objects.requireNonNull(size, "size");
		}

		public Builder crust(Crust crust) {
			this.crust = Objects.requireNonNull(crust, "crust");
			return this;
		}

		public Builder topping(String topping) {
			toppings.add(topping);
			return this;
		}

		public Builder extraCheese() {
			this.extraCheese = true;
			return this;
		}

		public Pizza build() {
			if(toppings.size() > MAX_TOPPINGS)
				throw new IllegalStateException("A pizza can have at most " + MAX_TOPPINGS + " toppings");
			if(crust == Crust.CHEESE_BURST && size == Size.SMALL)
				throw new IllegalStateException("Cheese burst crust is not available for small pizzas");
			return new Pizza(this);
		}
	}
}
