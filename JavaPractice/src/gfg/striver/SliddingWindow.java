package gfg.striver;

import java.util.*;

public class SliddingWindow {

    //max consecutive ones in binary array

    //brute force
//    1004 739
    public static int maxConsecutiveOnesBrute(int[] input,int k){
        int maxLen = 0;
//        int sp = 0, ep = 0;
        //{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
        for(int i=0; i<input.length; i++){
            int zeros = 0;
            for(int j=i; j<input.length; j++){
                if(input[j] == 0){
                    zeros++;
                }
                if(zeros <= k){
                    int len = j-i+1;
                    maxLen = Math.max(maxLen,len);
                }else{
                    break;
                }
            }
        }
        return maxLen;
    }
    public static int maxConsecutiveOnes(int[] input,int k){
        int maxLen = 0, r = 0 , l = 0, zeros = 0;
        while(r<input.length){
            if(input[r] == 0){
                zeros++;
            }
            while(zeros > k){
               if(input[l] == 0){
                   zeros--;
               }
               l++;
            }
            if(zeros <= k){
                maxLen = Math.max(maxLen,r-l+1);
            }
            r++;
        }
        return maxLen;
    }

    //longest substring with at most k distinct character
    public static int longestSubstringwithDistinctChar(String s, int k){
        int maxLength = 0 , l= 0 , r = 0;
        Map<Character,Integer> map = new HashMap<>();
        while(r < s.length()){
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            while(map.size() > k){
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                if(map.get(s.charAt(l))==0){
                    map.remove(s.charAt(l));
                }
                l++;
            }
            if(map.size()<=k){
                maxLength = Math.max(maxLength,r-l+1);
            }
            r++;
        }
        return maxLength;
    }
    public static void main(String[] args) {
        int []nums = {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
        int k = 3;
        System.out.println(maxConsecutiveOnesBrute(nums,k));
        System.out.println(maxConsecutiveOnes(nums,k));
        System.out.println(longestSubstringwithDistinctChar("eceba",2));
        Set<Integer> ilist = new HashSet<>(3);
        System.out.println(ilist.size());
    }
}
