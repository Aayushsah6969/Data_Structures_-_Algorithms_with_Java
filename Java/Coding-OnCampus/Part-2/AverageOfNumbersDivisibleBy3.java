class Solution {

    public int averageDivisibleBy3(int[] arr) {

        // Your solution here
        int sum = 0, count = 0;
        for(int i=0; i<arr.length;i++){
            if(arr[i] % 3 == 0){
                sum += arr[i];
                count++;
            }
        }
        int avg=0;
        if(count > 0){
         avg= sum/count;
        }else{
            return 0;
        }
        return avg;
    }
}


public class AverageOfNumbersDivisibleBy3 {

    public static void main(String[] args) {

        Solution solution = new Solution();


        // Test Case 1: Normal case
        int[] ARR1 = {10, 12, 15, 7, 9, 20, 8};

        System.out.println(
            "Test 1: " +
            solution.averageDivisibleBy3(ARR1)
        );


        // Test Case 2: No element is divisible by 3
        int[] ARR2 = {10, 11, 13, 14, 16, 20};

        System.out.println(
            "Test 2: " +
            solution.averageDivisibleBy3(ARR2)
        );


        // Test Case 3: Every element is divisible by 3
        int[] ARR3 = {3, 6, 9, 12, 15};

        System.out.println(
            "Test 3: " +
            solution.averageDivisibleBy3(ARR3)
        );


        // Test Case 4: Only one element is divisible by 3
        int[] ARR4 = {7, 10, 14, 18, 22, 25};

        System.out.println(
            "Test 4: " +
            solution.averageDivisibleBy3(ARR4)
        );


        // Test Case 5: Negative numbers and zero
        int[] ARR5 = {-9, -6, -4, 0, 5, 7, 12};

        System.out.println(
            "Test 5: " +
            solution.averageDivisibleBy3(ARR5)
        );

    }
}