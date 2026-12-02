package designpatterns.structural.proxy;

import java.util.List;

public final class ProxyDemo {

	private ProxyDemo() {
	}

	public static void main(String[] args) {
		List<Image> gallery = List.of(
				new LazyImageProxy("beach.png"),
				new LazyImageProxy("mountains.png"),
				new LazyImageProxy("temple.png"));
		System.out.println("Gallery opened with " + gallery.size() + " images; nothing loaded yet.");

		gallery.get(1).display();
		gallery.get(1).display();

		for(Image image : gallery) {
			System.out.println(image.getFileName() + " loaded: " + ((LazyImageProxy) image).isLoaded());
		}
	}
}
