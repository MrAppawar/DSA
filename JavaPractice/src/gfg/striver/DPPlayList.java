package gfg.striver;

import java.util.Arrays;

public class DPPlayList {

    public static int fiboDP(int n, int[] dp) {
        if(n <= 1){
            return n;
        }
        if(dp[n] != 0){
            return dp[n];
        }
        //memoization technique
        // time complexity : o(N)
        // space complexity: o(N)-recursive stack and o(N)- dp array
        dp[n] = fiboDP(n-1,dp) + fiboDP(n-2,dp);
        return dp[n];
    }

    // TAbulation Technique to avoid extra space
    // Time complexity: o(N)
    // Space complexity: o(1);
    public static int fiboTabulation(int n){
        int firstNo = 1;
        int secondNo = 1;
        int fibo = 0;
        for(int i=2; i<n; i++){
            fibo = firstNo + secondNo;
            firstNo = secondNo;
            secondNo = fibo;
        }
        return fibo;
    }

    public static int climbingStairs(int n){
        if(n <= 1){
            return n;
        }
        int left = climbingStairs(n-1);
        int right = climbingStairs(n-2);
        return left+ right;
    }
    public static void recursiveWay(int n,int[] count){
        if(n <= 0){
            if(n==0){
                count[0]++;
            }
           return;
        }
        // 1 step choice
        n--;
        recursiveWay(n,count);
        n++;
        // 2 step choice
        n = n-2;
        recursiveWay(n,count);
        n = n-2;
    }

    public static int stairsCount(int n){
        int count[] ={0};
        recursiveWay(n,count);
        return count[0];
    }

    // given a distance n find no of ways to cover distance in 1 step , 2 step, 3 step
    public static int countingWays(int n,int[] memo){
        if(n < 0){
            return  0;
        }
        if(n == 0){
            return 1;
        }
        if(memo[n] != -1){
            return memo[n];
        }
        int ways = countingWays(n-1,memo) + countingWays(n-2,memo) +countingWays(n-3,memo);
        memo[n] = ways;
        return ways;
    }

    public static int countingWays2(int n){
        int[] tabulation = new int[n+1];
        tabulation[0] = 1;
        tabulation[1] = 1;
        tabulation[2] = 2;
        //we can optimize this Space Complexity : o(N)
        for(int i=3; i<=n; i++){
            tabulation[i] =  tabulation[i-1] +
            tabulation[i-2 ] +
            tabulation[i-3 ];
        }
        return tabulation[n];
    }

    //Maximum Product cutting
    
    public static void main(String[] args) {

        int n = 6;
        int dp[] = new int[n+1];
        System.out.println(fiboDP(n,dp));
        System.out.println(fiboTabulation(n));

        System.out.println(climbingStairs(5));

        int input = 7;
        int[] ip = new int[input+1];
        Arrays.fill(ip,-1);

        System.out.println("count ways");
        System.out.println(countingWays(input,ip));
        System.out.println(countingWays2(7));
    }
}
