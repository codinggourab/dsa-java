package StringS;

public class Str {
    static void main() {
        String a = "ram";
        String b = "ram";
        String s = new String("dey");
        String p = new String("dey");
//        System.out.println(a == b); //check for both values and reference variables
//        System.out.println(a.equals(b)); // check only the value
        System.out.println(s == p);
        System.out.println(s.equals(p));
    }
}
