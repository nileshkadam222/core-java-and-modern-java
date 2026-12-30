package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListOperation {
    static void main() {
        List list = new ArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("List : " +  list);
        list.remove(30);
        System.out.println("List after remove : " +  list);

    }
}
