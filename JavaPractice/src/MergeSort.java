public class MergeSort {

    public static void conquer(int[] arr,int si,int mi,int ei){

        int[] merged = new int[ei-si+1];
        int ind1=si , ind2=mi+1, x=0;

        //2,3,6,8,0,6,7
        while(ind1<=mi && ind2 <= ei){
            if(arr[ind1] <= arr[ind2]){
                merged[x++]=arr[ind1++];
            }else{
                merged[x++]=arr[ind2++];
            }
        }

        while(ind1<=mi){
            merged[x++]=arr[ind1++];
        }
        while(ind2 <= ei){
            merged[x++]=arr[ind2++];
        }

        for(int i=0,j=si;i<merged.length;i++,j++){
            arr[j]=merged[i];
            System.out.println(merged[i]+" ");
        }

    }
    public static void divide(int[] arr,int si,int ei){
        if(si >= ei){
            return;
        }
        int mi = si+(ei-si)/2;
        divide(arr,si,mi);
        divide(arr,mi+1,ei);
        conquer(arr,si,mi,ei);
    }
    public static void main(String[] args) {
        int[] arr = {4,3,6,8,9,0};
        int n = arr.length;
        divide(arr,0,n-1);
        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
