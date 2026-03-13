package exception;

public class ThrowKeyword {
    static void Check(int age) {
        if(age < 18){
            throw new ArithmeticException("Age must be 18 or above");
        }
    }

    static void main() {
        Check(14);
    }
}
