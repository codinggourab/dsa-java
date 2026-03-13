package StringPrograme;

public class ReverseString {
    static void main(String[] args) {
        String str = "Gourab";
        System.out.println(reverseStr(str));
    }

    public static String reverseStr(String in){
        if(in == null){
            throw new  IllegalArgumentException("Null is not valid");
        }

        StringBuilder s = new StringBuilder();

        char[] c = in.toCharArray();
        for(int i = c.length - 1; i >= 0; i--){
            s.append(c[i]);
        }
        return s.toString();
    }
}
