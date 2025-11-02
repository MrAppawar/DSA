public class MathBasic {

    public static  boolean isPrime(int n){

        return true;
    }

    //recursion approach to check array is sorted or not
    public static boolean isSorted(int []array,int index){
        if(index == array.length-1){
            return true;
        }
        return array[index] <= array[index + 1] && isSorted(array,index+1);
    }

    //linear search by recursive approach
    public static int searchingTarget(int[] array, int target , int index){
        if(index == array.length){
            return -1;
        }
        if(array[index] == target){
            return index;
        }else{
            return searchingTarget(array,target,index + 1);
        }
    }
    public static void main(String[] args){
        int[] arr = {7,1,2,2,3,4,5,8};
        System.out.println(isSorted(arr,0));
        System.out.println(searchingTarget(arr,11,0));
    }
}
