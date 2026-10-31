/*
 * IBM CODING PRACTICE
 * ============================================================
 * QUESTION 3: MAXIMUM PRODUCT SUBARRAY
 *
 * Problem Statement:
 * Given an integer array containing positive numbers, negative
 * numbers and zero, find the maximum product of a non-empty
 * contiguous subarray.
 *
 * The subarray must contain at least one element.
 *
 * Important:
 * A negative number can turn a small negative product into a
 * large positive product when multiplied by another negative
 * number.
 *
 * Example 1:
 * Input:
 * N = 5
 * Array = 2 3 -2 4 -1
 *
 * The complete array gives:
 * 2 * 3 * -2 * 4 * -1 = 48
 *
 * Output:
 * 48
 *
 * Example 2:
 * Input:
 * N = 5
 * Array = -2 3 -4 5 -1
 *
 * One maximum-product subarray is:
 * -2 * 3 * -4 = 24
 *
 * Output:
 * 24
 *
 * Example 3:
 * Input:
 * N = 5
 * Array = -2 0 -1 4 -3
 *
 * Maximum product = 4
 *
 * Output:
 * 4
 *
 * Constraints:
 * 1 <= N <= 100000
 * -10 <= arr[i] <= 10
 *
 * Approach:
 * At every position maintain two values:
 *
 *     maxProduct = maximum product ending at current position
 *     minProduct = minimum product ending at current position
 *
 * We need both because:
 *
 *     negative * negative = positive
 *
 * Therefore, today's minimum product may become tomorrow's
 * maximum product after multiplying by a negative number.
 *
 * If the current element is negative, maxProduct and
 * minProduct are effectively swapped before updating.
 *
 * Zero automatically starts a new product segment because
 * multiplying by zero gives zero.
 *
 * Time Complexity:  O(N)
 * Space Complexity: O(1)
 */

import java.util.*;

public class Main {

    static long maximumProduct(int[] a) {

        long maxProduct = a[0];
        long minProduct = a[0];
        long answer = a[0];

        for (int i = 1; i < a.length; i++) {

            long x = a[i];

            if (x < 0) {
                long temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(x, maxProduct * x);
            minProduct = Math.min(x, minProduct * x);

            answer = Math.max(answer, maxProduct);
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        System.out.println(maximumProduct(a));

        sc.close();
    }
}

/*
Sample Input:
5
2 3 -2 4 -1

Sample Output:
48
*/
