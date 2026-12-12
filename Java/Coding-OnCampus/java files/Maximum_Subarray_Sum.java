/*
Maximum Subarray Sum
Problem: Find the Maximum Possible Sum of a Contiguous Subarray
Problem Statement

Given an array of integers containing both positive and negative numbers,
find the maximum possible sum that can be obtained from a contiguous subarray.

A subarray is a continuous portion of the original array.
You must select at least one element from the array.

Your task is to calculate and print the maximum subarray sum.
A subarray is called contiguous when its elements occur next to each other in the original array.

For example, for:

Array = {2, -1, 3, 4}
{2}
{2, -1}
{2, -1, 3}
{2, -1, 3, 4}

{-1}
{-1, 3}
{-1, 3, 4}

{3}
{3, 4}

{4}

Example 1
Input
N = 9

Array:
-2 1 -3 4 -1 2 1 -5 4

We need to find the contiguous subarray having the largest sum.

Consider:

4 -1 2 1

Its sum is:

4 + (-1) + 2 + 1 = 6

Some other possible subarrays have smaller sums.

Output: 6

*/
class Maximum_Subarray_Sum
{
    public static int maxSubArray(int[] a) {

        int current = a[0];
        int maximum = a[0];

        for (int i = 1; i < a.length; i++)
        {

            current = Math.max(a[i],current + a[i]);

            maximum = Math.max(maximum, current);
        }

        return maximum;
    }

    public static void main(String[] args)
    {

        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println(maxSubArray(a));
    }
}