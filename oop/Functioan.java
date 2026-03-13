package oop;

@FunctionalInterface
interface Fun{
    void hello();
}

public class Functioan implements Fun{

    @Override
    public void hello(){
        System.out.println("hi");
    }

    static void main(String[] args) {
        Functioan obj = new Functioan();
        obj.hello();

    }


}
