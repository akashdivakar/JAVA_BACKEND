class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor executed");
    }
}

class Student extends Person {
    int rollNumber;

    Student(String name, int age, int rollNumber) {
        super(name, age);   
        this.rollNumber = rollNumber;
        System.out.println("Student constructor executed");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
    }
}

public class UniversityDemo {
    public static void main(String[] args) {
        Student s = new Student("Divya", 20, 25);
        s.display();
    }
}