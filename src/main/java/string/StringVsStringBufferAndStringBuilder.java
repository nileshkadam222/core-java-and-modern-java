package string;

public class StringVsStringBufferAndStringBuilder {

    static void main() throws InterruptedException {
        /* Mutablity
        *
        * String are InMutable which means one  we create a object it will never change their object.
        * StringBuffer and StringBuilder are mutuable
        * */
        String s1= "Hello";
        String s4= s1.concat("World");

        StringBuffer s2 = new StringBuffer("Hello");
        s2.append("World");

        StringBuilder s3 = new StringBuilder("Hello");
        s3.append("World");

        System.out.println("S1 : " + s1 );
        System.out.println("s2 : " +s4);
        System.out.println("S2 : " + s2 );
        System.out.println("s3 : " +s3);


        // Thread safty
//        StringBuilder s7= new StringBuilder();
        StringBuffer s7= new StringBuffer();


        Thread t1 = new Thread(()-> {
           for(int i=0; i< 1000;i++){
               s7.append("a");
           }
        });


        Thread t2 = new Thread(()-> {
            for(int i=0; i< 1000;i++){
                s7.append("a");
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Length"  + s7.length());

    }

}
