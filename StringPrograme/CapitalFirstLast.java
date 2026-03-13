package StringPrograme;

public class CapitalFirstLast {
    static void main() {
        String str = "Gourab";

        char[] c = str.toCharArray();
        c[0] = Character.toUpperCase(c[0]);
        c[c.length-1] = Character.toUpperCase(c[c.length-1]);

        System.out.println(c.getClass().getSimpleName());
    }
}
