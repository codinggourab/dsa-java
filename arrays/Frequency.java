package arrays;

import java.util.HashMap;
import java.util.Map;

public class Frequency {
    static void main() {
       Map<Integer, Integer> m = new HashMap<>();

       int[] n = {1,2,2,5,2,4,3,9,7,8,8,1,2};

       for(int i = 0; i < n.length - 1; i++){
           m.put(n[i],m.getOrDefault(n[i],0) + 1);
       }
       for(int i : m.keySet()){
           System.out.println("The frequency of " + i + "is : " + m.get(i));
       }
    }
}
