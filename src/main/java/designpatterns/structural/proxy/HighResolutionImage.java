package designpatterns.structural.proxy;

public class HighResolutionImage implements Image {
	private final String fileName;

	public HighResolutionImage(String fileName) {
		this.fileName = fileName;
		loadFromDisk();
	}

	private void loadFromDisk() {
		System.out.println("Loading " + fileName + " from disk (slow)...");
	}

	@Override
	public String getFileName() {
		return fileName;
	}

	@Override
	public void display() {
		System.out.println("Displaying " + fileName);
	}
}
