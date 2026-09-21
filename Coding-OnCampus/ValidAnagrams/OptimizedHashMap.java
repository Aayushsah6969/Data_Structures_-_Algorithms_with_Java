import java.util.*;

public class OptimizedHashMap {
    
public static void main(String[] args) {
    



        if(s.length() != t.length()){
            return false;
        }else{
            HashMap<Character, Integer> map = new HashMap<>();
            int i, freq;
            char ch;
            for(i=0; i<s.length();i++){
                ch = s.charAt(i);
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
            for(i=0; i<t.length();i++){
                ch = t.charAt(i);
                map.put(ch,map.getOrDefault(ch,0)-1);
            }
            for(char cha : map.keySet()){
                freq = map.get(cha);
                if(freq != 0){
                    return false;
                }
            }
        }
        return true;
    }
}
