import java.util.HashMap;
import java.util.Map;

public class MajorityElement {

    public static int majorityElement(int[] arr,int n){
        if(n<=0){
          return -1;
        }
        if( n==1){
            return arr[0];
        }
        Map<Integer,Integer> countOfEachElement=new HashMap<>();
        for(int i=0;i<n;i++){
            if(countOfEachElement.containsKey(arr[i])){
                int previousCount = countOfEachElement.get(arr[i]);
                countOfEachElement.put(arr[i],++previousCount);
            }else{
                countOfEachElement.put(arr[i],1);
            }
        }
        int limit = n/2;
        for(int k:countOfEachElement.keySet()){
            if(countOfEachElement.get(k)>limit){
                return k;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        int[] arr = {3,1,3,3,2};
        int n = arr.length;
        System.out.println(majorityElement(arr,n));
    }
}
