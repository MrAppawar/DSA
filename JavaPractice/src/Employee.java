import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Employee {

//    private int id;
    private double salary;

    private String name;

    public Employee(double salary, String name) {
        this.salary = salary;
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void main(String[] args) {

        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee(5000,"Ajay"));
        empList.add(new Employee(3000,"Amol"));
        empList.add(new Employee(4000,"Sai"));
        empList.add(new Employee(2000,"Ajay1"));
        empList.add(new Employee(1000,"Ajay2"));

//        Optional<Employee> thirdHighestEmp = empList.stream().
//                sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
//                .skip(2).findFirst();
//
//        System.out.println(thirdHighestEmp.get().getName());
//        System.out.println(thirdHighestEmp.get().getSalary());

        //
        int val = 12345;

//        val.toString()
        String valString = String.valueOf(val);
//        valString.chars().mapToObj(c-> cha)
    }
}
