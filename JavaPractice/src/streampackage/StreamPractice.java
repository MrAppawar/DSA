package streampackage;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamPractice {



    public static void main(String[] args) {

        Employee e = new Employee(1,"ram",30000);
        Employee e1 = new Employee(2,"shyam",20000);
        Employee e2 = new Employee(3,"lakshman",50000);
        Employee e3 = new Employee(4,"krushna",70000);
        Employee e4 = new Employee(5,"madhav",25000);
        Employee e5 = new Employee(6,"mahadev",10000);
        Employee e6 = new Employee(7,"vishnu",30000);

        List<Employee> listEmployee = Arrays.asList(e,e1,e2,e3,e4,e5,e6);
        List<String> listString = new ArrayList<>();
        listString.add("Atul");
        listString.add("aaaa");
        listString.add("ram");
        listString.add("Shyam");
        listString.add("Krushna");
        listString.add("Madhav");

        //Q.create stream pipeline to group a list of strings by their length
        Map<Integer,List<String>>  groupbymethod = listString.stream().collect(Collectors.groupingBy(String::length));
        groupbymethod.forEach((lenght,stringlist) -> {
            System.out.println("lenght"+ lenght);
            stringlist.forEach(s->System.out.println(s));
        } );
        System.out.println("------------------------");
        //write a programme to count each apperance of character in a string
        String ip = "capgemini";
        char[] iparray = ip.toCharArray();
        Map<Character,Long> countappreance = ip.chars().
                mapToObj(m -> (char) m).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        //highest salary
        Optional<Employee> highestsalary = listEmployee.stream().max(Comparator.comparingLong(Employee::getSalary));
        System.out.println(highestsalary.get().getName());
        Employee highestsalary1 = listEmployee.stream().
                sorted(Comparator.comparingLong(Employee::getSalary).reversed()).findFirst().get();
        System.out.println("Sortedmethod : "+highestsalary1.getName());

        //lowest salary
        Optional<Employee> lowestsalary = listEmployee.stream().min(Comparator.comparingLong(Employee::getSalary));
        System.out.println("low"+lowestsalary.get().getName());

        //average
        List<Integer> listNumber= Arrays.asList(2,4,10,20,30,70,90);
        double avg = listNumber.stream().filter(n-> n>10).mapToInt(Integer::intValue).average().getAsDouble();
        System.out.println(avg);

        //list of string -> single string with comma
        String singleString = String.valueOf(listString.stream().reduce((ans, s)->ans+","+s));
        Optional<String> singleString1 = listString.stream().reduce((ans, s)->ans+","+s);
        System.out.println(singleString);
        System.out.println(singleString1);
        System.out.println(String.join(",",listString));
        String singleStringbyJoining = listString.stream().collect(Collectors.joining(","));
        System.out.println(singleStringbyJoining);

        //string key value length (map)
        listString.stream().collect(Collectors.toMap(str -> str,str -> str.length())).entrySet().forEach((k)->{
            System.out.println(k.getKey()+":"+k.getValue());
        });
        System.out.println("------------");
        listString.stream().collect(Collectors.toMap(str -> str,str -> str.length())).forEach((k,v)->{
            System.out.println(k+":"+v);
        });

        //write a programme to flatten a list of list of integer int list integer
        List<Integer> l1= Arrays.asList(1,2,3,4,5);
        List<Integer> l2= Arrays.asList(4,5,67,99);
        List<Integer> l3= Arrays.asList(90,70,80,30,27);
        List<Integer> l4= Arrays.asList(11,22,33,44,55);

        Set<Integer> l11 = Stream.concat(l1.stream(),l2.stream()).collect(Collectors.toSet());

        List<List<Integer>> listlistinteger = Arrays.asList(l1,l2,l3,l4);

        //flatten the list of list
        List<Integer> l1l2l3l4 = listlistinteger.stream().
                flatMap(List::stream).collect(Collectors.toList());

        int xx = l1.stream().map(n-> n*n).mapToInt(Integer::intValue).sum();
        System.out.println(xx);
        List<Integer> skipList= Arrays.asList(11,22,33,44,55,66,7,99,00,45,43,2);
        System.out.println("xxx");
        skipList.stream().skip(5).forEach(System.out::println);

        System.out.println("xxx");
        //infinite sequence of random number --Stream<Integer> infiniteSequence =
        Random random=new Random();
        Stream.generate(random::nextInt).limit(10).forEach(System.out::println);

        System.out.println("xxx");
        List<Integer> ln = listString.stream().map(s-> s.length()).collect(Collectors.toList());
        ln.forEach(System.out::println);

        System.out.println("xxx");
        Optional<Integer> val = l2.stream().reduce((ans,n)-> ans*n);
        int product = l2.stream().reduce(1,(a,b)-> a*b);
        System.out.println(val.get());
        System.out.println(product);

        System.out.println("xxx");
        List<String> strList = Arrays.asList("ram","sita",null,"hanuman",null);
        strList.stream().filter(s-> s != null).forEach(System.out::println);
        strList.stream().filter(s-> s != null).sorted().collect(Collectors.toList()).forEach(System.out::println);
//        Collections.sort(strList);
        System.out.println("xxx");
        System.out.println(strList);

        System.out.println("xxx");
        List<Integer> evenOddPartition= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Map<Boolean,List<Integer>> evenodd = evenOddPartition.stream().
                collect(Collectors.partitioningBy(x->x%2==0,Collectors.toList()));
        evenodd.entrySet().stream().forEach(entry ->{
        if (Boolean.TRUE.equals(entry.getKey())) {
            System.out.println("even ::" + entry.getValue());
        } else {
            System.out.println("odd ::" + entry.getValue());
        }
        });

        Map<Boolean,Integer> evenoddSum = evenOddPartition.stream().
                collect(Collectors.partitioningBy(x->x%2==0,Collectors.summingInt(Integer::intValue)));
        evenoddSum.entrySet().forEach(l-> {
            if(Boolean.TRUE==l.getKey()){
                System.out.println("evenSum ::"+l.getValue());
            }else{
                System.out.println("oddSum ::"+l.getValue());
            }
        });
    }
}
