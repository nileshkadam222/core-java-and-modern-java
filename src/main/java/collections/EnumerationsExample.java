package collections;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationsExample {

    static void main() {
        Vector v = new Vector();
        for(int i= 0;i< 10; i++){
            v.add(i);
        }
        System.out.println("Vector : " + v);

        Enumeration e = v.elements();
        while (e.hasMoreElements()){
            System.out.println(e.nextElement());
        }

    }
}
