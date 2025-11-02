package tree;

public class BinaryHeapArray {

    int arr[];
    int sizeOfTree;

//    O(1),O(N)
    public BinaryHeapArray(int size){
        this.arr = new int[size + 1];
        this.sizeOfTree = 0;
    }

//    O(1),O(1)
    public boolean isEmpty(){
        return this.sizeOfTree == 0;
    }

//   O(1),O(1)
    public int peek(){
        if(isEmpty()){
            return -1;
        }
        return this.arr[1];
    }

//    O(1),O(1)
    public int sizeOfTree(){
        return sizeOfTree;
    }

//    O(N) , O(1)
    public void leveTraversal(){
        for (int i =1; i <= sizeOfTree; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\n");
    }

    private void heapifyBottomTOTop(int index,String heapType){
        int parent = index/2;
        if(index <= 1){
            return;
        }
        if(heapType == "Min"){
           if(arr[index] < arr[parent]){
               int temp = arr[index];
               arr[index] = arr[parent];
               arr[parent] = temp;
           }
        }else if (heapType == "Max"){
            if(arr[index] > arr[parent]){
                int temp = arr[index];
                arr[index] = arr[parent];
                arr[parent] = temp;
            }  
        }
        heapifyBottomTOTop(parent,heapType);
    }

    //O(logN) O(logN)
    public void insert(int value, String heapType){
        arr[sizeOfTree+ 1] =value;
        sizeOfTree++;
        heapifyBottomTOTop(sizeOfTree,heapType);
        System.out.println("inserted "+value);
    }

    public static void main(String[] args) {
        BinaryHeapArray bh = new BinaryHeapArray(5);
//        System.out.println(bh.peek());
//        System.out.println(bh.isEmpty());
//        System.out.println(bh.sizeOfTree());
//        bh.insert(5,"Min");
//        bh.insert(10,"Min");
//        bh.insert(15,"Min");
//        bh.insert(1,"Min");
//        bh.insert(20,"Min");
        bh.insert(5,"Max");
        bh.insert(10,"Max");
        bh.insert(15,"Max");
        bh.insert(1,"Max");
        bh.insert(20,"Max");
        //20 15 10 1 5
        System.out.println(bh.peek());
        System.out.println(bh.isEmpty());
        System.out.println(bh.sizeOfTree());
        bh.leveTraversal();
    }
}
