package string;

import java.util.ArrayList;
import java.util.List;

public class Subsequnce {

    public static List<String> subSequence(String s){
        List<String> bucket = new ArrayList<>();
        for(int i=0; i<s.length(); i++){
            String str = "";
            for(int j=i; j<s.length(); j++){
                str += s.charAt(j);
                bucket.add(str);
            }
        }
        return bucket;
    }
    public static void main(String[] args) {
        List<String> ans = subSequence("abcd");
        System.out.println(ans);
    }
}
