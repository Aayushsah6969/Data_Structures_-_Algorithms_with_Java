/*
Check Anagrams Without Sorting
*/
class Anagrams_Without_Sorting
{
    public static boolean isAnagram(String a, String b)
    {
        if (a.length() != b.length())
            return false;
        int[] freq = new int[256];
        for (int i = 0; i < a.length(); i++)
        {
            freq[a.charAt(i)]++;
            freq[b.charAt(i)]--;
        }
        for (int x : freq)
        {
            if (x != 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args)
    {
        System.out.println(isAnagram("listen", "silent"));
    }
}