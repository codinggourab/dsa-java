package basics;

import java.util.*;

public class SecondLarge {
    static void main(String[] args) {
        List<Integer> l = Arrays.asList(5, 3, 11 , 21 ,8 ,81);

        Optional<Integer> s = l.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println(s);
    }
}
