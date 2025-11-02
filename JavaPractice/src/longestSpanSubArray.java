public class longestSpanSubArray {

    //0,1,0,1,1,1,1
    //1,1,1,1,1,0,1
    public static int longestSpanSub(int[] array1,int[] array2, int n){
        int maxLength=0;
        for(int i=0;i<n;i++){
            int sum1=0,sum2=0;
            for(int j=i;j<n;j++){
                sum1+=array1[i];
                sum2+=array2[j];
            }
            if(sum1!=sum2){

            }
        }
        return 0;
    }

    public static int longestSubString(String str1, String str2){

        return 0;
    }

    public static void main(String[] args){

    }
}
