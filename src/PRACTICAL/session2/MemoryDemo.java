package PRACTICAL.session2;


class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("----------------");
    }
}

public class MemoryDemo {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Ananya");
        Student s2 = new Student(102, "Arjun");
        Student s3 = new Student(103, "Kavya");

        s1.display();
        s2.display();
        s3.display();
    }
}
