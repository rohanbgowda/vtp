import java.util.ArrayDeque;
import java.util.Deque;

public class ValidateBracketSequence {
    static boolean validateBracketSequence(String s){
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : s.toCharArray()){
            if (ch == '(' || ch == '[' || ch == '{'){
                stack.push(ch);
            }
            else{
                if (stack.isEmpty()) return false;
                char top = stack.pop();

                if (ch == ')' && top != '(' || 
                    ch == ']' && top != '[' || 
                    ch == '}' && top != '}'){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
        String s1 = "{[()]}";
        String s2 = "{{{(((}}]]";
        String s3 = "({([])})";
        System.out.println(validateBracketSequence(s1));
        System.out.println(validateBracketSequence(s2));
        System.out.println(validateBracketSequence(s3));
    }
}
