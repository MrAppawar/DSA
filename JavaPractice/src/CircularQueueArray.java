public class CircularQueueArray {

//    time Complexity = O(1)   and space Complexity = O(1)
    private int[] array;
     int topOfQueue;
    private int firstQueue;
    private int size;

    //creatating Queue
    public CircularQueueArray(int capacity){
        this.array = new int[capacity];
        this.size = capacity;
        this.firstQueue = -1;
        this.topOfQueue = -1;
    }

    //isEmpty
    public boolean isEmpty(){
        return topOfQueue == -1;
    }

    //isFull
    public boolean isFull() {
        boolean isFull = false;
        if(topOfQueue + 1 == firstQueue){
            isFull = true;
        }else if(firstQueue == 0 && topOfQueue + 1 == size){
            isFull = true;
        }
        return isFull;
    }

    //enQueue
    public void enQueue(int data){
        if(isFull()){
            System.out.println("CQ is full of cappacity !!");
        }else{
            if(isEmpty()){
                firstQueue = 0;
            }
           if(topOfQueue + 1 == size){
               topOfQueue = 0;
           }else{
               topOfQueue++;
           }
            array[topOfQueue] = data;
            System.out.println(data +"Inserted !!");
        }
    }

    //deQueue
    public int deQueue(){
        if(isEmpty()){
            System.out.println("CQ is Empty !!");
            return -1;
        }else{
            int result = array[firstQueue];
            array[firstQueue] = Integer.MIN_VALUE;
            if(firstQueue == topOfQueue){
                firstQueue = topOfQueue = -1;
            }
            else if(firstQueue + 1 == size){
                firstQueue = 0;
            }else{
                firstQueue++;
            }
            System.out.println(result +"Deleted !!");
            return result;
        }
    }

    //peek
    public int peek(){
        if(isEmpty()){
            System.out.println("CQ is Empty !!");
            return -1;
        }else{
            int result = array[firstQueue];
            System.out.println(result +"peek !!");
            return result;
        }
    }

    //delete Queue
    public void deleteCQ(){
        array = null;
        System.out.println("CQ Deleted!!");
    }
    public static void main(String[] args) {

//        space complexity = O(n) time complexity = O(1)
        CircularQueueArray cq = new CircularQueueArray(5);
        System.out.println(cq.isEmpty());
        System.out.println(cq.isFull());
        cq.enQueue(10);
        cq.enQueue(20);
        cq.enQueue(30);
        cq.enQueue(40);
        cq.enQueue(50);
        cq.enQueue(60);
        System.out.println(cq.isEmpty());
        System.out.println(cq.isFull());
        cq.deQueue();
        cq.enQueue(60);
        cq.peek();
        cq.deQueue();
        cq.deQueue(); cq.deQueue(); cq.deQueue(); cq.deQueue();

        cq.peek();
       // cq.enQueue(70);
        System.out.println(cq.isFull());
        System.out.println(cq.isEmpty());
    }
}
