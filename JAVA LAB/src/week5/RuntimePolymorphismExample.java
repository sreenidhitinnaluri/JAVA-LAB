package week5;

class Sherni {
    void eatingGame() {
        System.out.println("Sherni won");
    }
}

class PuliBidda extends Sherni {
    void eatingGame() {
        System.out.println("PuliBidda won");
    }

    void ludoGame() {
        System.out.println("PuliBidda won ludo");
    }
}

public class RuntimePolymorphismExample {
    public static void main(String[] args) {

        Sherni obj = new PuliBidda();
        obj.eatingGame();

        PuliBidda obj1 = new PuliBidda();
        obj1.ludoGame();


    }
}
