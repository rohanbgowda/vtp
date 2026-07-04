public class FirstNodeRepeatingCharacter {
    static char firstNodeRepeatingCharacter(String s){
        int[] freq = new int[256];
        for (char ch : s.toCharArray()){
            freq[ch]++;
        }
        for (char ch : s.toCharArray()){
            if (freq[ch] == 1){
                return ch;
            }
        }
        return '#';
    }
    public static void main(String[] args){
        String s1 = "geeksforgeeks";
        String s2 = "abcabc";
        String s3 = "aabbcc";
        String s4 = "aabbccdde";
        char res1 = firstNodeRepeatingCharacter(s1);
        char res2 = firstNodeRepeatingCharacter(s2);
        char res3 = firstNodeRepeatingCharacter(s3);
        char res4 = firstNodeRepeatingCharacter(s4);
        System.out.println("First non-repeating character in " + s1 + " is: " + res1);
        System.out.println("First non-repeating character in " + s2 + " is: " + res2);
        System.out.println("First non-repeating character in " + s3 + " is: " + res3);
        System.out.println("First non-repeating character in " + s4 + " is: " + res4);
    }
}
