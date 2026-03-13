package arrays;


import java.util.Arrays;
import java.util.List;

public class SumOfElements {
    static void main() {
        List<Integer> l = Arrays.asList(1,3,5,8,9);

         int res = 0;
        for(int c : l){
            res += c;
        }

        System.out.println("Sum of element is : " + res);
    }
}
