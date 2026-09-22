class Solution {

    public int houseOfCards(int N) {

        // Your solution here
            int sum =0;
        if(N <= 0){
            return 0;
        }else{
            for(int i=1; i<=N; i++){
                sum += (3*i)-1;
            }
        }

        return sum;
    }
}


public class HouseOfCards {

    public static void main(String[] args) {

        Solution solution = new Solution();


        // Test Case 1: N = 1
        int N1 = 1;

        System.out.println(
            "Test 1: " +
            solution.houseOfCards(N1)
        );


        // Test Case 2: N = 3
        int N2 = 3;

        System.out.println(
            "Test 2: " +
            solution.houseOfCards(N2)
        );


        // Test Case 3: N = 5
        int N3 = 5;

        System.out.println(
            "Test 3: " +
            solution.houseOfCards(N3)
        );


        // Test Case 4: N = 10
        int N4 = 10;

        System.out.println(
            "Test 4: " +
            solution.houseOfCards(N4)
        );


        // Test Case 5: N = 0
        int N5 = 0;

        System.out.println(
            "Test 5: " +
            solution.houseOfCards(N5)
        );

    }
}