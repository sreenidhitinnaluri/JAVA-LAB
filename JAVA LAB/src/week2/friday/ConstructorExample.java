package week2.friday;

class Baby {
    String name;

    Baby() {
        System.out.println("hai constructor is called");
    }

    Baby(String name) {
        System.out.println("parameterised constructor is called");
    }
}

public class ConstructorExample {
    public static void main(String[] args) {

        Baby obj = new Baby();

        Baby obj1 = new Baby("sai");

    }
}
/*

 */

