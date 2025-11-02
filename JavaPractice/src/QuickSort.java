public class QuickSort {

    public static int partition(int[] array, int low,int high){
        int pivot = array[high];
        int i =low-1;
        for(int j=low;j<high;j++){
            if(array[j] < pivot){
                i++;
                int temp = array[i];
                array[i]=array[j];
                array[j]=temp;
            }
        }
        i++;
        int temp= array[i];
        array[i]=pivot;
        array[high]=temp;
        return i;
    }
    public static void quickSort(int[] array, int low,int high){
        if(low<high){
            int pInx = partition(array,low,high);
            quickSort(array,low,pInx-1);
            quickSort(array,pInx+1,high);
        }
    }
    public static void main(String[] args){

        int[] arr = {2,8,5,9,3,4,0};
        int n = arr.length;
        quickSort(arr,0,n-1);
        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
