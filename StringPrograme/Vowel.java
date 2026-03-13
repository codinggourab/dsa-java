package StringPrograme;

public class Vowel {
    static void main(String[] args) {
        System.out.print(vowelCheck("gourab"));
        System.out.print(vowelCheck("dey"));
    }

    public static boolean vowelCheck(String in){
        char[] c = in.toCharArray();

//        for(int i = 0; i < c.length - 1; i ++){
//            if(i == ("a" || "e" || "i" || "o" || "u")){
//
//            }
//        }
        return in.toLowerCase().matches(".*[aeiou].*");

    }
}
