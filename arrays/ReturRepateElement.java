package arrays;

import java.util.HashMap;
import java.util.Map;

public class ReturRepateElement {
    static void main() {
        int[] a = {1, 1, 3, 21, 3, 7};

        Map<Integer, Integer> m = new HashMap<>();

        for(int i = 0; i < a.length; i++){
            m.put(a[i], m.getOrDefault(a[i], 0) + 1);
        }
        for(int c : m.keySet()){
            if(m.get(c) > 1){
                System.out.println(c);
            }
        }

    }
}
