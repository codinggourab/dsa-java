package StringPrograme;

public class RemoveVowel {
    static void main() {
        String str = "Gourab DEy".toLowerCase();
        String s = "#$%g&6cehg(06$7";

// remove the vowel
        String res = str.replaceAll("[aeiou]", "");
        String res1 = s.replaceAll("[^a-zA-Z]","");

        //remove all the things except the vowel

        System.out.println(res);
        System.out.println(res1);

    }
}
