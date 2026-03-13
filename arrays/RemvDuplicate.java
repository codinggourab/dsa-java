package arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class RemvDuplicate {
    static void main() {
        int[] arr = {1,2,3,1,2,7,5,8,9,9,8,7,4,1};

        Set<Integer> s = new HashSet<>();

        for(int i = 0; i < arr.length - 1; i++){
            if(!s.contains(arr[i])){
                s.add(arr[i]);
            }
        }

        System.out.println(s);
    }


}
