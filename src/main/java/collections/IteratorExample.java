package collections;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class IteratorExample {
    static void main() {
        List<Integer> l = new LinkedList<>();
        l.add(5);
        l.add(4);
        l.add(3);

        System.out.println("Linkedlist : " +  l);

        Iterator it = l.iterator();

        while (it.hasNext()){
            System.out.println(it.next());
        }
    }
}
