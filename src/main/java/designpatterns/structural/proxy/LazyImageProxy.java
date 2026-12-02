package designpatterns.structural.proxy;

public class LazyImageProxy implements Image {
	private final String fileName;
	private HighResolutionImage realImage;

	public LazyImageProxy(String fileName) {
		this.fileName = fileName;
	}

	@Override
	public String getFileName() {
		return fileName;
	}

	@Override
	public void display() {
		if(realImage == null) {
			realImage = new HighResolutionImage(fileName);
		}
		realImage.display();
	}

	public boolean isLoaded() {
		return realImage != null;
	}
}
