public class CallByValueDemo {

    // This method tries to swap, but FAILS
    static void swap(int a, int b) {
        // These are just COPIES of original values
        int temp = a;
        a = b;
        b = temp;

        System.out.println("Inside swap(): a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        System.out.println("Before swap: x = " + x + ", y = " + y);

        swap(x, y); // passing values

        // ORIGINAL values remain SAME
        System.out.println("After swap: x = " + x + ", y = " + y);
    }
}