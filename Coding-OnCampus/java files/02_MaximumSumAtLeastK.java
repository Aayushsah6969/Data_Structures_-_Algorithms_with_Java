/*
 * IBM CODING PRACTICE
 * ============================================================
 * QUESTION 2: MAXIMUM SUM SUBARRAY WITH AT LEAST K ELEMENTS
 *
 * Problem Statement:
 * Given an integer array and an integer K, find the maximum
 * possible sum of a contiguous subarray containing at least
 * K elements.
 *
 * The selected elements must be consecutive.
 *
 * A subarray containing fewer than K elements is not allowed.
 *
 * Example 1:
 * Input:
 * N = 6
 * Array = 1 -2 3 5 -2 4
 * K = 3
 *
 * The maximum valid subarray is:
 * 3 5 -2 4
 *
 * Sum = 10
 *
 * Output:
 * 10
 *
 * Example 2:
 * Input:
 * N = 5
 * Array = -5 -2 -3 4 -1
 * K = 2
 *
 * The best valid subarray is:
 * 4 -1
 *
 * Sum = 3
 *
 * Output:
 * 3
 *
 * Constraints:
 * 1 <= K <= N
 * 1 <= N <= 100000
 * -10^9 <= arr[i] <= 10^9
 *
 * Approach:
 * Let prefix[i] be the sum of the first i elements.
 *
 * For a subarray ending at index i, starting at j:
 *
 *     sum(j...i) = prefix[i+1] - prefix[j]
 *
 * The subarray must contain at least K elements, so:
 *
 *     j <= i-K+1
 *
 * For every ending position, we need the smallest prefix sum
 * among all valid starting positions.
 *
 * We maintain:
 *
 *     minPrefix = minimum prefix sum available for a subarray
 *                 of at least K elements.
 *
 * Time Complexity:  O(N)
 * Space Complexity: O(N)
 */

import java.util.*;

public class Main {

    static long maximumSumAtLeastK(int[] a, int k) {

        int n = a.length;

        // prefix[i] = sum of a[0] ... a[i-1]
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++)
            prefix[i + 1] = prefix[i] + a[i];

        long minPrefix = 0;

        long answer = Long.MIN_VALUE;

        /*
         * i represents the ending boundary in prefix[].
         * At least k elements means prefix index i-k
         * is now eligible as a starting boundary.
         */
        for (int i = k; i <= n; i++) {

            minPrefix = Math.min(minPrefix, prefix[i - k]);

            long currentSum = prefix[i] - minPrefix;

            answer = Math.max(answer, currentSum);
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int k = sc.nextInt();

        System.out.println(maximumSumAtLeastK(a, k));

        sc.close();
    }
}

/*
Sample Input:
6
1 -2 3 5 -2 4
3

Sample Output:
10
*/
