class Number {
    int value;
}

public class CallByReferenceDemo {

    // This method WILL swap values
    static void swap(Number a, Number b) {
        // We are modifying OBJECT data, not copies
        int temp = a.value;
        a.value = b.value;
        b.value = temp;

        System.out.println("Inside swap(): a = " + a.value + ", b = " + b.value);
    }

    public static void main(String[] args) {
        Number x = new Number();
        Number y = new Number();

        x.value = 10;
        y.value = 20;

        System.out.println("Before swap: x = " + x.value + ", y = " + y.value);

        swap(x, y); // passing object references (by value, but points to same object)

        // Values DO change
        System.out.println("After swap: x = " + x.value + ", y = " + y.value);
    }
}