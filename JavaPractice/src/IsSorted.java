import java.util.ArrayList;
import java.util.List;

public class IsSorted {

    static ArrayList list = new ArrayList();
    public static boolean isSortedByRecursion(int[] array,int indexValue){
        if(array.length==0){
            throw new IllegalArgumentException("Invalid Input");
        }
        if(indexValue == array.length-1){
            return true;
        }
        return array[indexValue] < array[indexValue + 1] && isSortedByRecursion(array,indexValue + 1) ;
    }

    public static  int searchingTargetValueByRecursion(int[] array , int target ,  int index){
        if(index == array.length){
            return -1;
        }
         return array[index] == target?index:searchingTargetValueByRecursion(array,target,index+1);
    }

    public static ArrayList findingIndexPositionOfTarget(int[] array , int target , int indexPosition , ArrayList list){
        if(indexPosition == array.length){
            list.add(-1);
        }
        if(array[indexPosition] == target){
            list.add(indexPosition);
        }else{
           list.add(findingIndexPositionOfTarget(array,target,indexPosition + 1,list));
        }
        return list;
    }
    public static void main(String[] args){
        int[] nums1 = {1,2,3,4,56,7,8,90,4,55,4};
        //{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}
        System.out.println(isSortedByRecursion(nums1,0));
        System.out.println(searchingTargetValueByRecursion(nums1,56,0));


        System.out.println(findingIndexPositionOfTarget(nums1,4,0,list));
    }
}
