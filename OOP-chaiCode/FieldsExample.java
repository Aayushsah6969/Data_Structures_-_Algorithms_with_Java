class Student {

    // ==========================================
    // 1. INSTANCE FIELDS
    // ==========================================

    // Each Student object gets its OWN copy of these fields.
    // Different students can have different names and ages.
    String name;
    int age;


    // ==========================================
    // 2. STATIC FIELD
    // ==========================================

    // This field belongs to the CLASS, not individual objects.
    // All Student objects SHARE the same universityName.
    static String universityName = "KIIT University";


    // ==========================================
    // 3. FINAL FIELD
    // ==========================================

    // A final field can be assigned only once.
    // Once initialized, its value cannot be reassigned.
    final int rollNumber;


    // Constructor: Initializes a Student object.
    Student(String name, int age, int rollNumber) {

        this.name = name;
        this.age = age;

        // Initializing the final field.
        this.rollNumber = rollNumber;
    }


    // Method to display student information.
    void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("University: " + universityName);
        System.out.println("Roll Number: " + rollNumber);

        System.out.println("----------------------");
    }
}


public class FieldsExample {

    public static void main(String[] args) {

        // Creating two different Student objects.
        Student s1 = new Student("Aayush", 21, 101);
        Student s2 = new Student("Rahul", 22, 102);


        // Displaying their information.
        s1.displayDetails();
        s2.displayDetails();


        // ==========================================
        // DEMONSTRATING INSTANCE FIELDS
        // ==========================================

        // Changing Aayush's age does not affect Rahul.
        s1.age = 23;

        System.out.println("Aayush's age: " + s1.age);
        System.out.println("Rahul's age: " + s2.age);


        // ==========================================
        // DEMONSTRATING STATIC FIELD
        // ==========================================

        // Static field can be accessed using the CLASS name.
        Student.universityName = "IIT Bhubaneswar";

        // Both objects now see the updated university name.
        System.out.println(s1.universityName);
        System.out.println(s2.universityName);


        // ==========================================
        // DEMONSTRATING FINAL FIELD
        // ==========================================

        // This would cause a COMPILATION ERROR:
        // s1.rollNumber = 999;

        // Because rollNumber is final, it cannot be reassigned.
    }
}
