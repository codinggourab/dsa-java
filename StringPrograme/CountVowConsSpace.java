package StringPrograme;

public class CountVowConsSpace {
    static void main() {
        String str = "Gourab Dey";

        str.toLowerCase();

        int co = 0,v = 0,s = 0;

        for(int i = 0; i < str.length(); i++){
            char c = str.charAt(i);
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                v++;
            }else if(c == ' '){
                s++;
            }else{
                co++;
            }
        }
        System.out.println("Vowel is: " + v);
        System.out.println("Cons is: " + co);
        System.out.println("Space is: " + s);
    }
}
