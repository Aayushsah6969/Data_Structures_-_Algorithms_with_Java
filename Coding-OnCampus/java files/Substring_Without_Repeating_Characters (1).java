import java.util.*;
class Substring_Without_Repeating_Characters
{
    public static int longestUnique(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0, max = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (map.containsKey(ch))
                left = Math.max(left, map.get(ch) + 1);

            map.put(ch, right);
            max = Math.max(max, right - left + 1);
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(longestUnique("abcabcbb"));
    }
}