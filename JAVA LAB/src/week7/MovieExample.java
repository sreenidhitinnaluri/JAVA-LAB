package week7;

abstract class Ranbir {
    abstract void outfit();

    void act() {
        System.out.println("Ranbir acts");
    }
}

class NC extends Ranbir {
    @Override
    void outfit() {
        System.out.println("NC knows outfit");
    }
}

public class MovieExample {
    public static void main(String[] args) {
        Ranbir obj = new NC();
        obj.outfit();
    }
}
