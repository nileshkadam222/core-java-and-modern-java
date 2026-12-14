package interfaces;

interface TwoInterfaceSameMethod {
 default void hi(){
     System.out.println("you are in interface-1");
 }
}


interface TwoInterfaceSameMethod2 {
    default void hi(){
        System.out.println("you are in interface-2");
    }
}

class TestTwoInterfaceSameMethod implements TwoInterfaceSameMethod, TwoInterfaceSameMethod2{

    @Override
    public void hi() {
        TwoInterfaceSameMethod.super.hi();
    }

    public static void main(String[] args){
        TestTwoInterfaceSameMethod t =new TestTwoInterfaceSameMethod();
        t.hi();
    }
}