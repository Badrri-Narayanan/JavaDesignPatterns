package designpatterns.behavioural.iterator;

public interface Iterator<T> {
	T next();
	boolean hasNext();
}
