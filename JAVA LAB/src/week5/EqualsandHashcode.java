package week5;


import java.util.Objects;

class Student {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student other)) {
            return false;
        }

        return this.id == other.id &&
                Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

public class EqualsandHashcode {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Sai");
        Student s2 = new Student(101, "Sai");
        Student s3 = new Student(102, "Kumar");

        // Comparing objects using equals()
        System.out.println("s1 == s2: " + (s1 == s2));

        System.out.println("s1.equals(s2): " + s1.equals(s2));
        System.out.println("s1.equals(s3): " + s1.equals(s3));

        // Printing hash codes
        System.out.println("s1 hashCode: " + s1.hashCode());
        System.out.println("s2 hashCode: " + s2.hashCode());
        System.out.println("s3 hashCode: " + s3.hashCode());
    }
}

/*
package week5;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Sai");
        Student s2 = new Student(101, "Sai");

        System.out.println(s1 == s2);  //false
        System.out.println(s1.equals(s2));  //false
    }
}
 */