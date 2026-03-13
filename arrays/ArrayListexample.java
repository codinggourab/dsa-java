package arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class ArrayListexample {
    static void main() {
        ArrayList<Integer> list = new ArrayList<>(10);
        Scanner sc = new Scanner(System.in);
        list.add(10);
        list.add(644);
        list.add(35);

        System.out.println(list);
//        System.out.println(list.contains(23054798));
        list.set(0, 100);
        list.remove(2);
        System.out.println(list);

        for(int i = 0; i < 5; i++){
            list.add(sc.nextInt());
        }

        Collections.reverse(list);

        for(int i = 0; i < list.size(); i++){
            System.out.println(list.get(i));
        }

        System.out.println(list);
    }
}
