package Multithreading;

class Noti extends Thread{
    public void run(){
        synchronized (this){
            System.out.println(Thread.currentThread());
            try{
                this.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread().getName() + "....notified");
        }
    }
}

class Noti2 extends Thread{
    Noti noti;

    Noti2(Noti noti){
        this.noti = noti;
    }

    public void run(){
        synchronized (this.noti){
            System.out.println(
                    Thread.currentThread().getName()
                            + "...starts");
            try {
                this.noti.wait();
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(
                    Thread.currentThread().getName()
                            + "...notified");
        }
    }
}

public class M3 {
    static void main() throws InterruptedException{
        Noti n = new Noti();
        Noti2 n1 = new Noti2(n);

        Thread t1 = new Thread(n, "Thread-1");
        Thread t2 = new Thread(n1, "Thread-2");

        t1.start();
        Thread.sleep(100);
        t2.start();


    }
}
