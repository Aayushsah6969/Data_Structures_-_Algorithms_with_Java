
public class Constructor1 {
    public static void main(String[] args) {
        Student st = new Student(7);
        Student st1 = new Student("Aayush");
        Student st2 = new Student();

    }
}

class Student {
    String name;
    int roll;

    Student() {
        System.out.println("This is call");
    }

    Student(String name) {
        System.out.println("Name = " + name);
    }

    Student(int val) {
        System.out.println("This value = " + val);
    }
}
