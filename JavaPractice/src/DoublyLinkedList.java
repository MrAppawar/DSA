import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DoublyLinkedList {

    private Node head;
    private Node tail;
    private int length;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        length = 0;
    }

    public boolean isEmpty(){
        return length == 0;
    }

    public int size(){
        return length;
    }
    public class Node{
        private int data;
        private Node next;
        private Node previous;
        public Node(int data){
            this.data =  data;
        }
    }

    public Node insertingNodeAtFirst(int value){
      Node newNode = new Node(value);
      if(isEmpty()){
          head = newNode;
          tail = newNode;
      }else{
          head.previous = newNode;
          newNode.next = head;
          head = newNode;
      }
      length++;
      return newNode;
    }

    public Node insertingNodeAtLast(int value){
        Node newNode = new Node(value);
        if(isEmpty()){
            head = newNode;
            tail = newNode;
        }else{
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }
        length++;
        return newNode;
    }
    public void travelForward(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null");
        System.out.println();
    }

    public void travelbackward(){
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.previous;
        }
        System.out.print("null");
        System.out.println();
    }

    public void insertDDl(int val, int position){
        Node newNode = new Node(val);
        this.length++;
        if(isEmpty()){
            head = newNode;
            tail = newNode;
        }else if(position >= size()){
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }else if(position == 0){
            head.previous = newNode;
            newNode.next = head;
            head = newNode;
        }else{
            Node current = head;
            int index = 1;
            while(index < position-1){
              current = current.next;
              index++;
            }
            newNode.next = current.next;
            current.next = newNode;
            newNode.previous = current;
            newNode.next.previous = newNode;
        }
    }

    public void deleteAll(){
        Node temp = head;
        while(temp != null){
            temp.previous = null;
            temp = temp.next;
        }
        head = null;
        tail = null;
    }

    public static void main(String[] args) {

        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insertingNodeAtFirst(100);
        dll.insertingNodeAtFirst(200);
        dll.insertingNodeAtFirst(300);
        dll.insertingNodeAtFirst(400);
        dll.insertingNodeAtLast(500);
        dll.insertDDl(800,9);
        dll.insertDDl(1000,0);
        dll.insertDDl(2000,4);
//        System.out.println(dll.head.next.data);
//        System.out.println(dll.length);
//        System.out.println(dll.tail.previous.data);

//        for(int i=0; i<s.length(); i++){
//            char c = s.charAt(i);
//            int freq = map.getOrDefault(c,0);
//            map.put(c,++freq);
//        }
        dll.travelForward();
        dll.travelbackward();
        System.out.println(dll.size());

        String ip = "welcome to capgemini and capgemini welcome you";
        Map<String, Long> result = Arrays.stream(ip.split(" ")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        String ipstr = "xxmapppssm";

        //Map<Character, Long> charresult = Arrays.asList(ipstr.toCharArray()).stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(result);
        List<String> names = Arrays.asList("ABC", "CAB", "BCA");
        String abc = names.stream().reduce("", (a, b) -> a + b);
        System.out.println(abc);


        char ff = ipstr.charAt(0);
        int actualCount = 0;
        for(int i=0; i<ipstr.length(); i++){
            int count = 0;
            for (int j=i; j<ipstr.length(); j++){
                if(ipstr.charAt(i)==ipstr.charAt(j)){
                    count++;
                }
            }
            if(actualCount<count){
                ff = ipstr.charAt(i);
                actualCount=count;
            }
        }
        System.out.println(ff);
    }
}