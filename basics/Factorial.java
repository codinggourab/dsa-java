package basics;

public class Factorial {
    static void main(String[] args) {
        System.out.print("Factorial is : " + fact(5));
    }

    public static int fact(int n){
        if(n == 0){
            return 1;
        }
        return n * fact(n - 1);
    }
}
