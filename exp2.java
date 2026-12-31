class Student {
    // Instance variables (stored in Heap inside each object)
    int id;
    String name;
    double marks;

    // Constructor
    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Instance method
    void display() {
        int bonus = 5; // Local variable (stored in Stack frame)
        System.out.println("ID: " + id + ", Name: " + name + ", Total: " + (marks + bonus));
    }
}

public class exp2 {
    public static void main(String[] args) {
        int count = 2; // Primitive local variable (Stack)

        // Creating two distinct objects on the Heap
        Student s1 = new Student(101, "Ananya", 88.5);
        Student s2 = new Student(102, "Rohan", 91.0);

        // Reference aliasing: s3 points to the same object as s1
        Student s3 = s1;
        s3.marks = 90.0; // Modifies the object referenced by both s1 and s3

        s1.display();
        s2.display();
    }
}