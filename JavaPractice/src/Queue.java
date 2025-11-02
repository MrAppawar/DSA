public class Queue {

    int[] array;
    int topOfQueue;
    int firstQueue;

    public Queue(int size){
        this.array = new int[size];
        this.firstQueue = -1;
        this.topOfQueue = -1;
    }

    public boolean isEmpty(){
        int len = array == null?0: array.length;
        return (firstQueue == -1) || (len-1 == firstQueue);
    }
    public boolean isFull(){
        int len = array == null?-1: array.length;
        return len -1 == topOfQueue;
    }
    public void enQueue(int data){
        if(isFull()) {
            System.out.println("Queue is full of capacity!!");
        }else{
            if(isEmpty()){
                firstQueue = 0;
            }
            array[++topOfQueue] = data;
            System.out.println("Inserted!!"+data);
        }
    }

    public int deQueue(){
        if (isEmpty()) {
            System.out.println("Queue is Empty!!");
            return -1;
        } else {
            int result = array[firstQueue];
            firstQueue++;
            if(firstQueue > topOfQueue){
                firstQueue = topOfQueue = -1;
            }
            System.out.println("delete!!" + result);
            return result;
        }
    }

    public int peekQueue(){
        if (isEmpty()) {
            return -1;
        } else {
            int result = array[firstQueue];
            return result;
        }
    }

    public void deleteQueue(){
        array = null;
        firstQueue = topOfQueue = -1;
        System.out.println("Queue is deleted!!");
    }

    public static void main(String[] args) {
         Queue q = new Queue(3);
         q.enQueue(5);
         q.enQueue(10);
         q.enQueue(15);
//         System.out.println(q.isFull());
         q.deQueue();
         System.out.println(q.peekQueue());
         q.enQueue(20);
         q.deleteQueue();


         System.out.println(q.isEmpty());
         System.out.println(q.isFull());
    }
}
