class Solution {

    public void collatzSequence(int N) {

        while(N != 1){
            System.out.print(N + " ");
            if(N % 2 == 0){
                N = N / 2;
            } else {
                N = 3 * N + 1;
            }
        }
        System.out.print(N + " ");

    }
}


public class CollatzSequence {

    public static void main(String[] args) {

        Solution solution = new Solution();


        // Test Case 1: Normal case
        int N1 = 6;

        System.out.print("Test 1: ");
        solution.collatzSequence(N1);
        System.out.println();


        // Test Case 2: N is already 1
        int N2 = 1;

        System.out.print("Test 2: ");
        solution.collatzSequence(N2);
        System.out.println();


        // Test Case 3: Small even number
        int N3 = 4;

        System.out.print("Test 3: ");
        solution.collatzSequence(N3);
        System.out.println();


        // Test Case 4: Small odd number
        int N4 = 3;

        System.out.print("Test 4: ");
        solution.collatzSequence(N4);
        System.out.println();


        // Test Case 5: Larger number
        int N5 = 13;

        System.out.print("Test 5: ");
        solution.collatzSequence(N5);
        System.out.println();

    }
}