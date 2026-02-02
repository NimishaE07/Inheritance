class Person {
    String name;
    int age;
}

class Student extends Person {
    int rollNumber;
    int marks;

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(rollNumber);
        System.out.println(marks);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Nimisha";
        s.age = 20;
        s.rollNumber = 101;
        s.marks = 85;
        s.display();
    }
}
