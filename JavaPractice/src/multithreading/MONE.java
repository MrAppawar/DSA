package multithreading;

import java.util.*;
import java.util.Collections;

public class MONE implements Comparable<MONE>{
//    abstract void display();

    int rollno;
    String name;
    int age;

//    int count = 0;
    MONE(int rollno,String name,int age){
        this.rollno=rollno;
        this.name=name;
        this.age=age;
    }

    @Override
    public int compareTo(MONE st) {
        System.out.println(name +"::"+ st.name);
//        System.out.println("in compare to passed object:"+ st.name);
        if(age==st.age)
            return 0;
        else if(age>st.age)
            return 1;
        else
            return -1;
    }
//    public int compareTo(MONE st){
//        System.out.println("in compare to :");
//        if(age==st.age)
//            return 0;
//        else if(age>st.age)
//            return 1;
//        else
//            return -1;
//    }


    public static void main(String[] args) {

        List<MONE> al=new ArrayList<>();
        al.add(new MONE(101,"Vijay",23));
        al.add(new MONE(106,"Ajay",27));
        al.add(new MONE(105,"Jai",21));

        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee("Atul" ,25));
        empList.add(new Employee("Ajay" ,26));
        Collections.sort(al);
        Collections.sort(empList,Comparator.comparingInt(Employee::getAge));
        for(Employee st:empList){
            System.out.println(st.name+" "+st.age);
        }

    }


}
//class b extends MONE{
//
//    @Override
//    void display() {
//        System.out.println("displaying from B");
//    }
//}
class Employee{
    String name;
    int age;
     Employee(String s,int a){
        this.name = s;
        this.age = a;
     }

     public int getAge(){
         return age;
     }
}