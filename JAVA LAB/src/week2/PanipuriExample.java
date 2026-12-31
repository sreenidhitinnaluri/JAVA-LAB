package week2;

class ChatBandar {
    int puri;
    int katlet;
    void katletMaking() {
        System.out.println(katlet);
    }
    void puriMaking() {
        System.out.println(puri);
    }
}
public class PanipuriExample {
    public static void main(String[] args) {
        ChatBandar obj = new ChatBandar();
        obj.puri = 100;
        obj.katlet = 500;
        obj.puriMaking();
        obj.katletMaking();
    }

}
