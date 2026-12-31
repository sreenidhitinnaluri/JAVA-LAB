package week4;

class FarazDad {

    int height() {
        return 510;
    }

}

class Faraz extends FarazDad {
    int height() {
        return 6;
    }
}

public class FamilyEx {
    public static void main(String[] args) {

        Faraz obj = new Faraz();
        System.out.println(obj.height());

    }
}
