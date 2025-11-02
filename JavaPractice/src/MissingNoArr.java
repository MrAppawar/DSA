public class MissingNoArr {

    public  static int missingNoArr(int[] arr,int n){
        int sum=0;
        for(int i=0;i<n-1;i++){
          sum = sum + arr[i];
        }
        return (((n*(n+1))/2)-sum);
    }

    public  static String missingNoArrAndReapating(int[] arr,int n){
        if(n==0){
            return "0";
        }
        for(int i =0;i<=n;i++){
            int num = arr[i];
            int num2 = i+1;
            int sub = num-num2;
            if(sub!=0){
                return "missing number "+ num2 +"reapaeting Number"+arr[i];
            }
//            else{
//               return "missing number "+ num2 +"reapaeting Number"+arr[i];
//            }
        }
        return "0";
    }
    public  static void main(String[] args){
        int[] arr = { 1, 2, 3, 5 };
        int[] arr1 = {1,2,3,4,5,6,8,8};
        int n1 = arr1.length;
        int n = arr.length;
        System.out.println(missingNoArr(arr,n+1));
        System.out.println(missingNoArrAndReapating(arr1,n1));
    }
}
