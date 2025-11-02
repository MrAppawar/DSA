package gfg;

import java.util.Arrays;
import java.util.Stack;

public class StackGFG {

    public static void NextGreaterElement(int[] arr){
        Stack<Integer> s = new Stack<>();
        int element , next;
        s.push(arr[0]);
        for (int i=1; i<arr.length;i++){
            next = arr[i];
            if(!s.isEmpty()){
                element =  s.pop();
                while(element < next){
                    
                }
            }
        }
    }

    //{1, 6, 4, 10, 2, 5}
    public static int[] nearestSmallerElement(int[] ip){
        int n = ip.length;
        int [] op = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=0; i<n; i++){
            while(!stack.isEmpty() && stack.peek() > ip[i]){
                stack.pop();
            }
            op[i] = stack.empty()?-1:stack.peek();
            stack.push(ip[i]);
        }
        return op;
    }

    public static int[] nearestGretestElement(int[] ip){
        int n = ip.length;
        int[] op = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=n-1; i>=0; i--){
            while(!stack.isEmpty() && stack.peek() > ip[i]){
                stack.pop();
            }
            op[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(ip[i]);
        }
        return op;
    }

    public static  int[] previousSmallestElement(int[] a){
        int n = a.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack();
        for(int i=0; i<n; i++){
            while(!stack.isEmpty() && a[stack.peek()] > a[i]){
                stack.pop();
            }
            ans[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(i);
        }
        return ans;
    }

    public static  int[] nextSmallestElement(int[] a){
        int n = a.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack();
        for(int i=n-1; i>=0; i--){
            while(!stack.isEmpty() && a[stack.peek()] >= a[i]){
                stack.pop();
            }
            ans[i] = stack.isEmpty()?n:stack.peek();
            stack.push(i);
        }
        return ans;
    }

    //Sum of Subarray Minimum time = o(N2) space = O(1)
    public static int sumofSubarrayMinimum(int[] a){
        int sum = 0, n = a.length;
        for(int i=0; i<n; i++){
            int min = a[i];
            for(int j=i; j<n; j++){
               min = Math.min(min,a[j]);
               sum += min;
            }
        }
        return sum;
    }

    // O(N) O(N)
    public static int sumofSubarrayMinimum1(int[] a){
        int sum = 0, n = a.length;
        int [] nse = nextSmallestElement(a);
        System.out.println(Arrays.toString(nse));
        int[] pse = previousSmallestElement(a);
        System.out.println(Arrays.toString(pse));
        for(int i=0; i<n; i++){
           int left = i - pse[i];
           int right = nse[i] - i;
           sum = sum+(left*right*a[i]);
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] input = {1, 6, 4, 10, 2, 5};
        int[] output = nearestSmallerElement(input);
        int[] output1 = nearestGretestElement(input);
        System.out.println(Arrays.toString(output));
        System.out.println(Arrays.toString(output1));
        int [] minSum = {71,55,82,55};
        System.out.println(sumofSubarrayMinimum1(minSum));
    }
}
