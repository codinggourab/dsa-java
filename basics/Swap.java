package basics;

public class Swap {
    static void main(String[] args) {
        int a = 10;
        int b = 20;

        a = a + b; // 30
        b = a - b; // 10
        a = a - b;

        System.out.print("value of a is : " + a + "value of b is: " + b);
    }
}
