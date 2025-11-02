import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;

public class LL {

    private Node head;
    private Node tail;

//    private int size;
//    public LL(){
//       this.size = 0;
//    }
    private static class Node{
         private int val;
         private Node next;
         Node(int val){
            this.val = val;
        }
          Node(int val,Node next){
            this.val = val;
            this.next = next;
         }
//        public void insertingAtFirst(int val){
//             Node node = new Node(val);
//             node.next = head;
//             head = node;
//             if(tail == null){
//                 tail = head;
//             }
//             size += 1;
//        }
    }
    //travessing the Singly Linked List
    public static void traversingSLL(LL l){
        Node temp = l.head;
        while(temp != null){
            System.out.print(temp.val + "-->");
            temp = temp.next;
        }
        System.out.print("null");
        System.out.println();
    }
    //Size of Singly Linked List
    public  int sizeOfLL(){
        if(head == null){
            return 0;
        }
        if(head == tail){
            return 1;
        }
        int count =  0;
        Node temp = head;
        while(temp != null){
            count++;
            temp = temp.next;
        }
       return count;
    }
    //inserting elemnt in SLL at firstIndex
    public Node insertAtFirst(int elementVal){
        Node element = new Node(elementVal);
        element.next = head;
        head = element;
        return head;
    }
    //inserting element in SLL at lastIndex
    public void insertAtLast(int elementVal){
        Node element = new Node(elementVal);
        if(head == null){
            head = element;
            return;
        }
        Node temp = head;
        while(null != temp.next){
            temp = temp.next;
        }
        temp.next = element;
    }

    //insertint Element At Specific position
    public void insertAtPosition(int elementVal, int position){
        Node element = new Node(elementVal);
        if(position == 1){
            element.next = head;
            head = element;
        }else{
            Node currentNode = head;
            int count = 1;
            while(count < position-1){
                currentNode = currentNode.next;
                count++;
            }
            element.next= currentNode.next;
            currentNode.next = element;
        }
    }

    //delete element At First
    public Node deleteAtFirst(){
        if(head == null){
            return null;
        }
        Node node = head;
        head = head.next;
        node.next = null;
        return node;
    }

    //delete element At last
    public Node deleteAtLast(){
        if(head == null || head.next == null){
            return head;
        }
        Node lastNode = head;
        while(null != lastNode.next.next){
            lastNode = lastNode.next;
        }
        Node deleteTemp = lastNode.next;
        lastNode.next = null;
        return deleteTemp;
    }

    //delete Eelemennt at specific position in SLL
    public Node deleteAtPosition(int position){
        if(position == 1){
            head = head.next;
        }
        Node previousNode = head;
        int count = 1;
        while(count < position-1){
            previousNode = previousNode.next;
            count++;
        }
        Node deletingNode = previousNode.next;
        previousNode.next = deletingNode.next;
        return deletingNode;
    }

    //searching element in SLL if present then true
    public boolean searchingElement(int elementVal){
        Node current = head;
        while(current != null){
            if(current.val == elementVal){
                return true;
            }
            current = current.next;
        }
        return false;
    }

    //reverse a singly Linked List
    public Node reverseSLL(Node head){
        if( head.next == null){
            return head;
        }
        Node currentNode = head, previousNode = null, nextNode = null;
        while(currentNode != null){
            nextNode = currentNode.next;
            currentNode.next = previousNode;
            previousNode = currentNode;
            currentNode = nextNode;
        }
        head = previousNode;
        return previousNode;
    }

    //find data of element in SLL by no. from tail;
    public int findElementInSLL(Node head,int n){
        Node current = head;
        int count = 0;
        while ( current != null){
            count++;
            current = current.next;
        }
        int index = count - n;
        current = head;
        while ( index > 0){
            current = current.next;
            index--;
        }
        return current.val;
    }
    public int findElementInSLL1(Node head,int n){
        head = reverseSLL(head);
        Node current = head;
        while ( n > 1){
            current = current.next;
            n--;
        }
        return current.val;
    }

    public int findElementInSLLApproach(Node head , int n){
        Node refPointer = head;
        Node mainPointer = head;
        if(n==0){
            throw new IllegalArgumentException("input is in valid");
        }
        int count = 0;
        while(count < n){
            if(refPointer == null){
                throw new IllegalArgumentException("element is less than n");
            }
            refPointer = refPointer.next;
            count++;
        }
        while(refPointer != null){
            refPointer = refPointer.next;
            mainPointer = mainPointer.next;
        }
        return mainPointer.val;
    }

    //delete duplicate from Sorted SLL
    public void removeDuplicateSLL(Node head){
        if( head == null){
            return;
        }
        Node current = head;
        while( current != null && current.next != null){
            if(current.val == current.next.val){
                current.next = current.next.next;
            }else{
                current = current.next;
            }
        }
    }
    //Inserting element in Sorted Sll without disturbing sorted order
    public Node insertElementInSortedSLL(Node head, int nodeVal){
        Node newNode = new Node(nodeVal);
        if(head == null){
            return newNode;
        }
        Node current = head;
        Node temp = null;
        while( current != null && current.val < newNode.val){
           temp = current;
           current = current.next;
        }
        newNode.next = current;
        temp.next = newNode;
        return head;
    }

