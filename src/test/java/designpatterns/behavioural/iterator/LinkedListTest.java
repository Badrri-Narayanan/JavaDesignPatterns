package designpatterns.behavioural.iterator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import designpatterns.StdOut;

class LinkedListTest {

    private static <T> List<T> toList(LinkedList<T> list) {
        List<T> items = new ArrayList<>();
        Iterator<T> it = list.getIterator();
        while (it.hasNext()) {
            items.add(it.next());
        }
        return items;
    }

    @Test
    void iteratesInInsertionOrder() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        list.add("c");

        assertEquals(List.of("a", "b", "c"), toList(list));
    }

    @Test
    void popRemovesAndReturnsTheLastElement() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        list.add("c");

        assertEquals("c", list.pop());
        assertEquals(List.of("a", "b"), toList(list));
    }

    @Test
    void popOnSingleElementListEmptiesIt() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");

        assertEquals("a", list.pop());
        assertEquals(List.of(), toList(list));
        assertNull(list.pop());
    }

    @Test
    void printAllIncludesTheLastElement() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");

        assertEquals("List = a b", StdOut.capture(list::printAll).strip());
    }
}
