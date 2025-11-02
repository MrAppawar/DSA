import java.util.Arrays;

public class AdditiveSequence {

    public static int[] fiboSerier(int n){
        int[] result = new int[n];
        result[0] = 0;
        result[1] = 1;
        for(int i=2; i<n; i++){
            int temp = result[i-1]+result[i-2];
            result[i] = temp;
        }
        return result;
    }

    public static void fiboSerier1(int n,int index){

    }

    public static boolean isAdditiveSequence(String inputString){
        int lengthOfString = inputString.length();
        if(lengthOfString<3){
            return false;
        }
        //1235813
        for(int i=0; i<lengthOfString; i++){

        }
        return true;
    }
    public static void main(String[] args){

        System.out.println(Arrays.toString(fiboSerier(7)));
    }
}
