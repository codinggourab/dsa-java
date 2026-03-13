package Multithreading;

class A extends Thread{
    public void run(){
        System.out.println("thread 1");
    }
}

class B extends Thread{
    public void run(){
        System.out.println("thread 2");
    }
}

public class M1 {
    static void main() {
        A o1 = new A();
        B o2 = new B();

        o1.start();
        o2.start();
    }

}
