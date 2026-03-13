package collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Coll {
    static void main(String[] args) {
        Collection<String> fr = new ArrayList<>();
        List<String> f = new ArrayList<>();

        fr.add("Mango");
        fr.add("Grapes");
        fr.add("Orange");
        fr.add("Banana");

        System.out.println("Fruits are: " + fr);
    }
}
