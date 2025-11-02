public class MinimumNoOfJump {

    public static int minimumNoOfJump(int[] arr,int n){
        if(n<=0){
            return -1;
        }
        int jump = 0;
        //{1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9}
        for(int i=0;i<n;i++){
            int maxReach = arr[i];
            i=i+maxReach;
            jump++;
            if(i>n){
                return jump;
            }
        }
        return jump;
    }
    public  static void main(String[] args){
        int[] arr =  {1, 4, 3, 2, 6, 7};
        int n = arr.length;
        System.out.println(minimumNoOfJump(arr,n));
        System.out.println(1/2);
    }
}
