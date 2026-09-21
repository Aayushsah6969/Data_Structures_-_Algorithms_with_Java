import java.util.*;
class FirstUniqueOptimised {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int i,j;
        for(i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        for(i=0; i<s.length();i++){
            int freq = map.get(s.charAt(i));
            if(freq == 1){
                return i;
            }
        }
        return -1;
    }
}