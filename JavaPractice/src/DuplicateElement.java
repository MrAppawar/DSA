import java.util.Arrays;

public class DuplicateElement {

    public static int removeDuplicateElement(int[] array){
        int n=array.length;
        int uniqueArray[] = new int[n];
        int index=0;
        for(int i=0;i<n;i++){
            boolean isDuplicate = false;
            for(int j=i+1;j<n;j++){
                if(array[i]==array[j]){
                    isDuplicate=true;
                    break;
                }
            }
            if(!isDuplicate){
                uniqueArray[index++]=array[i];
            }
        }
        return Arrays.copyOf(uniqueArray,index).length;
    }

    public static void main(String[] args){
        int[] nums1 = {1, 1, 1, 1, 1};
        //{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}
        System.out.println(removeDuplicateElement(nums1));
    }
}
