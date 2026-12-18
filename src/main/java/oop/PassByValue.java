package oop;

class Employee {
    String name;
    Address address;
}

public class PassByValue {

    static void change(Employee emp) {

        emp = new Employee();
        emp.name = "Rahul";
    }

    public static void main(String[] args) {

        Employee e = new Employee();
        e.name = "Nilesh";

        change(e);

        System.out.println(e.name);
    }
}