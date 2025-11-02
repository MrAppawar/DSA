import java.util.ArrayList;

public class RecursionString {

    public static void main(String[] args) {
        String input = "absdggjsaakdapplxx";
        System.out.println(input);
        String ans = "";
        skip(ans,input);
        System.out.println(ans);
        System.out.println(skip(input));
        System.out.println("  ------- " +skipPortion(input,"apple"));
        System.out.println(skipPortion(input,"app","apple"));
        System.out.println("  ------- ");
        subSeq("","abc");
        System.out.println("  ------- ");
        System.out.println(subSeqReturnArray("","abc"));
        System.out.println("  ------- ");
        int[] ipArray = {2,3,5,7,8,9,7};
        System.out.println(isSorted(ipArray,1));
        System.out.println(findElement(ipArray,9,0));
        System.out.println("  ------- ");
        ArrayList<Integer> ansList = findElementAllIndex(ipArray,7,0);
        System.out.println(ansList);
        System.out.println("  ------- ");
        int[] ipArray1 = {5,7,8,9,2,3,4};
        System.out.println("BSR "+searchingTargetByBinarySearchRecursively(ipArray1,7,0,ipArray1.length-1));
    }

    public static void skip(String process, String unProcess){
        if(unProcess.isEmpty()){
            System.out.println("done "+process);
            return;
        }
        char x = unProcess.charAt(0);
        if(x == 'a'){
           skip(process,unProcess.substring(1));
        }else{
            skip(process + x,unProcess.substring(1));
        }
    }

    public static String skip(String unProcess){
        if(unProcess.isEmpty()){
            return "";
        }
        char x = unProcess.charAt(0);
        if(x == 'a'){
           return skip(unProcess.substring(1));
        }else{
            return x + skip(unProcess.substring(1));
        }
    }

    public static String skipPortion(String unProcess, String portion){
        if(unProcess.isEmpty()){
            return "";
        }
        if(unProcess.startsWith(portion)){
            return skipPortion(unProcess.substring(portion.length()),portion);
        }else{
            return unProcess.charAt(0) + skipPortion(unProcess.substring(1),portion);
        }
    }

    //removing app not apple
    public static String skipPortion(String unProcess, String portion,String target){
        if(unProcess.isEmpty()){
            return "";
        }
        if(unProcess.startsWith(portion) && !unProcess.startsWith(target)){
            return skipPortion(unProcess.substring(portion.length()),portion,target);
        }else{
            return unProcess.charAt(0) + skipPortion(unProcess.substring(1),portion,target);
        }
    }

    //subset of string
    public static void subSeq(String ansString , String input){
        if(input.isEmpty()){
            System.out.println(ansString+" ");
            return;
        }
        char ch =  input.charAt(0);
        subSeq(ansString + ch , input.substring(1));
        subSeq(ansString , input.substring(1));
    }

    public static ArrayList<String> subSeqReturnArray(String ansString , String input){
        if(input.isEmpty()){
        ArrayList<String> list = new ArrayList<>();
           list.add(ansString);
           return list;
        }
        char ch =  input.charAt(0);
        ArrayList<String> left  = subSeqReturnArray(ansString + ch , input.substring(1));
        ArrayList<String> right = subSeqReturnArray(ansString , input.substring(1));
        left.addAll(right);
        return left;
    }

    //cheacking Array is sorted or not by recursive approach
    public static boolean isSorted(int[] array , int index){
        if(array.length-1 == index){
            return true;
        }
        return array[index] <= array[index+1] && isSorted(array,index+1);
    }


    public static int findElement(int[] arr,int target, int index){
       if(arr.length == index){
           return -1;
       }
       if(arr[index] == target){
           return index;
       }else{
           return findElement(arr,target,index+1);
       }
    }

    public static ArrayList<Integer> findElementAllIndex(int[] arr,int target, int index){
        ArrayList<Integer> list = new ArrayList<>();
        if(arr.length == index){
            return list;
        }
        if(arr[index] == target){
            list.add(index);
        }
        ArrayList<Integer> l1 = findElementAllIndex(arr,target,index+1);
        list.addAll(l1);
        return list;
    }

    //searching element in the rotated sorting array by binary search in recursive approach
    public static int searchingTargetByBinarySearchRecursively(int[] array,int target,int start,int end){
        if(start>end){
            return -1;
        }
        int mid = start + (end - start)/2;
        if(target == array[mid]){
            return mid;
        }
        if(array[start] <= array[mid]){
            if(target >= array[start] && target <= array[mid]){
                //  end = mid-1;
                return searchingTargetByBinarySearchRecursively(array,target,start,mid-1);
            }else{
                //start = mid+1;
                return searchingTargetByBinarySearchRecursively(array,target,mid+1,end);
            }
        }
        if(target <= array[end] && target >= array[mid]){
            //start = mid+1;
            return searchingTargetByBinarySearchRecursively(array,target,mid+1,end);
        }else{
            //start = mid-1;
            return searchingTargetByBinarySearchRecursively(array,target,mid-1,end);
        }

    }
}
