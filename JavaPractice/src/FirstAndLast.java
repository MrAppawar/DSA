public class FirstAndLast {

    public static int[] firstAndLastPositionOfElement(int []array,int element){
        int left=0,right=array.length-1;
        int firstPosition=-1,lastPosition=-1;
        for(int i=0;i<array.length;i++){
            if(array[left] == element) {
                firstPosition=left;
            }else{
                left++;
            }
            if(array[right] == element){
                lastPosition=right;
            }else{
                right--;
            }
        }
        return new int[]{firstPosition,lastPosition};
    }
    public  static void main(String[] args){
        int[] arr =  {5, 7, 7, 8, 8, 10};
        int n =2 ;
        int[] array = firstAndLastPositionOfElement(arr,n);
        for(int k=0;k<array.length;k++){
            System.out.println(array[k]);
        }

    }
}
