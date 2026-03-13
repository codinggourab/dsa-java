package exception;

public class NestedException {
    static void main() {
        try{
            System.out.println("Inner try blcok");
            try{
                int n = 10 / 0;
            }catch(ArithmeticException e){
                System.out.println(e.getMessage());
            }
            String s = null;
            System.out.println(s.length());
        }catch (NullPointerException e){
            System.out.println("Outer Catch " + e);
        }
    }
}
