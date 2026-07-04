import java.util.HashMap;
import java.util.Map;

public class LoginSession {
    public static int longestSession(String s){
        Map<Character, Integer> map = new HashMap<>();
        int max = 0, left = 0;
        for (int right = 0; right<s.length(); right++){
            char ch = s.charAt(right);
            if (map.containsKey(ch)){
                left = Math.max(left, map.get(ch) + 1);
            }
            map.put(ch, right);
            max = Math.max(max, right - left + 1);
        }
        return max;
    }
    public static void main(String[] args){
        String s1 = "abcabcbb";
        System.out.println("Session:" + s1);
        System.out.println("longest unique sequence:" + longestSession(s1)); 
        String s2 = " bbbbb";
        System.out.println("Session:" + s2);
        System.out.println("longest unique sequence:" + longestSession(s2)); 
        String s3 = "pwwkew";
        System.out.println("Session:" + s3);
        System.out.println("longest unique sequence:" + longestSession(s3)); 
        String s4 = "";
        System.out.println("Session:" + s4);
        System.out.println("longest unique sequence:" + longestSession(s4)); 
    }
}
