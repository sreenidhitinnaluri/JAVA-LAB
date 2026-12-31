package week5;

class Ammamma {

}

class Amma extends Ammamma {

}

class Son extends Amma {

}

public class InstanceOfExample {
    public static void main(String[] args) {

        Son obj = new Son();

        System.out.println(obj instanceof Son);  // true
        System.out.println(obj instanceof Ammamma); // true
        System.out.println(obj instanceof Amma); // true

        Ammamma obj1 = new Amma();

        System.out.println();

        System.out.println(obj1 instanceof Son);  // false
        System.out.println(obj1 instanceof Ammamma); // true
        System.out.println(obj1 instanceof Amma); // true

    }
}

/*
instanceof is an operator used to check whether an object belongs
 to a particular class, subclass, or implements a particular interface.

instanceof checks the actual object type,
not just the reference variable type.
 */


