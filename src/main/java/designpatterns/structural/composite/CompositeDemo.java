package designpatterns.structural.composite;

public final class CompositeDemo {

	private CompositeDemo() {
	}

	public static void main(String[] args) {
		Directory project = new Directory("project")
				.add(new File("README.md", 1_200))
				.add(new File("pom.xml", 900))
				.add(new Directory("src")
						.add(new File("App.java", 2_400))
						.add(new Directory("util")
								.add(new File("Strings.java", 800))));

		project.render("").forEach(System.out::println);
		System.out.println("Files: " + project.countFiles() + ", total size: " + project.getSizeInBytes() + " B");
	}
}
