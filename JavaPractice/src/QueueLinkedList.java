public class QueueLinkedList {

    // head
    private Node firstQueue;
    //tail
    private Node topOfQueue;

    public QueueLinkedList(){
        this.firstQueue = null;
        this.topOfQueue = null;
    }
    class Node{
        private int data;
        private Node next;
        public Node(int data){
            this.data = data;
        }
    }

    public boolean isEmpty(){
        return firstQueue == null;
    }

    public int peek(){
        if(isEmpty()){
            return -1;
        }else{
            return firstQueue.data;
        }
    }

    public void delete(){
        firstQueue = null;
        topOfQueue = null;
    }

    public void enQueue(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            firstQueue = newNode;
            topOfQueue = newNode;
        }else{
            topOfQueue.next = newNode;
            topOfQueue = newNode;
        }
    }

    public int deQueue(){
        if(isEmpty()){
            return -1;
        }else{
            int result = firstQueue.data;
            if(firstQueue == topOfQueue){
                firstQueue = null;
                topOfQueue = null;
            }else{
                firstQueue = firstQueue.next;
            }
            return result;
        }
    }

    public static void main(String[] args) {

        QueueLinkedList qll = new QueueLinkedList();
        System.out.println(qll.isEmpty());
        qll.enQueue(10);
        qll.enQueue(20);
        qll.deQueue();
        System.out.println(qll.isEmpty());
        System.out.println(qll.peek());
    }
}
