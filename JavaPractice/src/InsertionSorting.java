public class InsertionSorting {

    public static int[] insertionSorting(int[] array){
        //{10,10,1,3,5};
        for (int i=1;i<array.length;i++){
            int temp= array[i];
            int j=i;
            while(j > 0 && temp < array[j-1]){
                array[j]=array[j-1];
                j--;
            }
            array[j]=temp;
        }
        return array;
    }

    public static void bubbleSorting(int[] array){
        for (int i=0;i<array.length;i++){
            for (int j=i+1;j<array.length;j++){
                if(array[i] > array[j]){
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {

        int[] array ={10,3,6,84,5,66};
        int[] array1 = insertionSorting(array);
        for(int i:array1){
            System.out.print(i+" ");
        }
    }
}
