public class breaking {
    public static void main(String[] args) {
        int n = 10;

        while (n != 0) {
            if (n == 4) {
                System.out.println("FOUND "+n);
                break;
            } else {
                System.out.println("Not found "+n);
            }
            n--; // now it runs every time
        }
    }
}