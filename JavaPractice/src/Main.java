import java.io.LineNumberInputStream;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        int[] arr = {10,11,1,3,5};
        int n=4;
//        List<String> tp = new ArrayList<>();
//        tp.add("usdfg");
//        tp.add("rtyu");
//        tp.add("hjk");
        StringJoiner sj = new StringJoiner(",","-","=");
        sj.add("Atul").add("Usha").add("asd");

        System.out.println( sj);
        System.out.println( LeaderInArray.leaderInAnArray(arr,n));
//        int[] ans = InsertionSorting.insertionSorting(arr);
//        System.out.println("Answer is :" + Arrays.toString(ans));
//        System.out.println("Hello world!");
//        int arr[] = {40,50,30,40,50,30,10,30};
//        int n = arr.length;
//
//        System.out.println(LogicClass.getMinimumCountOfNumberArray(arr,n));
////        BussinessLogic ans = new BussinessLogic();
////        System.out.println("Answer!"+ans.maxFrequency(arr,n));
//        Map<Integer,Integer> map = new HashMap<>();
//        for(int i=0;i<n;i++){
//            if(map.containsKey(arr[i])){
//                int freq = map.get(arr[i]);
//                freq++;
//                map.put(arr[i],freq++);
//            }else{
//                map.put(arr[i],1);
//            }
//        }
//
//        int maxCount=0,answer=-1;
//        for(Map.Entry<Integer,Integer> e:map.entrySet()){
//            if(maxCount<e.getValue()){
//                answer = e.getKey();
//                maxCount=e.getValue();
//            }
//        }
//        System.out.println("Answeris"+answer);
//    }
    }
}