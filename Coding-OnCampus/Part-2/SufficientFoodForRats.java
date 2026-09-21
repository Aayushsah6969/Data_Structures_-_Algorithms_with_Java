class Solution {

    public int sufficientFoodForRats(int R, int UNIT, int[] arr) {

        // Your solution here
        int RF = R * UNIT;
        int i;
        int food=0;
        for(i=0; i<arr.length; i++){
            food += arr[i];
            if(food >= RF){
                return i+1;
            }
        }

        return -1;
    }
}


public class SufficientFoodForRats {

    public static void main(String[] args) {

        Solution solution = new Solution();

        // Test Case 1: Normal case
        int R1 = 7;
        int UNIT1 = 2;
        int[] ARR1 = {2, 8, 3, 5, 7, 4, 1, 2};

        System.out.println(
            "Test 1: " +
            solution.sufficientFoodForRats(R1, UNIT1, ARR1)
        );


        // Test Case 2: Insufficient total food
        int R2 = 7;
        int UNIT2 = 2;
        int[] ARR2 = {2, 3, 4};

        System.out.println(
            "Test 2: " +
            solution.sufficientFoodForRats(R2, UNIT2, ARR2)
        );


        // Test Case 3: Enough food in the first house
        int R3 = 5;
        int UNIT3 = 2;
        int[] ARR3 = {15, 2, 3, 4};

        System.out.println(
            "Test 3: " +
            solution.sufficientFoodForRats(R3, UNIT3, ARR3)
        );


        // Test Case 4: Need all houses
        int R4 = 10;
        int UNIT4 = 5;
        int[] ARR4 = {10, 10, 10, 10, 10};

        System.out.println(
            "Test 4: " +
            solution.sufficientFoodForRats(R4, UNIT4, ARR4)
        );

    }
}