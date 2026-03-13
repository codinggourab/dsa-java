package StringPrograme;
import java.util.*;
public class Strings {

    void main(String[] args) {
        String firstName = "Gourab";
        String lastName = "Dey";
        String fullName = firstName + "@" + lastName;
        System.out.println(fullName.length());

        
        for(int i = 0; i < fullName.length(); i++){
            System.out.print(fullName.charAt(i));
        }
        if(firstName.compareTo(lastName) == 0){
            System.out.println("String are equal");
        }else{
            System.out.print("Strings are not equal");
        }

        if(firstName == lastName){
            System.out.println("String are equal");
        }else{
            System.out.print("Strings are not equal");
        }

        String sen = "My name is Gourab Dey";
//        subString(beg Index, end Index);'0
        String name = sen.substring(11);
        System.out.println(name);


    }

}
