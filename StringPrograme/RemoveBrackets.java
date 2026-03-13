package StringPrograme;

import java.sql.SQLOutput;

public class RemoveBrackets {

    public static String CheckBrackets(String str){
        StringBuilder res = new StringBuilder();
        for(char c : str.toCharArray()){
            if(c != '(' && c != ')'){
                res.append(c);
            }

        }
        return res.toString();
    }


    static void main() {
        String s = "(a+b)+c";

        System.out.println("After remove: "+ CheckBrackets(s));
    }
}
