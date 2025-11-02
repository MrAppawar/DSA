package gfg.striver;

import java.util.*;

public class sdesheet {

    // given sorted array- -> space:: o(1)
    // Input: arr[] = {1, 2, 3, 4, 5, 6, 7}
    // Output: arr[] = {7, 1, 6, 2, 5, 3, 4}
    public static int[] reArrangingArrayInMaxMin(int[] array){
        return new int[1];
    }

    // pythagerous triangle
    public static boolean isTriangle(int[] arr){
        int n = arr.length;
        for(int i=0; i<n; i++){
            arr[i] = arr[i]*arr[i];
        }
        Arrays.sort(arr);
        // 9 16 25 36 49 64 81 100
        for(int i=n-1; i>=2; i--){
            int left = 0;
            int right = i-1;
            while(left<right){
                if(arr[left] + arr[right] == arr[i]){
                    return true;
                }else if(arr[left] + arr[right] > arr[i]){
                    right--;
                }else{
                  left++;
                }
            }
        }
        return false;
    }

    private static int recur(int[] arr,int target,int result,int index){
        if(index == arr.length){
            return target == result?1:0;
        }
        int plus = recur(arr,target,result+arr[index],index+1);
        int minus = recur(arr,target,result-arr[index] ,index+1);
        return plus+minus;
    }

    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0, right = 0, windowLen = Integer.MAX_VALUE , currSum = 0;
        while(right < nums.length){
            currSum += nums[right];
            // minimizing window to achieve better result
            while(left <= right && target <= currSum){
                if(right-left+1 < windowLen){
                    windowLen = right-left+1;
                }
                currSum =- nums[left];
                left++;
            }
            right++;
        }
        return windowLen == Integer.MAX_VALUE?0:windowLen;
    }


    //rabin karp algorithum :: rolling hash technique
    public static List<Integer>  patternSearching(String s , String t){
        List<Integer> ans  = new ArrayList<>();
        int base = 256;
        int mod = 101;

        return ans;
    }

    public static void main(String[] args) {

        int[] nums = {1,1,1,1,1} ;
        int target = 3;

        System.out.println(recur(nums,target,0,0));

        int[] pytha = {3,1,4,6,5};
        System.out.println(isTriangle(pytha));
        int[] window = {2,3,1,2,4,3};
        minSubArrayLen(7,window);

        Deque<Integer> de = new ArrayDeque<>();
        de.add(4);
        de.add(5);
        de.addFirst(6);
        de.addLast(9);
        de.add(10);
        de.offer(22);
        System.out.println(de);
    }
}
