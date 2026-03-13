package StringPrograme;

public class Palindrome {
    static void main(String[] args) {
        System.out.println(CheckPalindrome("gourab"));
        System.out.println(CheckPalindrome("mom"));
    }

    public static boolean CheckPalindrome(String str){
        char[] c = str.toCharArray();
        for(int i = 0; i < c.length-1; i++){
            if(c[i] != c[c.length - i- 1]){
                return false;
            }
        }
        return true;
    }
}
