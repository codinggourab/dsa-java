package basics;
import java.util.*;
public class Amstrong {
    static void main(String[] args) {
        int origin = 371, temp, remainder, res = 0;

        temp = origin;
        while(temp != 0){
            remainder = temp % 10;
            res += Math.pow(remainder, 3);
            temp /= 10;

        }

        if(res == origin){
            System.out.print("Amstrong number");
        }else{
            System.out.print(" Not Amstrong number");
        }
    }
}
