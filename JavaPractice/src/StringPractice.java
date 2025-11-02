import java.util.*;

public class StringPractice {

    // Minimum times A has to be repeated such that B is a substring of it

    public static int minRepeats(String a, String b){
        int count = 1;
        if(a.equals(b) || a.contains(b)){
            return count;
        }
        String res = a;
        while(res.length() <= b.length()){
            res = res + a;
            count++;
            if(res.contains(b)){
                return count;
            }
        }
        res = res + a ;
        if(res.contains(b)){
            return count++;
        }
        return -1;
    }

//    public static int findIndex(String s){
//        int leftOpeningBracket = 0 , rightOpeningBracket = 0;
//        int left = -1 , right = s.length();
//        int leftPointer = 0 , rightPointer = s.length() -1 ;
//        while(left < right && left == right){
//            if(Objects.equals(s.charAt(leftPointer), '(')){
//                leftOpeningBracket++;
//                leftPointer++;
//            }
//            if(Objects.equals(s.charAt(rightPointer), ')')){
//                rightOpeningBracket++;
//                rightPointer--;
//            }
//        }
//    }

    // to check a String is palindrome or not
    public static boolean isPalindrome(String word){
        char [] charArray = word.toCharArray();
        int start = 0, end = word.length()-1;
        while(start < end){
            if(charArray[start] != charArray[end]){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    //reverse String by Using Stack Data Structure
    //ABCD ->DCBA
    public static String reverseByUSingStack(String str){
       char[] chars = str.toCharArray();
        Stack<Character> stack = new Stack<>();
        for(Character c:chars){
           stack.push(c);
        }
        for(int i=0;i<str.length();i++){
            chars[i] = stack.pop();
        }
        return new String(chars);
    }

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> hmap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int value = 1;
            if (hmap.containsKey(ch)) {
                value = hmap.get(ch);
                value++;
            }
            hmap.put(ch, value);
        }
        for (int j = 0; j < t.length(); j++) {
            char ch = t.charAt(j);
            if (!hmap.containsKey(ch) || hmap.get(ch) == 0) {
                return false;
            } else {
                int decrement = hmap.get(ch);
                decrement--;
            }
        }
        return true;
    }

    public static boolean wordPattern(String pattern, String s) {
        String[] strArray = s.split(" ");
        if(pattern.length() != strArray.length){
            return false;
        }
        Map<Character,String> hMap = new HashMap<>();
        for(int i=0; i<pattern.length(); i++){
            if(hMap.containsKey(pattern.charAt(i))){
                if(hMap.get(pattern.charAt(i)).equals(strArray[i])){
                    return false;
                }
            }else{
                if(hMap.containsValue(strArray[i])){
                    return false;
                }
                hMap.put(pattern.charAt(i),strArray[i]);
            }
        }
        return true;
    }

    public static boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        int sum = 0;
        while (n > 0) {
            int rem = n % 10;
            sum += rem * rem;
            n = n / 10;
            if (sum == 1 && n < 0) {
                return true;
            }
            if (n == 0  && !set.contains(n)) {
                set.add(sum);
                n = sum;
            }
        }
        return false;
    }

    public static void reverseString(char[] s,int i ,int j){
        if(i>j){
            return ;
        }
        char temp = s[i];
        s[i] = s[j];
        s[j] = temp;
        reverseString(s,++i,--j);
    }

    public static void recrusiveArray(int[] array,int index,int n){
        if(index == n){
            return;
        }
        array[index] = index+1;
        recrusiveArray(array,++index,n);
    }

    public static String largestOddNumber(String num) {
        char [] charArray = num.toCharArray();
        int oddNum = 0;
        int maxOddNum = 0;
        for(int i=0; i<charArray.length; i++){
            oddNum = (oddNum * 10) + (charArray[i] - '0');
            if(oddNum%2==1 && maxOddNum < oddNum){
                maxOddNum = oddNum;
            }
        }
        return maxOddNum == 0?"":String.valueOf(maxOddNum);
    }

    //isomophic String Solution
    public static boolean areIsomorphic(String s1,String s2)
    {
        if(s1.length() != s2.length()){
            return false;
        }
        // HashMap<Character,Character> map = new HashMap<>();
        // for(int i=0; i<s1.length();i++){
        //     if(map.containsKey(s1.charAt(i)) && !map.get(s1.charAt(i)).equals(s2.charAt(i))){
        //         return false;
        //     }else{
        //         if(map.containsValue(s2.charAt(i))){
        //             return false;
        //         }
        //         map.put(s1.charAt(i),s2.charAt(i));
        //     }
        // }
        int[] seenS1 = new int[256];
        int[] seenS2 = new int[256];
        for(int i=0; i<s1.length(); i++){
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            if(seenS1[c1] != seenS2[c2]){
                return false;
            }
            seenS1[c1] = i+1;
            seenS2[c2] = i+1;
        }
        return true;
    }
    public static void main(String[] args) {
//        String a = "abcd";
//        String b = "cdabcdab";
//        String a = "ab";
//        String b = "cab";
//        System.out.println("-------min count to get String B-----------");
//        System.out.println(minRepeats(a,b));
//        System.out.println("--------------");
//        System.out.println(isHappy(19));
//        System.out.println(wordPattern("abba","dog cat cat dog"));
        char[] ch = {'A','T','U','L'};
        reverseString(ch,0,ch.length-1);
//        System.out.println(String.valueOf(ch));
        int[] array = new int[5];
        recrusiveArray(array,0,array.length);
//        for(Integer c: array){
//            System.out.print(c+" ");
//        }

//        System.out.println("Answer: "+largestOddNumber("4206"));
        areIsomorphic("app","egy");
    }
}
