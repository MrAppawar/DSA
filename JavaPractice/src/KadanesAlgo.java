import java.util.*;
public class KadanesAlgo {

    //Time Complexity -> O(n) and Space Complexity -> O(1)
    public static int maxSubarraySum(int[] array){
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        // {1, 2, 3, -2, 5};
        //{-1,-2,3,-3,-4}
        for(int i=0;i<array.length;i++){
           sum += array[i];
           if(sum > maxSum){
               maxSum = sum ;
           }
           if(sum < 0){
               sum = 0;
           }
        }
        return maxSum;
    }

    public static int lengthOfLongestSubstring(String s) {
        int maxSubStringLength = 1;
        if(s.length() == 0){
            return 0;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(s.charAt(0)));
        for (int i = 1; i < s.length() - 1; i++) {
            String ch = String.valueOf(s.charAt(i));
            if (!sb.toString().contains(ch)) {
                sb.append(s.charAt(i));
            } else {
                sb.setLength(0);
                sb.append(ch);
            }
            if (sb.length() > maxSubStringLength) {
                maxSubStringLength = sb.length();
            }
        }
        return maxSubStringLength;
    }

    public static int romanToInt(String s) {
        Map<Character, Integer> romanInteger = new HashMap<>();
        romanInteger.put('I', 1);
        romanInteger.put('V', 5);
        romanInteger.put('X', 10);
        romanInteger.put('L', 50);
        romanInteger.put('C', 100);
        romanInteger.put('D', 500);
        romanInteger.put('M', 1000);
        int num = 0;
        for(int i=s.length()-1; i>=0; i--){
            int n = romanInteger.get(s.charAt(i));
            if(n > num || n == num){
                num += n;
            }else if(n > num){
                num += n;
            }
        }
        return num;
    }
    //1534236469 96
    public static int reverse(int x) {
        int reverseNum = 0;
        while(x != 0){
            int lastDigit = x%10;
            reverseNum = (10*reverseNum) + lastDigit;
            x = x/10;
        }
        return reverseNum;
    }

    private static boolean isVowel(char c){
        String vowel = "aeiouAEIOU";
        if(vowel.indexOf(c) != -1){
            return true;
        }
        return false;
    }

    public static String reverseVowels(String s) {
        int left = 0 , right = s.length()-1;
        char[] charArray = s.toCharArray();
        while(left<right){
            char leftChar = charArray[left];
            char rightChar = charArray[right];
            if(isVowel(leftChar) && isVowel(rightChar) && !"leftChar".equals("rightChar")){
                char temp = leftChar;
                charArray[left] = rightChar;
                charArray[right] = temp;
                left++;
                right--;
            }else{
                if(!isVowel(leftChar)){
                    left++;
                }
                if(!isVowel(rightChar)){
                    right--;
                }
            }
        }
        return String.valueOf(charArray);
    }

    public static int firstUniqChar(String s) {
        Map<Character,Integer> hmap = new HashMap<>();
        for(int i=0;i<s.length();i++){
//            if(!hmap.containsKey(s.charAt(i))){
                hmap.put(s.charAt(i),i);
//            }
        }
        int index = Integer.MAX_VALUE;
        for(Map.Entry<Character,Integer> m:hmap.entrySet()){
            if(m.getValue() < index){
               index = m.getValue();
            }
        }
        return index != Integer.MAX_VALUE?index:-1;
    }

    public static boolean isPalindrome(String s) {
        String s1 = s.replaceAll("[\\W]", "\\\\$0").toLowerCase();
        int left = 0;
        int right = s1.length()-1;
        while(left<=right){
            if(s1.charAt(left) != s1.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args){
        int[] nums1 = {-2,1,-3,4,-1,2,1,-5,4};
//        int[] nums1 = {-1,-2,3,-3,-4};
        System.out.println(maxSubarraySum(nums1));
//        System.out.println(lengthOfLongestSubstring("au"));
//        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
//        System.out.println("vowel" +firstUniqChar("aabb"));
//        8463847412
    }
}

