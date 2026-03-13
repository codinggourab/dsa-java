package classAndObject;

public class Cons {

    int age;
    String name;

    Cons(int age, String name){
        this.age = age;
        this.name = name;
    }

    void display(){
        System.out.print("Age is: " + age + " Name is: " + name);
    }

    static void main(String[] args) {
        Cons c = new Cons(20, "Gourab");
        c.display();
    }
}
