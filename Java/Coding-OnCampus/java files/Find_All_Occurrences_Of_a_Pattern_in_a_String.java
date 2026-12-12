/*
Find All Occurrences of a Pattern in a String
Problem Statement

Given two strings S and P, find all positions where the pattern P occurs in the string S.

The position should be reported using 0-based indexing, meaning the first character of the string is at position 0.

If the pattern does not occur in the string, print -1.

Important Condition

If two occurrences overlap, both occurrences must be reported.
Example:
Input:
S = "ABABABA"
P = "ABA"

Let's check the string character by character:

Index:  0 1 2 3 4 5 6
String: A B A B A B A

The pattern is:ABA

It occurs starting at:

Index 0 → ABA
Index 2 → ABA
Index 4 → ABA

Notice that the occurrences overlap.

Output
0 2 4

*/

class Find_All_Occurrences_Of_a_Pattern_in_a_String
{
    public static void findOccurrences(String s, String p)
    {
        for (int i = 0; i <= s.length() - p.length(); i++)
        {
            int j = 0;
            while (j < p.length() &&  s.charAt(i + j) == p.charAt(j))
            {
                j++;
            }
            if (j == p.length())
                System.out.print(i + " ");
        }
    }

    public static void main(String[] args)
    {
        findOccurrences("ABABABA", "ABA");
    }
}
