package Day_15.Collections;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {
    public static void main(String[] args) {
        List<Integer> ll = new LinkedList<>();
        ll.add(15);
        ll.addFirst(5);
        ll.add(1,10);
        ll.addAll(Arrays.asList(20,30,40,50));
        System.out.println(ll);
        System.out.println(ll.removeFirst());
        System.out.println(ll.removeLast());
        System.out.println(ll.remove(1));
        System.out.println(ll.getFirst());
        System.out.println(ll.getLast());
    }
}
