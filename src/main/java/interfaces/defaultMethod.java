package interfaces;

public interface defaultMethod {
    void drive();
    default void honk(){
        System.out.println(square(10));
        System.out.println("Beep");
    }
    static double square(int a){
        return a * a;
    }
}

class drive implements defaultMethod{
    @Override
    public void drive() {
        System.out.println("driving car");
        System.out.println(defaultMethod.square(30));
    }
}

