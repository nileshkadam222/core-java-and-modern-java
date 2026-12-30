package collections;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Emp implements Comparable{
    private int empId;
    private String empName;
    private int age;

    public Emp(int empId, String empName, int age) {
        this.empId = empId;
        this.empName = empName;
        this.age = age;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public int compareTo(Object o) {
        Emp emp = (Emp) o;
        if(this.getEmpId() == emp.getEmpId()){
            return 0;
        }else if (this.getEmpId()> emp.getEmpId()){
            return 1;
        }else{
            return -1;
        }
    }
}


class Emp1{
    private int empId;
    private String empName;
    private int age;

    public Emp1(int empId, String empName, int age) {
        this.empId = empId;
        this.empName = empName;
        this.age = age;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
public class CollectionSortMethod {

    static void main() {
        Emp e1 = new Emp(1, "Nilesh", 32);
        Emp e2 = new Emp(4, "Yogesh", 29);
        Emp e3 = new Emp(3, "Harshu", 26);
        Emp e4 = new Emp(7, "Pooja", 29);

        List<Emp> empList = new ArrayList<>();
        empList.add(e1);
        empList.add(e2);
        empList.add(e3);
        empList.add(e4);

        Collections.sort(empList);
        printEmp(empList);

        /******************* Comparator*****************************/

        Emp1 e11 = new Emp1(1, "Nilesh", 32);
        Emp1 e12 = new Emp1(4, "Yogesh", 29);
        Emp1 e13 = new Emp1(3, "Harshu", 26);
        Emp1 e14 = new Emp1(7, "Pooja", 29);

        List<Emp1> empList1 = new ArrayList<>();
        empList1.add(e11);
        empList1.add(e12);
        empList1.add(e13);
        empList1.add(e14);


        Collections.sort(empList1, Comparator.comparing(Emp1::getEmpName).thenComparing(Emp1::getAge));
        printEmp1(empList1);

    }

    private static void printEmp(List<Emp> empList){
        System.out.println("----------------- EMP 2: Comparable ------------------");

        for (Emp emp :  empList){
            System.out.println(" Id: "+ emp.getEmpId() + " Name: "+emp.getEmpName()+ " Age: "+ emp.getAge());
        }
    }
    private static void printEmp1(List<Emp1> empList){
        System.out.println("----------------- EMP 2: Comparator ------------------");
        for (Emp1 emp :  empList){
            System.out.println(" Id: "+ emp.getEmpId() + " Name: "+emp.getEmpName()+ " Age: "+ emp.getAge());
        }
    }

}
