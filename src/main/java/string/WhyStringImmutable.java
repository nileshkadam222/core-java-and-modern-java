package string;

public class WhyStringImmutable {

    static void main(String[] args) {
        String s1= "Nilesh";
        String s2= "Nilesh";
        s1 = "Nilesh Kadam";

        System.out.println("S1 : "+ s1);
        System.out.println("s2: "+s2);

        System.out.println(s1== s2);
    }
}
