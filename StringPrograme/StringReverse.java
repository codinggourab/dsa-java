package StringPrograme;

public class StringReverse {
    static void main() {
        String str = "ram";

        char[] c = str.toCharArray();
        for(int i = str.length()-1; i >= 0; i--){
            System.out.print(c[i]);
        }
    }
}
