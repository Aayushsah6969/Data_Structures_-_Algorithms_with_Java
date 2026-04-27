
public class maxSubArraySumPrefixArray {
    public static void main(String[] args) {
        int currSum = 0, maxSum = 0;
        int arr[] = { 1, -2, 6, -1, -3, 5, 8, -3 };
        int size = arr.length - 1;
        int prefix[] = new int[size + 1];
        prefix[0] = arr[0];
        for (int i = 1; i <= size; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        for (int i = 0; i <= size; i++) {
            System.out.print(prefix[i] + " ");
        }
        for (int i = 0; i <= size; i++) {
            int start = i;
            for (int j = i; j <= size; j++) {
                int end = j;
                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                System.out.println(currSum);
                if (currSum > maxSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("max sum = " + maxSum);
    }
}
