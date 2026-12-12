public class OverloadingDemo {

    // 1. Same name, different number of parameters
    static void add(int a, int b) {
        System.out.println("int + int = " + (a + b));
    }

    // 2. Same name, different number of parameters
    static void add(int a, int b, int c) {
        System.out.println("int + int + int = " + (a + b + c));
    }

    // 3. Same name, different data type
    static void add(double a, double b) {
        System.out.println("double + double = " + (a + b));
    }

    public static void main(String[] args) {

        add(2, 3);          // calls int, int
        add(1, 2, 3);       // calls int, int, int
        add(2.5, 3.5);      // calls double, double

    }
}