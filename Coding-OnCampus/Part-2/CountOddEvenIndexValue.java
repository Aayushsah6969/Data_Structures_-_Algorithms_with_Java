class Solution {

    public int countOddEvenIndexValue(int[] arr) {

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0 && arr[i] % 2 == 0) {
                count++;
            } else if (i % 2 == 1 && arr[i] % 2 == 1) {
                count++;
            }
        }
        return count;
    }
}


public class CountOddEvenIndexValue {

    public static void main(String[] args) {

        Solution solution = new Solution();


        // Test Case 1: Every element satisfies the condition
        int[] ARR1 = {2, 5, 4, 7, 6, 9};

        System.out.println(
            "Test 1: " +
            solution.countOddEvenIndexValue(ARR1)
        );


        // Test Case 2: Mixed matching and non-matching elements
        int[] ARR2 = {2, 3, 5, 8};

        System.out.println(
            "Test 2: " +
            solution.countOddEvenIndexValue(ARR2)
        );


        // Test Case 3: No element satisfies the condition
        int[] ARR3 = {1, 2, 3, 4, 5, 6};

        System.out.println(
            "Test 3: " +
            solution.countOddEvenIndexValue(ARR3)
        );


        // Test Case 4: Single element
        int[] ARR4 = {8};

        System.out.println(
            "Test 4: " +
            solution.countOddEvenIndexValue(ARR4)
        );


        // Test Case 5: Larger mixed array
        int[] ARR5 = {10, 11, 12, 13, 14, 15, 16, 17};

        System.out.println(
            "Test 5: " +
            solution.countOddEvenIndexValue(ARR5)
        );

    }
}