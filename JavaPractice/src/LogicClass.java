public class LogicClass {
    public static int getMinimumCountOfNumberArray(int[] array, int n){
        int minCount=Integer.MAX_VALUE;
        int leastFreqNumber=-1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int count=0;
                if(array[i]==array[j]){
                    count++;
                }
                if(count<minCount){
                    minCount=count;
                    leastFreqNumber=array[i];
                }
            }
        }
        return leastFreqNumber;
    }
}
