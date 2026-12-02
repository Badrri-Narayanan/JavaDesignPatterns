package designpatterns.creational.singleton;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class AppConfiguration {
	private final Map<String, String> settings = new ConcurrentHashMap<>();

	private AppConfiguration() {
		settings.put("app.name", "Design Patterns Catalog");
		settings.put("log.level", "INFO");
	}

	/**
	 * The JVM initialises Holder only on first access and does so exactly once, which makes this
	 * lazy and thread-safe without explicit locking.
	 */
	private static final class Holder {
		private static final AppConfiguration INSTANCE = new AppConfiguration();
	}

	public static AppConfiguration getInstance() {
		return Holder.INSTANCE;
	}

	public Optional<String> get(String key) {
		return Optional.ofNullable(settings.get(key));
	}

	public void set(String key, String value) {
		settings.put(key, value);
	}

	@Override
	public String toString() {
		return "AppConfiguration" + settings;
	}
}
