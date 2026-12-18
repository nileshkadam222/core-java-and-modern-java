package oop;

public class PaasByValueWithNestedObject {

    public static void main(String[] args) {

        Employee e = new Employee();
        e.name = "Nilesh";

        e.address = new Address();
        e.address.city = "Pune";

        update(e);

        System.out.println(e.address.city);
    }

    static void update(Employee emp) {
        emp.address.city = "Mumbai";
    }
}

class Address{
    String city;
}
