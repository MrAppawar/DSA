import java.util.HashMap;

public class OddPresentCount {
    public static int oddNumberCounting(int[] array,int n){

        for(int i=0;i<n;i++){
            int count=1;
            for(int j=i+1;j<n;j++){
                if(array[i]==array[j]){
                    count++;
                }
            }
            if(count % 2 != 0){
                return array[i];
            }
        }
        return -1;
    }

    static int getOddOccurrence(int arr[], int n){
        HashMap<Integer,Integer> storingCount = new HashMap<>();
        for(int k=0 ; k<n ; k++){
            if(storingCount.containsKey(arr[k])){
                int previousValue = storingCount.get(arr[k]);
                storingCount.put(arr[k], previousValue + 1);
            }else{
                storingCount.put(arr[k],1);
            }
        }
        for(Integer val:storingCount.keySet()){
            if(storingCount.get(val) % 2 != 0){
                return val;
            }
        }
        return -1;
    }
    public static void main(String[] args){

        int[] inputArray = {1, 2, 3, 2, 3, 1, 3};
        int n = inputArray.length;
        System.out.print(oddNumberCounting(inputArray,n));
        System.out.print(getOddOccurrence(inputArray,n));
    }
}
