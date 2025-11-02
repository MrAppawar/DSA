package greedy;

import java.util.*;

public class GA {

//    Buy Maximum Stocks if i stocks can be bought on i-th day
    public static int maxStocksBuy(int n,int[] array,int money){
        int noOfStock = 0;
        Map<Integer,Integer> map = new TreeMap<>();
        for (int i=0; i<n ;i++){
            map.put(array[i],i+1);
        }
        for(Map.Entry<Integer,Integer> m: map.entrySet()){
            if(money >= (m.getKey()*m.getValue())){
                money -= m.getKey()*m.getValue();
                noOfStock += m.getValue();
            }else{
                noOfStock += money/ m.getKey();
            }
        }
        return noOfStock;
    }

    //Split n into maximum composite numbers
    public static int countSplitingNum(int num){
        if(num < 4){
            return -1;
        }
        int remaining = num % 4;
        if(remaining == 1){
           if(num < 9){
               return -1;
           }else{
              return (num-9)/4 +1;
           }
        }else if(remaining == 2){
            return (num - 6)/4 + 1;
        } else if (remaining == 3) {
            return (num - 15)/4 + 2;
        }
        return num/4;
    }

//    Find the minimum and maximum amount to buy all N
    // k - free candies and in array different candy price
    public static int findMin(int k, int[] array){
        int res = 0;
        Arrays.sort(array);
        int index = array.length-1;
        for(int i=0; i<=index; i++){
            res += array[i];
            index -= k;
        }
        return res;
    }
    public static int findMax(int k, int[] array){
        int res = 0;
        Arrays.sort(array);
        int index = 0;
        for(int i=array.length-1; i>=index; i--){
            res += array[i];
            index += k;
        }
        return res;
    }

//    Find Maximum Equal sum of Three Stacks
    public static int maxEqualSumInThreeSatck(int[] stack1,int[] stack2,int[] stack3,int n1,int n2,int n3){
       int sum1 = sum(stack1,n1);
       int sum2 = sum(stack2,n2);
       int sum3 = sum(stack3,n3);
       int top1 =0,top2=0,top3=0;
       while(true){
         if(top1>=n1 || top2>=n2 || top3>=n3){
             return 0;
         }
         if(sum1 == sum2 && sum2 == sum3){
             return sum1;
         }
         if(sum1>=sum2 && sum1>=sum3){
             sum1 -= stack1[top1++];
         } else if (sum2>=sum1 && sum2>sum3) {
             sum2 -= stack2[top2++];
         }else if(sum3>=sum2 && sum3>=sum1) {
             sum3 -= stack3[top3++];
         }
       }
    }
    private static int sum(int[] stack,int n){
        int sum = 0;
        for(int i=0; i<n; i++){
            sum += stack[i];
        }
        return sum;
    }
    public static void main(String[] args) {

        int[] array ={ 10, 7, 19 };
        System.out.println(maxStocksBuy(3,array,45));
        System.out.println(countSplitingNum(5));
        int[] price = {3, 2, 1, 4};
        int k = 2;
        System.out.println("min: "+findMin(k,price) + " max: "+findMax(k,price));
        int stack1[] = { 3, 10};
        int stack2[] = { 5, 5 };
        int stack3[] = { 2, 8 };
        System.out.println(maxEqualSumInThreeSatck(stack1,stack2,stack3,2,2,2));
    }
}
