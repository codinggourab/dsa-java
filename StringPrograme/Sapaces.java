package StringPrograme;

public class Sapaces {
    static void main(String[] args) {
        System.out.println(WhiteSapace("  gourab  "));
    }

    public static String WhiteSapace(String in){
        StringBuilder s = new StringBuilder();
        char[] ch = in.toCharArray();
        for(char c : ch){
            if(!Character.isWhitespace(c)){
                s.append(c);
            }
        }
        return s.toString();
    }
}
