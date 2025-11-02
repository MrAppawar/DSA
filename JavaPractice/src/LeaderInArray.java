import java.util.ArrayList;
import java.util.List;

public class LeaderInArray {

    public static List<Integer> leaderInAnArray(int []arr,int n){

        // {10,11,1,3,5};
        List<Integer> outArray=new ArrayList<>();
        for(int i=0;i<n;i++){
            for (int j=i+1;j<=n;j++){
                if(arr[i]<=arr[j]){
                    break;
                }
                if(j==n){
                    outArray.add(arr[i]);
                }
            }
        }
        return outArray;
    }
}
