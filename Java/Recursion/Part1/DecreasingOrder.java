
public class DecreasingOrder {
    public static void printval(int n) {
        if (n > 0) {
            System.out.println(n);
                    printval(n - 1);
        }
    }

    public static void main(String[] args) {
        printval(5);
    }
}
