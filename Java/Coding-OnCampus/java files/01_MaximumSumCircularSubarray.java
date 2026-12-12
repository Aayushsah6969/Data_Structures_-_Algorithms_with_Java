/*
 * IBM CODING PRACTICE
 * ============================================================
 * QUESTION 1: MAXIMUM SUM CIRCULAR SUBARRAY
 *
 * Problem Statement:
 * Given an integer array arranged in a circle, find the maximum
 * possible sum of a non-empty contiguous subarray.
 *
 * Because the array is circular, a subarray may continue from
 * the last element back to the first element.
 *
 * Example 1:
 * Input:
 * N = 5
 * Array = 5 -3 5 -2 4
 *
 * The best circular subarray is:
 * 4 + 5 - 3 + 5 = 11
 *
 * Output:
 * 11
 *
 * Example 2:
 * Input:
 * N = 4
 * Array = 3 -2 2 -3
 *
 * Output:
 * 3
 *
 * Constraints:
 * 1 <= N <= 100000
 * -10^9 <= arr[i] <= 10^9
 *
 * Approach:
 * There are two possibilities:
 *
 * 1. The maximum subarray does NOT wrap around the end.
 *    Find it using Kadane's algorithm.
 *
 * 2. The maximum subarray WRAPS around the end.
 *    Its sum is:
 *
 *       totalSum - minimumSubarraySum
 *
 *    The minimum subarray is found using Kadane's algorithm
 *    for minimum sum.
 *
 * Special case:
 * If all elements are negative, totalSum - minimumSubarraySum
 * becomes 0, which represents an empty subarray. Since the
 * problem requires a non-empty subarray, return the normal
 * Kadane maximum in that case.
 *
 * Time Complexity:  O(N)
 * Space Complexity: O(1)
 */

import java.util.*;

public class Main {

    static long kadaneMax(int[] a) {
        long current = a[0];
        long best = a[0];

        for (int i = 1; i < a.length; i++) {
            current = Math.max((long) a[i], current + a[i]);
            best = Math.max(best, current);
        }

        return best;
    }

    static long kadaneMin(int[] a) {
        long current = a[0];
        long best = a[0];

        for (int i = 1; i < a.length; i++) {
            current = Math.min((long) a[i], current + a[i]);
            best = Math.min(best, current);
        }

        return best;
    }

    static long maximumCircularSum(int[] a) {
        long normalMax = kadaneMax(a);

        // All elements are negative.
        // A circular calculation would incorrectly produce 0.
        if (normalMax < 0)
            return normalMax;

        long total = 0;

        for (int x : a)
            total += x;

        long minimumSubarray = kadaneMin(a);

        long circularMax = total - minimumSubarray;

        return Math.max(normalMax, circularMax);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        System.out.println(maximumCircularSum(a));

        sc.close();
    }
}

/*
Sample Input:
5
5 -3 5 -2 4

Sample Output:
11
*/
