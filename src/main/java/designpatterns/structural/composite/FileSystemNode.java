package designpatterns.structural.composite;

import java.util.List;

public interface FileSystemNode {
	String getName();
	long getSizeInBytes();
	int countFiles();
	List<String> render(String indent);
}
