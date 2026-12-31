package week4;

import java.util.List;

class Dad {
    void asset() {
        System.out.println("2500000");
    }
}

class Brother extends Dad {
    void asset() {
        System.out.println("5000000");
    }
}

class Sister extends Dad {
    void asset() {
        System.out.println("no asset");
    }
}

public class FamilyAsset {
    public static void main(String[] args) {

        Dad obj1 = new Dad();
        Brother obj2 = new Brother();
        Sister obj3 = new Sister();

        obj1.asset();
        obj2.asset();
        obj3.asset();


    }
}
