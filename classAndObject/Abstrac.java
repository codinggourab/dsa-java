package classAndObject;

abstract class Tv{
    abstract void turnOn();
    abstract void turnOff();
}

class Remote extends Tv{

    @Override
    void turnOn(){
        System.out.println("Tv is turned on");
    }

    @Override
    void turnOff(){
        System.out.println("Tv is turned of");
    }
}

public class Abstrac {

    static void main(String[] args) {
        Remote r = new Remote();
        r.turnOn();
        r.turnOff();
    }
}
