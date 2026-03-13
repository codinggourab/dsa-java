package collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ColleMethod {
    static void main() {
        Collection<Integer> c= new ArrayList<>();

        c.add(10);
        c.add(80);
        c.add(20);

        Collection<Integer> c1= new ArrayList<>();
        c1.add(40);
        c1.add(60);

        c.addAll(c1);

        System.out.println(c);

    }
}
