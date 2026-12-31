package week7;

abstract class UmaShankar {
    abstract void helicopterShot();

    void drive() {
        System.out.println("UmaShankar knows drive");
    }
}

class Dhoni extends UmaShankar {
    @Override
    void helicopterShot() {
        System.out.println("i know helicopterShot");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {

        UmaShankar obj = new Dhoni();
        obj.helicopterShot();
        obj.drive();

    }
}
/*
Abstraction - 2 types

abstract class
interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
 */