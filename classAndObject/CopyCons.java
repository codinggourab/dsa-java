package classAndObject;

class Geek{
    int roll;
    String name;

    Geek(int roll, String name){
        this.roll = roll;
        this.name = name;
    }

    Geek(Geek obj2){
        this.roll = obj2.roll;
        this.name = obj2.name;
    }
}

public class CopyCons {
    static void main(String[] args) {
        Geek g1 = new Geek(39, "Gourab");
        System.out.println("First Object");
        System.out.println(g1.name + g1.roll);

        Geek g2 = new Geek(g1);
        System.out.println("Seconed Object");
        System.out.println(g2.name + g2.roll);
    }
}
