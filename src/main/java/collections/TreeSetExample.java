package collections;

import java.util.TreeSet;

public class TreeSetExample {

    static void main() {
        TreeSet<Integer> tree = new TreeSet<>();

        tree.add(20);
        tree.add(50);
        tree.add(9);
        tree.add(1);

        System.out.println("Tree : "+ tree);
    }
}
