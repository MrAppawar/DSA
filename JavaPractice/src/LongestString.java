public class LongestString {
    public static String findLongestString(String[] stringList){
        if(stringList.length==0){
            return "<>";
        }
        String longestString = stringList[0];
        for(int i=1;i<stringList.length;i++){
            if(longestString.length()<stringList[i].length()){
                longestString=stringList[i];
            }
        }
        return longestString;
    }

    public static void main(String[] args){
        String[] arr = {};
        System.out.println(findLongestString(arr));
    }
}
