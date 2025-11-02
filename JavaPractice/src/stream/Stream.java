package stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Stream {

    public static void main(String[] args) {

        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee(1, "abc", 28, 123, "F", "HR", "Blore", 2020));
        empList.add(new Employee(2, "xyz", 29,   120, "F", "HR", "Hyderabad", 2015));
        empList.add(new Employee(3, "efg", 30, 115, "M", "HR", "Chennai", 2014));
        empList.add(new Employee(4, "def", 32, 125, "F", "HR", "Chennai", 2013));
        empList.add(new Employee(5, "ijk", 22, 150, "F", "IT", "Noida", 2013));
        empList.add(new Employee(6, "mno", 27, 140, "M", "IT", "Gurugram", 2017));
        empList.add(new Employee(7, "uvw", 26, 130, "F", "IT", "Pune", 2016));
        empList.add(new Employee(8, "pqr", 23, 145, "M", "IT", "Trivandam", 2015));
        empList.add(new Employee(9, "stv", 25, 160, "M", "IT", "Blore", 2010));


//        Sort the employees salary in each department in descending order
        Map<String,List<Employee>> mapDepSalary = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDeptName,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list ->list.stream()
                                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).
                                        collect(Collectors.toList())
                        )));
//Sort the employees salary in each department in descending order
        Map<String,List<Employee>> mapAscending = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDeptName,
                        Collectors.collectingAndThen(Collectors.toList(),
                                list -> list.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).
                                        collect(Collectors.toList())
                                )));
//        . Print list of employee’s second highest record based on department
        Map<String,Employee> secondHighestSalaryDep = empList.stream().collect(Collectors.groupingBy(Employee::getDeptName,
                Collectors.collectingAndThen(Collectors.toList(),
                        list -> list.stream()
                                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).
                                skip(1).findFirst().get()
                        )
                ));
        secondHighestSalaryDep.entrySet().forEach((k) -> {
            System.out.println(k.getKey()+" :: "+k.getValue().getName() + " :: "+k.getValue().getSalary());
        });
//        31. Highest salary based on department.
        Map<String,Employee> highestSalaryDep = empList.stream().collect(Collectors.groupingBy(Employee::getDeptName,
                Collectors.collectingAndThen(Collectors.toList(),list ->
                        list.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).
                        findFirst().get())
        ));
        highestSalaryDep.entrySet().forEach((k) -> {
            System.out.println(k.getKey()+" :: "+k.getValue().getName() + " :: "+k.getValue().getSalary());
        });

//        Sort the employees salary in the organisation in descending order.
        empList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).toList().forEach(System.out::println);

//        . Find lowest paid salary in the MaleFemale in the organisation.
        Map<String,Employee> mfLowestSalary = empList.stream().collect(Collectors.groupingBy(Employee::getGender,
                Collectors.collectingAndThen(Collectors.toList(),list ->
                        list.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).
                                findFirst().get())
        ));
        mfLowestSalary.entrySet().forEach((k) -> {
            System.out.println(k.getKey()+" :: "+k.getValue().getName() + " :: "+k.getValue().getSalary());
        });

//        Find highest paid salary in the organisation based on gender.
        Map<String, Optional<Employee>> highestSalaryGender = empList.stream().collect(Collectors.groupingBy(Employee::getGender,
                Collectors.maxBy((t1, t2) -> (int) (t1.getSalary() - t2.getSalary()))));
        System.out.println(":::::::::::::::::::");
        highestSalaryGender.entrySet().forEach((k) -> {
            System.out.println(k.getKey()+" :: "+k.getValue().get().getName() + " :: "+k.getValue().get().getSalary());
        });

        // Nth Highest salary. and lowest Salary
        int n =5;
        Employee e = empList.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).skip(n-1).findFirst().get();


        //Print Average salary of each department.
        Map<String,Double> avgSalaryDept = empList.stream().
                collect(Collectors.groupingBy(Employee::getDeptName,
                        Collectors.averagingDouble(Employee::getSalary)
                        ));
        System.out.println(":::::::::::::::::::");
        avgSalaryDept.entrySet().forEach(k->{
            System.out.println(k.getKey()+" => "+k.getValue());
        });

        //Print average and total salary of the organization.
        DoubleSummaryStatistics dss = empList.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
        System.out.println("avg :" + dss.getAverage());
        System.out.println("count :" + dss.getCount());
        System.out.println("min :" + dss.getMin());
        System.out.println("max :" + dss.getMax());
        System.out.println("sum :" + dss.getSum());
        System.out.println(":::::::::::::::::::");

