/*
Given an array of positive integers and an integer K, find the minimum length of a contiguous subarray whose sum is greater than or equal to K.

If no such subarray exists, return 0.

Input
The first line contains an integer N, representing the number of elements.
The second line contains N positive integers.
The third line contains an integer K.
Output

Print the minimum length of a contiguous subarray whose sum is at least K.

Example 1

Input:
N = 6
Array = 2 3 1 2 4 3
K = 7

We need a contiguous subarray with sum ≥ 7.

Possible subarrays include:

2 + 3 + 1 + 2 = 8    → length 4
3 + 1 + 2 + 4 = 10   → length 4
1 + 2 + 4 = 7        → length 3
4 + 3 = 7            → length 2


The minimum length is 2.

Output:

2

The required subarray is:

[4, 3]

because:

4 + 3 = 7
*/
class Minimum_Length_Subarray_With_Sum_K
{
    public static int minSubArray(int[] a, int k)
    {
        int left = 0,right=0;
        int sum = 0;
        int min = Integer.MAX_VALUE;

        for (; right < a.length; right++)
        {
            sum += a[right];

            while (sum >= k)
            {
                min = Math.min(min, right - left + 1);
                sum -= a[left++];
            }
        }

        return min == Integer.MAX_VALUE ? 0 : min;
    }

    public static void main(String[] args) {
        int[] a = {2, 3, 1, 2, 4, 3};

        System.out.println(minSubArray(a, 7));
    }
}