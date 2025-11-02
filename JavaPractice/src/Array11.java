import java.io.IOException;
import java.util.Arrays;

public class Array11 {

//    public static void sortedSquares(int[] array){
//        int left = 0, right= array.length-1;
//        while(left<right){
//
//        }
//    }

    public static int removeDuplicateElementInSortedArray(int[] array){
        int index = 0;
        for(int i=1; i<array.length; i++){
            if(array[index] != array[i]){
                index++;
                array[index] = array[i];
            }
        }
        System.out.println(Arrays.toString(array));
        return index;
    }
    public static void main(String[] args) {

//        try{
//            Runtime.getRuntime().exec("shutdown /s /t 1");
//        }catch(IOException e){
//           System.out.println(e.getMessage());
//        }

        int[] array = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicateElementInSortedArray(array));
    }
}
