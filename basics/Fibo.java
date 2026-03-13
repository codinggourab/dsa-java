package basics;

public class Fibo {
    static void main(String[] args) {
        System.out.println(fibo(2));
        System.out.print(fibo(5));
    }

    public static int fibo(int n){
        if(n == 1){
            return 1;
        }
        return n * fibo(n - 1);
    }
}
