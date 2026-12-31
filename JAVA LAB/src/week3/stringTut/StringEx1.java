package week3.stringTut;

public class StringEx1 {

    public static void main(String[] args) {


        String a = "sai";
        String b = new String("sai");
        String c = b.intern();

        System.out.println(a == c);

    }
}


/*
 String is Immutable, it creates new object
 2 ways to create object

 1) String Literal
 2) new keyword

 == checks address reference
 .equals  checks content value


 when String created with new keyword it has 2 things
 1) first it checks whether the name is present in scp or not
 if not it will create name in scp then it will create in heap
 2) has some connection with scp

 .intern() -> gives reference of scp address

 */
