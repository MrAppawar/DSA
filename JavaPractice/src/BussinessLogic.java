import java.util.Arrays;

public class BussinessLogic {

    public Integer maxFrequency(int[] arr,int num){

        Arrays.sort(arr);
        int res=arr[0],count=1,maxCount=1;
//{40,50,30,40,50,30,10};
        for(int i=1;i<num;i++){
            if (arr[i]==arr[0]){
                //50==40
                count++;
            }else {
                count=1;
                res=arr[i];
            }
            if(count>maxCount){
                count=maxCount;
                res=arr[i-1];
            }
        }
        return res;
    }
}
