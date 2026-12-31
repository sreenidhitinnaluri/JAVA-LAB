package week4;

class KeerthanaDad {
    void laddu() {
        System.out.println("Keerthana won");
    }
}
class Keerthana extends KeerthanaDad {
    void laddu() {
        System.out.println("Keerthana won");
    }
}
public class PolymorphismEx {
    public static void main(String[] args) {
        KeerthanaDad obj = new Keerthana();

    }
}

/*
 KeerthanaDad obj = new Keerthana();
 Reference               Actual Object

 Polymorphism - 2 types

 CompileTime Polymorphism  (method overloading)
 Runtime Polymorphism   (method overriding)

 CompileTime Polymorphism  (method overloading)
 _______________________
 same class
 method name should be same
 return type should be same
 no of parameters should be different
 ___________________________________________________________________
  Runtime Polymorphism   (method overriding)
 _______________________
 multiple classes
 method name should be same
 return type should be same
 no of parameters should be same

 */