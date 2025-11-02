import java.util.*;
public class Timepass {


    public static void m1(){
        for(int index=0; index<5; index++){
            System.out.println(index);
        }
    }
//    Time complexity: O(n)
//    Auxiliary Space: O(n)
    public static Integer factorial(int  num){
//        if(num<=1){
//            return 1;
//        }
        return num<=1 ? 1 : num * factorial(num-1);
    }

    public static int mySqrt(int x) {
        int left = 1, right = x;
        while(left<right){
            int mid = (left + right)/2;
            if(mid > x/mid){
                right = mid;
            }else{
                left = mid+1;
            }
        }
        return left-1;
    }

    public static boolean judgeSquareSum(int c) {
//        Set<Integer> bSqurae = new HashSet<>();
//        for (int i = 0; i * i <= c; i++) {
//            bSqurae.add(i * i);
//        }
//        int a = 0;
//        while (a * a <= c) {
//            int target = c - (a * a);
//            if (bSqurae.contains(target)) {
//                return true;
//            }
//            a++;
//        }
//        return false;
        int left = 0;
        int right = (int)Math.sqrt(c);
        while(left<=right){
            int sum = left*left + right*right;
            if(sum == c){
                return true;
            }
            if(sum > c){
                right--;
            }else{
                left++;
            }
        }
        return false;
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        if (nums2.length == 0) {
            return;
        }
        int i = m-1, j = n-1, index = m + n-1;
        // 1,2,3,0,0,0
        // 2,5,6
        while (index >= 0) {
            if (i >= 0 && j >= 0) {
                if (nums1[i] >= nums2[j]) {
                    nums1[index] = nums1[i];
                    i--;
                } else {
                    nums1[index] = nums2[j];
                    j--;
                }
            }
            index--;
        }
    }

    public static void isStronmgNum(){
        for(int j=1;j<=1000;j++) {
            int temp = j;
            int sum = 0;
            int originalnumber = j;

            while (temp > 0) {
                int result = temp % 10;
                int fact = 1;
                for (int i = 1; i <= result; i++) {
                    fact = fact * i;
                }
                sum = sum + fact;
                temp = temp / 10;
            }
            if (originalnumber == sum){
                System.out.println(" the given number is StrongNumber:" + originalnumber);
            }
        }
    }

    public static int removeElement(int[] nums, int val) {
        int j = 0;
        for(int i=1; i<nums.length; i++){
            if(nums[j] != val){
                j++;
            }
            if(nums[i] != nums[j]){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        return j;
    }

    public static int removeDuplicates(int[] nums) {
        if(nums.length<3){
            return nums.length;
        }
        int j = 0;
        for(int i=1; i<nums.length-1; i++){
            if(nums[j] != nums[i]  || (nums[j] == nums[i] && nums[j] != nums[i+1])){
                j++;
                nums[j] = nums[i];
            }

        }
        return j;
    }

    public static int maxProfit(int[] prices) {

        int buyValue = 0;
        int sellValue = 0;
        int maxProfit = sellValue - buyValue;
        for(int price=0; price<prices.length-1; price++){
            int profit = prices[price+1]-prices[price];
            if(maxProfit < profit){
                if(buyValue > prices[price]){
                    buyValue = prices[price];
                }
                if(sellValue < prices[price+1]){
                    sellValue = prices[price+1];
                }
            }
        }
        return sellValue-buyValue;
    }

    public static String reverseWords(String s) {
        String[] strArray = s.trim().split("//S+");
        int l = 0, r = strArray.length-1;
        while (l < r) {
            String temp = strArray[l];
            strArray[l] = strArray[r];
            strArray[r] = temp;
            l++;
            r--;
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<strArray.length; i++){
            if(strArray[i] != "\\s+"){
                sb.append(strArray[i]+" ");
            }
        }
        String ans = sb.toString();
        return ans.substring(0,ans.length()-1);
    }
    //1-1000
    //145 ->
    // 5 = 5*4*3*2*1
    
    
    public static void threeElement(int[] arr){
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        int min3 = Integer.MAX_VALUE;
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]<min1){
                min3 = min2;
                min2 = min1;
                min1 = arr[i];
            } else if (arr[i] < min2) {
                min3 = min2;
                min2 = arr[i];
            } else if(arr[i] < min3){
                min3 = arr[i];
            }
            if(arr[i] > max1){
                max3 = max2;
                max2 = max1;
                max1 = arr[i];
            } else if (arr[i] > max2) {
                max3 = max2;
                max2 = arr[i];
            } else if(arr[i] > max3){
                max3 = arr[i];
            }
        }
        System.out.println(" Three Element: "+min1 + " "+min2+" "+min3);
        System.out.println(" Three Element: "+max3 + " "+max2+" "+max1);
    }
    
    public static void main(String[] args) {
        int[] nums1 = {1,2,3,0,0,0},  nums2 = {2,5,6};
        int n = 3,m = 3;
//        System.out.println(merge(nums1,m,nums2,n));
        merge(nums1,m,nums2,n);
        for(int i:nums1){
            System.out.print(i + " ");
        }
        int []nums = {2,1,2,0,1};
        int val = 3;
        System.out.println(reverseWords("a good   example"));
//        int r = maxProfit(nums);
        String s1 = "Atul";
        String s2 = new String("Atul");
        String s4 = s2.intern();

        String s3 = "hiheyhello";
        System.out.println(s2==s4);
        int[] threeElement = {5,3,4,1,2,0,6,2};
        threeElement(threeElement);
    }
}
