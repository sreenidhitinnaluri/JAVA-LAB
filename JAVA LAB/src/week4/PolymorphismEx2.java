package week4;

class HOD {
    void event() {
        System.out.println("there is no event");
    }
}
class Principal extends HOD {
    void event() {
        System.out.println("event is granted");
    }
}
public class PolymorphismEx2 {
    public static void main(String[] args) {
        HOD obj = new Principal();
        obj.event();

    }
}
