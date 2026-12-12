public class StaticExample {

    // Static variable
    static int count = 0;

    // Constructor
    StaticExample() {
        count++;
        System.out.println("Object created. Count = " + count);
    }

    public static void main(String[] args) {

        // Creating objects
        StaticExample obj1 = new StaticExample();
        StaticExample obj2 = new StaticExample();
        StaticExample obj3 = new StaticExample();

        // Accessing static variable using class name
        System.out.println("Final Count: " + StaticExample.count);
    }
}