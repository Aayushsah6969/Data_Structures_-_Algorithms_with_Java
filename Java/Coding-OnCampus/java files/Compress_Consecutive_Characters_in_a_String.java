/*
Compress Consecutive Characters in a String
Problem Statement

Given a string containing characters, compress the string by replacing consecutive repeated characters with the character followed by its frequency.

A character should be followed by its count only when it occurs more than once consecutively.

The order of characters must remain unchanged.

Important

Only consecutive repetitions are counted.

For example: abbcddeee

output: ab2cd2e3

*/
class Compress_Consecutive_Characters_in_a_String
{
    public static String compress(String s) {

        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < s.length())
        {
            char ch = s.charAt(i);
            int count = 0;
            while (i < s.length() && s.charAt(i) == ch)
            {
                count++;
                i++;
            }
            result.append(ch);
            if (count > 1)
                result.append(count);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(compress("abbcddeee"));
    }
}