import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayClassExTra {

    //negative element left side and positive element right side
    public static void modifyArray(int[] arr){
        // -7,23,12,-10,40
        int j =0 ;
        for(int i=0; i<arr.length; i++){
            if(arr[i]<0){
                int temp = arr[i];
                arr[i] =  arr[j];
                arr[j]=temp;
                j++;
            }
        }
    }

    //sort colors
    public static void sortColor(int[] arr){
        // 2,0,1,1,2,0
        int left = 0, right = arr.length-1,index =0;
//        left -> green right -> red
        while(index < right){
            if(arr[index] == 0){
                swap(arr,left,index);
                left++;
                index++;
            }
            else if(arr[index]==2){
                swap(arr,right,index);
                right--;
            }else{
                index++;
            }
        }
    }

    private static void swap(int[] arr,int l,int r){
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }

    //Q3
    //rotate by k
    public static int[] rotateArray(int[] arr,int k){
        //1,2,3,4
        int n = arr.length;
        int[] ans = new int[n];
        for(int index=0; index<n; index++){
            int newIndex = (index + k)%n;
            ans[newIndex] = arr[index];
        }
        return ans;
    }

    //Q4 -> 2149
    //Q5 -> 2643
    //Q6 -> 48
    //Q key pair


    // spiral traversal matrix
    public static List<Integer> spiralTraversal(int[][] matrix){
        List<Integer> list = new ArrayList<>();
        int row = matrix.length;
        int col = matrix[0].length;
        int left = 0, right = row-1;
        int top = 0, bottom = col-1;
        while(left<=right && top<=bottom){
            for(int i=left; i<=right; i++){
                list.add(matrix[top][i]);
            }
            top++;
//            System.out.println(matrix[1][0]);
//            System.out.println(matrix[2][0]);
            for(int i=top; i<=bottom; i++){
                list.add(matrix[i][right]);
            }
            right--;
            if(top <= bottom){
                for(int i=right; i>=left; i--){
                    list.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if(left <= right){
                for(int i=bottom; i>=top; i--){
                    list.add(matrix[i][left]);
                }
                left++;
            }
        }
        return list;
    }
    public static void main(String[] args) {
        int[] ip = {-7,23,21,-11,40,-13,60,-2};
        modifyArray(ip);
        System.out.println(Arrays.toString(ip));

        //q2
        int[] sortcolor = {2,0,1,1,2,0};
        sortColor(sortcolor);
        System.out.println(Arrays.toString(sortcolor));

        //q3
        int[] q ={1,2,3,4};
        int[] res =rotateArray(q,2);
        System.out.println(Arrays.toString(res));

        //spiral matrix
        int[][] matrix = new int[5][5];
        int value = 1;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matrix[i][j] = value++;
            }
        }
        System.out.println(spiralTraversal(matrix).size());
    }
}
