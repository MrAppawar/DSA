package recursion;

import java.util.ArrayList;
import java.util.List;

public class Striver {

//    public static void printF(int index,int[] arr,int n,List<Integer> ds ){
//        if(index == n){
//            System.out.println("visited here");
//            System.out.println(ds);
//            return;
//        }
//        printF(index+1,arr,n,ds);
//        ds.add(arr[index]);
//        System.out.println("in recursion : "+ds);
//        printF(index+1,arr,n,ds);
//        ds.remove(arr[ds.size() - 1]);
//    }

    public static void printSubsequences(int[] arr, int index,
                                         ArrayList<Integer> path)
    {
        // Print the subsequence when reach
        // the leaf of recursion tree
        if (index == arr.length)
        {
            // Condition to avoid printing
            // empty subsequence
            if (path.size() > 0)
                System.out.println(path);
        }
        else{
            // Subsequence without including
            // the element at current index
            printSubsequences(arr, index + 1, path);
            path.add(arr[index]);
            // Subsequence including the element
            // at current index
            printSubsequences(arr, index + 1, path);

            // Backtrack to remove the recently
            // inserted element
            path.remove(path.size() - 1);
        }

        }

//        gfg : Find all possible palindromic partitions of a String
//    public static void palindromicPartitionsOfString(int index,String s,List<List<String>> partition,ArrayList<String> current){
//        if(s.length() == index){
//            partition.add(new ArrayList<String>(current));
//            return;
//        }
//        String curr = "";
//        for(int i=index; i<s.length(); i++){
//            curr += s.charAt(i);
//            if(isPalindrome(curr)){
//                current.add(curr);
//                //recursively call for remaining string
//                palindromicPartitionsOfString(index+1,s,partition,current);
//
//                //bacttracking
//                current.remove(current.size()-1);
//            }
//        }
//    }

//    public static void printingPalindrome(String s,List<List<String>> partition,ArrayList<String> current){
//        if(s.length() == 0){
//            partition.add(new ArrayList<String>(current));
////            System.out.println(ans);
//            return;
//        }
//        for(int i=0; i<s.length(); i++){
//            String prefix = s.substring(0,i+1);
//            String rem = s.substring(i+1);
//            if(isPalindrome(prefix)){
//                current.add(prefix);
//                printingPalindrome(rem,partition,current);
//                current.remove(current.size()-1);
//            }
//        }
//    }

    public static void combintion(int currentBox,int totalBox,int selSoFor,int totalSel,String ansSoFor){

        if(currentBox > totalBox){
            if(selSoFor == totalSel){
                System.out.println(ansSoFor);
            }
            return;
        }
        //selected
        combintion(currentBox+1,totalBox,selSoFor+1,totalSel,ansSoFor+"i");
        //not selected
        combintion(currentBox+1,totalBox,selSoFor,totalSel,ansSoFor+"_");
    }
    
    public static void main(String[] args) {

        int[] arr = {3,1,2};
//        int n =3;
//        List<Integer> ds =new ArrayList<>();
//        printF(0,arr,n,ds);
        ArrayList<Integer> path = new ArrayList<>();
        printSubsequences(arr,0,path);

        List<List<String>> partition = new ArrayList<>();
        ArrayList<String> current = new ArrayList<>();
        String question = "pep";
//        palindromicPartitionsOfString(0,question,partition,new ArrayList<String>());

//        System.out.println(isPalindrome("ram"));
        List<List<String>> partition1 = new ArrayList<>();
        ArrayList<String> current1 = new ArrayList<>();
//        printingPalindrome("pep",partition1,current1);
        System.out.println(partition1);
        System.out.println("-----------combination------------");
        combintion(1,4,0,2,"");
    }
}
