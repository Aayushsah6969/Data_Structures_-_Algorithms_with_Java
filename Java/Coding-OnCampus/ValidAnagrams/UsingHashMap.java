import java.util.*;
class UsingHashMap {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        } else {

            HashMap<Character, Integer> map1 = new HashMap<>();
            HashMap<Character, Integer> map2 = new HashMap<>();
            int i;
            char ch;
            for (i = 0; i < s.length(); i++) {
                ch = s.charAt(i);
                map1.put(ch, map1.getOrDefault(ch, 0) + 1);
            }
            for (i = 0; i < t.length(); i++) {
                ch = t.charAt(i);
                map2.put(ch, map2.getOrDefault(ch, 0) + 1);
            }
            int freq1, freq2;
            int len;

            for (i = 0; i < s.length(); i++) {
                ch = s.charAt(i);
                freq1 = map1.getOrDefault(ch, 0);
                freq2 = map2.getOrDefault(ch, 0);
                if (freq1 != freq2) {
                    return false;
                }
            }
            return true;
        }
    }
}