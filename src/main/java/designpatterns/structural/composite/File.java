package designpatterns.structural.composite;

import java.util.List;

public class File implements FileSystemNode {
	private final String name;
	private final long sizeInBytes;

	public File(String name, long sizeInBytes) {
		this.name = name;
		this.sizeInBytes = sizeInBytes;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public long getSizeInBytes() {
		return sizeInBytes;
	}

	@Override
	public int countFiles() {
		return 1;
	}

	@Override
	public List<String> render(String indent) {
		return List.of(indent + name + " (" + sizeInBytes + " B)");
	}
}
