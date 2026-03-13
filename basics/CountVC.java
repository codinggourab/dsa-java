package basics;

import java.util.Locale;

public class CountVC {

    static void main(String[] args) {
        String s = "interview";
        s = s.toLowerCase();

        int v = 0;
        int c = 0;

        for(char ch : s.toCharArray()){
            if(ch >= 'a' && ch <= 'z'){
                if("aeiou".indexOf(ch) != -1){
                    v++;
                }
                else{
                    c++;
                }
            }
        }
        System.out.println("Vowel is: " + v);
        System.out.println("Cons is: " + c);
    }


}
