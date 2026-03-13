package linkedlist;

import java.util.LinkedList;
import java.util.List;

public class ReverseLinkedList {
    static void main(String[] args) {
        LinkedList<Integer> lin = new LinkedList<>();
        lin.add(1);
        lin.add(2);
        lin.add(5);
        LinkedList<Integer> l11 = new LinkedList<>();
        lin.descendingIterator().forEachRemaining(l11::add);
        System.out.println(l11);

    }
}
