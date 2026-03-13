package Multithreading;

class Go extends Thread{
    public void run(){
        try{
            System.out.println("Thread " + Thread.currentThread().getName() + "is running");
        }catch (Exception e){
            System.out.println("exception is caught");
        }
    }
}


public class M2 {
    static void main() {
        for(int i = 0; i < 8; i++){
            Go o = new Go();
            o.start();
        }
    }
}
