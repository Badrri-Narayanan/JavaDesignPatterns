package designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystemNode {
	private final String name;
	private final List<FileSystemNode> children = new ArrayList<>();

	public Directory(String name) {
		this.name = name;
	}

	public Directory add(FileSystemNode node) {
		children.add(node);
		return this;
	}

	public void remove(FileSystemNode node) {
		children.remove(node);
	}

	public List<FileSystemNode> getChildren() {
		return List.copyOf(children);
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public long getSizeInBytes() {
		return children.stream().mapToLong(FileSystemNode::getSizeInBytes).sum();
	}

	@Override
	public int countFiles() {
		return children.stream().mapToInt(FileSystemNode::countFiles).sum();
	}

	@Override
	public List<String> render(String indent) {
		List<String> lines = new ArrayList<>();
		lines.add(indent + name + "/ (" + getSizeInBytes() + " B)");
		for(FileSystemNode child : children) {
			lines.addAll(child.render(indent + "  "));
		}
		return lines;
	}
}
