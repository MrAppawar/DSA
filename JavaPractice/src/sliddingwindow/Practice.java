package sliddingwindow;

public class Practice {

    //Max Sum Subarray of size K
    public static int maxSumSubArrayOfSize(int[] nums,int k){
//        int first = 0 , last = 0;
        int sum = 0;
//        last<k
//       n = 5 k = 2  5-2 = 3   1,2,3,4,5
        for(int i = 0; i<k; i++){
            sum += nums[i];
        }
        int maxSum = sum;
        int start = 0;
        for(int i = k; i<nums.length; i++){
            sum += nums[i] - nums[start++];
            if(maxSum < sum){
                maxSum = sum;
            }
        }
        return maxSum;
    }

    public static int minSubArrayLen(int target, int[] nums) {
        int res = Integer.MAX_VALUE;
        int j = 0, i =0;
        int sum = 0;
        while(i<nums.length){
            sum += nums[i];
            if(target <= sum){
                res = Math.min(res,(i-j+1));
                while(sum > target){
                    sum -= nums[j];
                    j++;
                }
            }
            i++;
        }
        return res==Integer.MAX_VALUE?0:res;
    }
    public static boolean isPalindrome(int x) {
        int result = 0;
        while(x>0){
            int rem = x % 10;
            result = (result*10) + rem;
            x = x/10;
        }
        return x == result;
    }

    static public int myAtoi(String s) {
        s = s.strip();
        if (s.isEmpty()) {
            return 0;
        }
        int sign = s.charAt(0) == '-' ? -1 : 1;
        if (s.charAt(0) == '-' || s.charAt(0) == '+') {
            s = s.substring(1);
        }
        long convertedNum = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!Character.isDigit(ch)) {
                break;
            }
            convertedNum = convertedNum * 10 + (ch - '0');
            // -2147483648 to 2147483647.  9,223,372,036,854,775,807
        }
        convertedNum = sign * convertedNum;
        if (convertedNum >= Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (convertedNum <= Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return (int) convertedNum;
    }

    public static void main(String[] args) {

        int[] nums = {100, 200, 300, 400};
        System.out.println(myAtoi("9223372036854775808"));
        int[] a = {1,2,3,4,5};
        int answer = minSubArrayLen(11,a);
        System.out.println(":::::::::::::"+answer);
    }
}
