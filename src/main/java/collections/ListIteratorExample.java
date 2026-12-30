package collections;

import java.util.*;

public class ListIteratorExample {
    static void main() {
        List<Integer> l = new LinkedList<>();
        l.add(5);
        l.add(4);
        l.add(3);

        Set<String> set = new LinkedHashSet<>();

        System.out.println("Linkedlist : " +  l);

        ListIterator it = l.listIterator();

        while (it.hasNext()){
            System.out.println("ele next:"+  it.next());
        }
    }
}
