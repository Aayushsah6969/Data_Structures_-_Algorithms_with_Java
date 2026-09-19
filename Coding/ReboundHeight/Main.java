public class Main {

    public static void main(String[] args) {

        Solution solution = new Solution();

        // Test Case 1
        double H1 = 100;
        double P1 = 50;
        int N1 = 1;

        System.out.println(solution.reboundHeight(H1, P1, N1));


        // Test Case 2
        double H2 = 100;
        double P2 = 50;
        int N2 = 2;

        System.out.println(solution.reboundHeight(H2, P2, N2));


        // Test Case 3
        double H3 = 200;
        double P3 = 25;
        int N3 = 3;

        System.out.println(solution.reboundHeight(H3, P3, N3));
    }
}