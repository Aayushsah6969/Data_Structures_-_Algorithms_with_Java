// import java.util.Random;
// public class RotateArray {
//     public static int[] rotate(int arr[], int n){
//         for(int i=0; i<arr.length; i++){

//         }
//     }
//     public static void main(String[] args) {
//         int nums[]={0,1,2,4,5,6,7};
//         int size = nums.length;
//         Random rand = new Random();
//         int num = rand.nextInt(size);
//         if(num != 0){
//             nums = rotate(nums,num);
//         }
//     }
// }

import java.util.Random;

public class RotateArray {

    public static void reverse(int arr[], int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static int[] rotate(int arr[], int k) {
        int n = arr.length;

        k = k % n; // important if k > n

        // Step 1
        reverse(arr, 0, n - 1);

        // Step 2
        reverse(arr, 0, k - 1);

        // Step 3
        reverse(arr, k, n - 1);

        return arr;
    }

    public static void main(String[] args) {
        int nums[] = {0,1,2,4,5,6,7};
        int size = nums.length;

        Random rand = new Random();
        int k = rand.nextInt(size);

        System.out.println("Rotate by: " + k);

        nums = rotate(nums, k);

        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}




