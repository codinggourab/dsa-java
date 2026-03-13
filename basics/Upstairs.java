package basics;

public class Upstairs {
    static void main() {
        System.out.println("ways are possible : " + CheckStairs(3));
    }


    public static int CheckStairs(int n){

        if(n == 1) return 1;
        if(n == 2) return 2;
        int a = 1; int b = 2;
        for(int i = 3; i <= n; i++){
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