    //delete node from SLL by KeyValue
    public void deleteNodeByKey(int key){
        Node current = head;
        Node temp = null;
        if(current != null && current.val == key){
            head = head.next;
//            current.next = null;
//            deleteAtFirst();
            return;
        }
        while(current !=  null && current.val != key){
            temp = current;
            current = current.next;
        }
        if(current == null){
            return;
        }
        temp.next = current.next;
    }
    //detect a loop in SLL
    public boolean isCycle(Node head){
        Node slowPointer = head;
        Node fastPointer = head;
        while (fastPointer != null && fastPointer.next != null){
            slowPointer = slowPointer.next;
            fastPointer = fastPointer.next.next;
            if(slowPointer == fastPointer){
                return true;
            }
        }
        return false;
    }

    public static Node mergeTwoSortedSLL(Node a,Node b){
        Node dummy = new Node(0);
        Node tail = dummy;
        while(a != null && b != null){
            if (a.val <= b.val){
                tail.next = a;
                a = a.next;
            }else{
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        if(a == null){
            tail.next = b;
        }else{
            tail.next = a;
        }
        return dummy.next;
    }

    // delete duplicated snode from unsorted SLL
    public void removeDup(Node topNode){
        ArrayList<Integer>  checkList = new ArrayList<>();
        Node current = topNode;
        Node pre = new Node(0);
        Node temp = pre;
//        1,2,1,3
        while(current != null){
            if(!checkList.contains(current.val)){
                checkList.add(current.val);
                temp.next = current;
                temp = current;
            }
            current = current.next;
        }
        head = pre.next;
    }
    //insert using recursio

    //rotate LinkList
    public static Node rotateRight(Node head, int k) {
        Node current = head;
        Node actualNode = head;
        while (k > 0) {
            current = current.next;
            k--;
        }
        while (current.next != null) {
            current = current.next;
            actualNode = actualNode.next;
        }
        Node node = actualNode.next;
        head = node;
        actualNode.next = null;
        while(node.next != null){
            node  = node.next;
        }
//        node.next = head;
        return node;
    }
    public static void main(String[] args) {

        LL l = new LL();
        l.head = new Node(10);
        Node second = new Node(15);
        Node third = new Node(20);
        Node fourth = new Node(25);
        l.head.next = second;
        second.next = third;
        third.next = fourth;
        l.tail = fourth;
        System.out.println(third.next.val);
        System.out.println(l.head.next.val);
        l.traversingSLL(l);
        System.out.println();
        int size = l.sizeOfLL();
        System.out.println(size);
        System.out.println("afterinsert");
        l.insertAtFirst(90);
        l.traversingSLL(l);
        System.out.println();
        System.out.println(l.head.val);
        System.out.println(l.head.next.val);
        LL l1 = new LL();
        l1.insertAtFirst(1);
        l1.insertAtFirst(2);
        l1.insertAtFirst(3);
        l1.insertAtFirst(4);
        l1.insertAtFirst(5);
//        l1.traversingSLL(l1);
        System.out.println(l1.head.val);
        l1.insertAtLast(10);
        l1.insertAtLast(11);
        l1.insertAtLast(1123);
        l1.traversingSLL(l1);
        System.out.println();
        l1.insertAtPosition(888,4);
        l1.insertAtPosition(1000,10);
        l1.traversingSLL(l1);
        System.out.println();
        l1.deleteAtFirst();
        l1.traversingSLL(l1);
        System.out.println();
        System.out.println("delete At Last");
        l1.deleteAtLast();
        l1.traversingSLL(l1);
        l1.deleteAtPosition(1);
        System.out.println();
        l1.traversingSLL(l1);
        System.out.println(l1.searchingElement(11));
        System.out.println(l1.searchingElement(1100));
        System.out.println("reverse a sll");
        Node inputHead = l1.reverseSLL(l1.head);
//        int answer = l1.findElementInSLL(inputHead,2);
        l1.traversingSLL(l1);

        LL singlyll = new LL();
        singlyll.insertAtFirst(50);
        singlyll.insertAtFirst(40);
        singlyll.insertAtFirst(30);
        singlyll.insertAtFirst(20);
        singlyll.insertAtFirst(10);
        singlyll.traversingSLL(singlyll);
        System.out.println(singlyll.head.next.val);
//        int answer = l1.findElementInSLL1(singlyll.head,4);
//        System.out.println(answer);
        LL list = new LL();
        list.insertAtLast(100);
        list.insertAtLast(200);
        list.insertAtLast(100);
        list.insertAtLast(400);
        list.insertAtLast(700);
//        System.out.println(singlyll.findElementInSLLApproach(list.head,3));
     //   list.removeDuplicateSLL(list.head);
//        list.insertElementInSortedSLL(list.head,600);
//        l1.traversingSLL(list);
//        LinkedList<Integer> input = new LinkedList<>();
//        list.deleteNodeByKey(100);
//        l1.traversingSLL(list);
//        System.out.println(list.head.val);
        //creating cyclic SLL
        System.out.println("wesrdtfyguhiojkhgvfcuiow4567");
//        l1.traversingSLL(list);
//        list.removeDup(list.head);
//        l1.traversingSLL(list);
//        System.out.println(list.head.val);

        System.out.println("LeeteCOdee eeeeeeeeeeeeeeeeeeeeeeeee");
        LL singlylll = new LL();
        singlylll.insertAtFirst(50);
        singlylll.insertAtFirst(40);
        singlylll.insertAtFirst(30);
        singlylll.insertAtFirst(20);
        singlylll.insertAtFirst(10);
        rotateRight(singlylll.head,2);
        singlyll.traversingSLL(singlylll);

    }
}
