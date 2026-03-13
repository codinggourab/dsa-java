package exception;

public class E1 {
    static void main() {
        int[] num = {1, 2, 3};
        try{
            System.out.println(num[5]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("jai hoye jak ami cholboi");
        }
    }
}