//        Sorting a Stream by age and name fields.
        List<Employee> sortByAgeName = empList.stream().
                sorted(Comparator.comparing(Employee::getAge).
                        thenComparing(Employee::getName)).toList();
        sortByAgeName.forEach(System.out::println);

//      Find the department which has the highest number of employees.
        Optional<Map.Entry<String, Long>> employeeCountInDepartmentMap = empList.stream().
                collect(Collectors.groupingBy(Employee::getDeptName,Collectors.counting())).
                entrySet().stream().max(Map.Entry.comparingByValue());
        System.out.println(employeeCountInDepartmentMap.get());
        System.out.println(":::::::::::::::::::");

//        16. Find all employees who lives in ‘Blore’ city, sort them by their name and print the names of employees.
        empList.stream().filter(f->f.getCity().equals("Blore")).
                sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
        System.out.println(":::::::::::::::::::");

//        Find the department names that these employees work for, where the number of employees in the department is over 3.
        empList.stream().collect(Collectors.groupingBy(Employee::getDeptName,
                Collectors.counting()
                )).entrySet().stream().filter(entry->entry.getValue()>4).forEach(System.out::println);

//        empList.stream().mapToInt(e-> e.getAge()*e.getId()).


        //Stream Api 23 may
        List<String> names = Arrays.asList("John", "Alice", "Bob", "Jane");
        Map<Integer, Long> countByNameLength = names
                .stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println(countByNameLength);

        //longest String
        List<String> strings = Arrays
                .asList("apple", "banana", "cherry", "date", "grapefruit");
        Optional<String> longestString = strings.stream().max(Comparator.comparingInt(String::length));
        System.out.println(longestString);

        //sort the given List<Strign>
        List<String> s11 = Arrays
                .asList("apple", "banana", "cherry", "date", "grapefruit");
        s11.sort((s1,s2)->s2.compareTo(s1));
        System.out.println(s11);

        //Given a list of integers, find out all the numbers starting with 1 using Stream functions?
        List<Integer> withOne =  Arrays.asList(1,22,11,17,18,120,395647,34,41);
        List<Integer>  withOneAns=withOne.stream().filter(x -> x.toString().startsWith("1")).toList();
        System.out.println(withOneAns);

        //How to find duplicate elements in a given integers list in java using Stream functions?
        List<Integer> dupli =  Arrays.asList(1,22,11,17,18,120,395647,34,41,1,22,11);
        Set<Integer> setDupli = new HashSet<>();
        dupli.stream().filter(x -> !setDupli.add(x)).forEach(System.out::println);
        //distinct -> also give only unique element

        //Given a list of integers, find the maximum value element present in it using Stream functions?
        System.out.println(withOne.stream().max(Integer::compare).get());

        // Given a String, find the first non-repeated character in it using Stream functions?
        String input = "Java articles are Awesome";
        char repe  = input.chars().mapToObj(c-> (char) c).
                collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() == 1).map(key -> key.getKey()).findFirst().orElse('0');
        System.out.println(repe);

        //Given a String, find the first repeated character in it using Stream functions?
        char repe1  = input.chars().mapToObj(c-> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1).map(key -> key.getKey()).findFirst().orElse('0');
        System.out.println(repe1);

        // sort a integer list in decending oredr
        System.out.println(";;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;sorting;;;;;;;;;;;;");
        withOne.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        //Given an integer array nums, return true if any value appears at least
        // twice in the array, and return false if every element is distinct.
        Set<Integer> seen = new HashSet<>();
        List<Integer> dupli11 =  Arrays.asList(1,22,11,17,18,120);
        System.out.println(dupli11.stream().anyMatch(x->!seen.add(x)));

        //to concat two stream
//        List<String> character1 = Arrays.asList("a","b","c");
//        List<String> character2 = Arrays.asList("d","e","f");
//        Stream abcdef = Stream.concat(character2.stream(),character1.stream());

        //How to use map to convert object into Uppercase in Java 8?
        strings.stream().map(String::toUpperCase).forEach(System.out::println);


        //Write a Java 8 program to find the second highest number in a list of integers.
        int x = dupli11.stream().sorted((a,b)->b-a).skip(1).findFirst().orElse(null);
        int xx = dupli11.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        dupli11.sort(Comparator.naturalOrder()); //collections
        System.out.println(x +" "+xx);

//        Collections collections

        
    }
}
