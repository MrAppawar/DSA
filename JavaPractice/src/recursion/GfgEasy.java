package recursion;

import java.util.*;

public class GfgEasy {

    // getting maximum element by recursive way
    public static int getMaximumElement(int[] inputArray,int elementIndex){
        if(elementIndex == inputArray.length-1){
            return inputArray[inputArray.length-1];
        }
        return Math.max(inputArray[elementIndex],getMaximumElement(inputArray,elementIndex+1));
    }

    //getting Minimum element by recursive way
    public static int getMinimumElement(int[] inputArray,int eleIndex){
        if(eleIndex == 0){
            return inputArray[0];
        }
        return Math.min(inputArray[eleIndex],getMinimumElement(inputArray,eleIndex-1));
    }
    public static boolean isPalindrome(String s,int startIndex , int endIndex){
        if(startIndex >= endIndex && s.charAt(startIndex) == s.charAt(endIndex)){
            return true;
        }
        if(s.charAt(startIndex) != s.charAt(endIndex)){
            return false;
        }
        return isPalindrome(s,startIndex+1,endIndex-1);
//        return true;
    }

    // printing fibon series in reverse order
    public static void printingFiboSeries(int n, int a ,int b){
        if(n>0){
//            System.out.print(a + " ");
            printingFiboSeries(n-1,b,a+b);
            System.out.print(a + " ");
        }
    }

    // palindrome Partitioning
    public static void func(int index, String s, List<String> path, List<List<String>> res){
        if(index == s.length()){
            res.add(new ArrayList<>(path));
        }
        String temp = "";
        for(int i=index; i<s.length(); i++){
            temp += s.charAt(i);
            if(isPalindrome(temp)){
                path.add(temp);
                func(index+1,s,path,res);
                path.remove(path.size()-1);
            }
        }
    }

    public static boolean isPalindrome(String s){
        int stringLength = s.length(), start = 0 , end = stringLength-1;
        while(start <= end){
            if(s.charAt(start++) != s.charAt(end--)){
                return false;
            }
        }
        return true;
    }

    public static List<List<String>> getPalindromeStrings(String s){
        List<List<String>> res = new ArrayList<>();
        List<String> path = new ArrayList<>();
        func(0,s,path,res);
        return res;
    }

    //reverse a number by recursive approach
    public static int getReverseNumber(int n,int ans){
        if(n <= 0){
            return ans;
        }
        int rem = n%10; //12321%10 = 1
        ans = (ans*10) + rem;
        return getReverseNumber(n/10,ans);
    }

    public static void patternPrint(int n,int m){
        if(n <= 0){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        patternPrint(n-m,m);
        System.out.println(n);
    }

    //subsequence or subset pattern (pick or not picK
    public static void subset(String s,int index,StringBuilder ans){
        if(index >= s.length()){
            System.out.println("*");
            System.out.println(ans.toString());
            return;
        }
        // pick
        ans.append(s.charAt(index));
        subset(s,index+1,ans);
        ans.deleteCharAt(ans.length()-1);

        //not pick
        subset(s,index+1,ans);
    }

    // input array contains duplicate elemnet
    private static void recSubset(int[] nums,int index,List<List<Integer>> res,List<Integer> subset){
//        if(index >= nums.length){
            res.add(new ArrayList<>(subset));
//            return;
//        }
        for(int i=index; i<nums.length; i++){
            if(i > index && nums[i] == nums[i-1]){
                continue;
            }
            subset.add(nums[index]);
            recSubset(nums,index+1,res,subset);
            subset.remove(subset.size()-1);
        }

        //not pick
//        recSubset(nums,index+1,res,subset);
    }
    //to print all the permutation combintion of array with k length
    public static void permutationCombination(int[] inputArray,int k,List<List<Integer>> result,List<Integer> validCombination,boolean[] isPresent ){
        if(k == validCombination.size()){
            result.add(new ArrayList<>(validCombination));
        }
        for(int i=0; i<inputArray.length; i++){
            if(!isPresent[i]){
                validCombination.add(inputArray[i]);
                isPresent[i] = true;
                permutationCombination(inputArray,k,result,validCombination,isPresent);
                isPresent[i] = false;
                validCombination.remove( validCombination.size()-1);
            }
        }
//        return result;
    }

    //without consecutive one binary String
    public static  void getBinaryString(StringBuilder binaryString,int length,List<String> binaryStringList){
        if(binaryString.length() == length){
            binaryStringList.add(binaryString.toString());
            return;
        }
        //two choices 0 and 1
        //append 0
        binaryString.append("0");
        getBinaryString(binaryString,length,binaryStringList);
        binaryString.deleteCharAt(binaryString.length()-1);
        //append 1
        if(binaryString.isEmpty() || binaryString.charAt(binaryString.length()-1) != '1'){
            binaryString.append("1");
            getBinaryString(binaryString,length,binaryStringList);
            binaryString.deleteCharAt(binaryString.length()-1);
        }
    }
    public static void main(String[] args){

        int[] inputArray = {1, 4, 3, -5, -4, 8, 6};
        int result = getMaximumElement(inputArray,0);
        System.out.println(result);
        int min = getMinimumElement(inputArray,inputArray.length-1);
        System.out.println(min);
        System.out.println(isPalindrome("m",0,0));

        printingFiboSeries(7,0,1);

        System.out.println("//////////////////////////");
        String inputString = "aabb";
        List<List<String>> ans = getPalindromeStrings(inputString);
        System.out.println(ans);

        System.out.println(getReverseNumber(1234,0));

        patternPrint(16,5);
        int[] ip = {1,2,3,4};
        // {a,b,c,d,e,f,g,h,i}
        boolean[] map = new boolean[ip.length];
        List<Integer> combinationPath = new ArrayList<>();
        List<List<Integer>> combinationPathAns = new ArrayList<>();
        permutationCombination(ip,2,combinationPathAns,combinationPath,map);
        System.out.println(combinationPathAns);
        System.out.println("---------------");
        System.out.println("---------------");
        subset("abc",0,new StringBuilder());

        int numsIp[] = {1,2,2};
        List<List<Integer>> ans11 = new ArrayList<>();
        List<Integer> sub= new ArrayList<>();
        recSubset(numsIp,0,ans11,sub);
        System.out.println("---------------");
        System.out.println("---------------");
        System.out.println(ans11);

        //binary String
        System.out.println(";;;;;;;;;;;;;;;;;;;;;;;;");
        List<String> binaryAnsList = new ArrayList<>();
        getBinaryString(new StringBuilder(),3,binaryAnsList);
        System.out.println(binaryAnsList);
    }
}
