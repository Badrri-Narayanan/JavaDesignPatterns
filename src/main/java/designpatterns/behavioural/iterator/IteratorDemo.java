package designpatterns.behavioural.iterator;

public final class IteratorDemo {

	private IteratorDemo() {
	}

	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<>();
		list.add("India");
		list.add("Brazil");
		list.add("South Korea");
		printEach(list);

		list.pop();
		printEach(list);
	}

	private static void printEach(LinkedList<String> list) {
		Iterator<String> it = list.getIterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
}
