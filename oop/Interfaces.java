package oop;

public interface Interfaces {
    default void display(){
        System.out.println("hi");
    }
}

interface Test extends Interfaces{
    static void main() {
        Test t = new Test() {};

        t.display();
    }
}
