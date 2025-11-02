import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MooreVotingAlgo {

    //majority element
    public static int majorityElement(int[] array){
        int count = 0;
        int element = -1;
        for(int i=0; i<array.length; i++){
            if(count==0){
                element = array[i];
            }
            if(array[i] == element){
                count++;
            }else{
                count--;
            }
        }
        return element;
    }


    //Equlibirium point
    public static int EqulibiriumPoint(int[] array){
        if(array.length==1){
            return 0;
        }
        int  leftSum=0,rightSum=0,totalSum=0;

        for(int i=0;i<array.length;i++){
            totalSum = totalSum + array[i];
        }
        for(int i=1;i<array.length-1;i++){
            leftSum = leftSum + array[i-1];
            rightSum = totalSum - leftSum -  array[i];
            if(leftSum == rightSum){
                return i;
            }
        }
        return-1;
    }

    //leader in Array
//    {16,17,4,3,5,2}
//    {1,2,3,4,0}
//    {5,4,3,2,1}
    public static int[] leadersInArray(int[] array, int length){
        int[] leaderofArray = new int[array.length];
        int tempLeader = 0;
        int index = 0;

        for (int i=array.length-1;i>=0;i--){
            if(tempLeader< array[i]){
                tempLeader = array[i];
                leaderofArray[index]=array[i];
                index++;
            }
        }
        return leaderofArray;
    }

//    Next Greater Element
    public static int[] nextLargerElement(int[] array, int n){
        //[1 3 2 4] -> [3 4 4 -1]
        int[] ansList = new int[n];
        int greaterElement = array[n-1];
        for(int i=n-2; i>=0; i--){
            if(array[i]>greaterElement && array[i]>array[i+1]){
                greaterElement = array[i];
                ansList[i]=-1;
            }
            else if(array[i]<greaterElement && array[i]<array[i+1]){
                ansList[i]=array[i+1];
            }else{
                ansList[i]=greaterElement;
            }
        }
        ansList[n-1]=-1;
        return ansList;
    }

    // checking two array's are equal or not
    public static boolean isEqualGivenArrays(int[] array1 , int[] array2 , int length){
        Map<Integer,Integer> storingArrayInMap = new HashMap<>();
        for (int i =0; i<length ; i++){
          if(storingArrayInMap.containsKey(array1[i])){
              int newValue = storingArrayInMap.get(array1[i]);
              storingArrayInMap.put(array1[i],++newValue);
          }else{
              storingArrayInMap.put(array1[i],1);
          }
        }
        for (int i =0; i<length ; i++){
            if(!storingArrayInMap.containsKey(array2[i]) || storingArrayInMap.get(array2[i]) == 0){
                return false;
            }else{
                int decreaseCount = storingArrayInMap.get(array2[i]);
                decreaseCount--;
            }
        }
        return true;
    }

    //Find triplets with zero sum
    public static int  findTriplets(int[] array, int n){
        if(array.length<2){
            return 0;
        }
        Arrays.sort(array);
        for(int i=0; i<n-2-1; i++){
            int x = array[i];
            int l = array[i+1];
            int r = array[n-1];
            while(l<r){
                if(x+l+r==0){
                    return 1;
                } else if (x+l+r<0) {
                    l++;
                }else{
                    r--;
                }
            }
        }
        return 0;
    }

    //Find Indexes of a subarraywith given sum
    public static ArrayList<Integer> subarraySum(int[] array,int n ,int s){
        int sum = 0 , left = 0,right = 0;
        ArrayList<Integer> resultList = new ArrayList<>();
        // {1,2,3,7,5}
        for(int i=0; i<n; i++){
          sum = sum + array[i];
          if(sum < s){
              right++;
          }else if(sum > s){
              sum = sum - array[left];
              left++;
              if(sum == s){
                  resultList.add(left+1);
                  resultList.add(right+1);
                  break;
              }
          }else{
              resultList.add(left+1);
              resultList.add(right+1);
              break;
          }
        }
        return resultList;
    }

    public static int[] subarraySum1(int[] array,int n ,int s){
        int i = 0, j = 0;
        int[] result = new int[2];
        long sum = array[0];
        while (i < n && j < n)
        {
            if (sum == s)
            {
                result[0] = i+1;
                result[1] = j+1;
                return result;
            }
            else if (sum > s && i + 1 <= j)
            {
                sum -= array[i++];
            }
            else
            {
                sum += array[++j];
            }
        }
        return result;
    }

    //Sort an array of 0s, 1s and 2s
    public static void sort012(int[] array,int n){
        //{0 2 1 2 0}
        int low=0,mid=0,high=n-1;
        while(mid<=high){
            if(array[mid]==0){
                swap(array,mid,low);
                mid++;
                low++;
            }else if(array[mid]==1){
                mid++;
            }else{
                swap(array,mid,high);
                high--;
            }
        }
    }
     private static void swap(int[] array,int low,int mid ){
        int temp = array[low];
        array[low] = array[mid];
        array[mid] = temp;
     }

//     K-th element of two Arrays
    public static int kthElement(int[] array1, int lengthArray1, int[] array2, int lengthArray2, int k){
        int answer = -1, array1pointer = 0, array2pointer = 0;
        boolean isValid = true;
        if(lengthArray1 == 0 && k <= lengthArray2){
            answer =  array2[k-1];
        }else if(lengthArray2 == 0 && k <= lengthArray1){
            answer =  array1[k-1];
        }
        int[] storingdata = new int[lengthArray1+lengthArray2];
        for(int i=0; i<lengthArray1+lengthArray2; i++){
            if(isValid){
            if(array1[array1pointer] <= array2[array2pointer] && array1pointer < lengthArray1){
                storingdata[i] = array1[array1pointer];
                array1pointer++;
            }else if(array1[array1pointer] >= array2[array2pointer] && array2pointer < lengthArray2){
                storingdata[i] = array2[array2pointer];
                array2pointer++;
            }
            isValid = !(array1pointer==lengthArray1 || array2pointer==lengthArray2);
            }else{
                if(array1pointer<lengthArray1){
                    storingdata[i] = array1[array1pointer];
                    array1pointer++;
                }else{
                    storingdata[i] = array2[array2pointer];
                    array2pointer++;
                }
            }
        }
        answer = storingdata[k-1];
        System.out.println(Arrays.toString(storingdata));
        return answer;
    }

    // while lopp
    public static int kthElement1(int[] array1, int lengthArray1, int[] array2, int lengthArray2, int k){
        int i=0, j=0, count=1;
        while(i<lengthArray1 && j<lengthArray2){
            if(array1[i]<= array2[j]){
                if(count==k){
                    return array1[i];
                }
                count++;
                i++;
            }else{
                if(count==k){
                    return array2[j];
                }
                count++;
                j++;
            }
        }
        while(i<lengthArray1){
            if(count==k){
                return array1[i];
            }
            count++;
            i++;
        }
        while(j<lengthArray2){
            if(count==k){
                return array2[j];
            }
            count++;
            j++;
        }
        return 0;
    }

    //Array Subset of another array
    public static boolean isSubset(int[] array1 , int n, int[] array2, int m){
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            if(map.containsKey(array1[i])){
               int value = map.get(array1[i]);
               map.put(array1[i],value++);
            }else{
                map.put(array1[i],1);
            }
        }
        for(Integer keyVal:array2){
            if(!map.containsKey(keyVal) || map.get(keyVal) == 0){
                return false;
            }else{
                int decreaseCount = map.get(keyVal);
                decreaseCount--;
            }
        }
        return true;
    }

    //Trapping Rain Water
    public static int trappingWater(int[] array, int n){
        int leftHigh=-1,rightHigh=-1;
        int mid = 0 + (n-0)/2;
        int left = mid,right=mid+1;
        int index = mid+1;
        while(0 <= index){
            if(right<=n-1){
                if(array[right] >= rightHigh){
                    rightHigh = array[right];
                    right++;
                }
           }
            if(left>=0){
                if(array[left] >= leftHigh){
                    leftHigh = array[left];
                    left--;
                }
            }
            index--;
        }
        return leftHigh;
    }

    //  Longest Common Prefix in an Array
    public static String longestCommonPrefix(String[] strs,int n){
         Arrays.sort(strs);
         String str1 = strs[0], lastStrs = strs[n-1];
         int index = 0;
         int len = str1.length()>lastStrs.length()?lastStrs.length():str1.length();
         while(index<len){
             if(str1.charAt(index)==lastStrs.charAt(index)){
                 index++;
             }else{
                 break;
             }
         }
         return index==0?"nothing":str1.substring(0,index);
    }

    //Anagram
    public static boolean isAnagram(String a1, String a2){
        Map<Character,Integer> map1 = frequencyOfCharInString(a1);
        Map<Character,Integer> map2 = frequencyOfCharInString(a2);
        return map1.equals(map2);
    }
    //helping Method for anagram
    private static Map<Character,Integer> frequencyOfCharInString(String s){
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            int freq = map.getOrDefault(c,0);
            map.put(c,++freq);
        }
        return map;
    }

    public static void main(String[] args) {

        int[] array = {7,7,5,7,5,1,5,7,5,5,7,7,5,5,5,5};
        System.out.println(majorityElement(array));
//        int[] a = {1,3,5,2,2};
        int[] a = {1,2,1};
//        int[] a = {1,3,2,5,6};
        int[] leaderArrayIp = {16,17,4,3,5,2};
        int[] bb = {1 ,3 ,2, 4};
        int[] bb1 = {6 ,8 ,0 ,1 ,3};

        System.out.println(EqulibiriumPoint(a));
        System.out.println("-----------Leader In Array--------");
        int[] ans = leadersInArray(leaderArrayIp,6);
        System.out.println(Arrays.toString(ans));
        System.out.println("-----------is Equal or not  2 Array--------");
        int[] arr1 ={1,2,5};
        int[] arr2 = {2,4,15};
        System.out.println(isEqualGivenArrays(arr1,arr2,3));
        System.out.println("----------nextLargerElement--------");
        int[] answer = nextLargerElement(bb1,5);
        System.out.println(Arrays.toString(answer));
        System.out.println("----------Find triplets with zero sum--------");
        int[] tripletInputArray = {1,2,3};
        System.out.println(findTriplets(tripletInputArray,3));
        System.out.println("----------SubArray--------");
//        int[] input = {1,2,3,7,5};
        int[] input =  {1,2,3,4,5,6,7,8,9,10};
//        System.out.println(subarraySum1(input,5,12));
        System.out.println( Arrays.toString(subarraySum1(input,10,15)));
        System.out.println("------sort012------");
        int[] sort = {0,2,1,2,0};
        sort012(sort,5);
        System.out.println( Arrays.toString(sort));
        System.out.println("--------kth Element --------");
        int[] a1= {2, 3, 6, 7, 9};
//        int[] a1 = {100, 112, 256, 349, 770};
        int[] a2= {1, 4, 8, 10};
//        int[] a2 = {72, 86, 113, 119, 265, 445, 892};
        int k = 5;
        System.out.println( kthElement1(a1,5,a2,7,k));
        System.out.println("--------trappingWater --------");
        int[] bbb1 = {6 ,8 ,0 ,1 ,3};
        System.out.println(trappingWater(bbb1,5));
        System.out.println("--------isSubset --------");
        int[] a11= {2, 3, 6, 7, 9};
//        int[] a1 = {100, 112, 256, 349, 770};
        int[] a22= {2, 3,7,11};
//        int[] a2 = {72, 86, 113, 119, 265, 445, 892};
        System.out.println( isSubset(a11,5,a22,3));
        System.out.println("--------longestCommonPrefix-------");
        String[] array123 =  {"flower", "zebra", "flat"};
        System.out.println(longestCommonPrefix(array123,3));
        System.out.println("------isAnagram-------");
        System.out.println(isAnagram("forgeeksgeeks","geeksforgeeks"));

    }

}
