package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseArray {
    static void main() {
//        int[] n = {1,5,6,7,3,9};
//
//        for(int i = n.length - 1; i > 0; i--){
//            System.out.print(n[i]);
//        }

        List<Integer> list = Arrays.asList(1,2,3,4);

//        list.add(1);
//        list.add(9);
//        list.add(2);
//        list.add(7);

        Collections.reverse(list);

        System.out.println(list);
    }
}
