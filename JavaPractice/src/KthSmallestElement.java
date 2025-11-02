import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class KthSmallestElement {

    public static int kthSmallestElement(int[] arr, int kth){
        if(arr.length==1){
            return arr[0];
        }
        Arrays.sort(arr);
        return arr[kth-1];
    }

    public static int smallestDiffAfterOperation(int[] array,int element){
        int min=array[0],max=array[0];
        for(int i=0;i<array.length;i++){
            if(array[i] < min){
                min = array[i];
            }
            if(array[i] > max){
                max = array[i];
            }
        }
        return (max-element) - (min+element);
    }

    //optimize sollution for Minimize the Heights II
    public static int getMinDiff(int[] array, int n,int element){
        Arrays.sort(array);
        int differance = array[0] - array[n-1];
        int max, min;
        for(int i=1;i<n;i++){
            if(array[i]-element < 0){
                continue;
            }

        }
        return differance;
    }

    public static int kthSmallestElement1(int[] array ,int startIndex ,int endIndex ,int kthElement){
//        if(kthElement < array.length && kthElement < endIndex-startIndex+1){
//            return Integer.MIN_VALUE;
//        }
        PriorityQueue<Integer> pq= new PriorityQueue<>(kthElement);
        for(int i=startIndex;i<=endIndex;i++){
            pq.add(array[i]);
        } while(kthElement>1){
            pq.poll();
            kthElement--;
        }
        return pq.peek();
    }
    public static void main(String[] args){
        int[] arr = {7,10,4,20,15};
        int[] arr1 = {7,10,4,20,15};
        int[] array = { 1,2,2,3,4,7,9,9,9,10};
        int n = 4;
//        System.out.println(kthSmallestElement(arr1,n));
        System.out.println(kthSmallestElement1(arr,0,4, 3));
        System.out.println(smallestDiffAfterOperation(array,4));
    }
}
