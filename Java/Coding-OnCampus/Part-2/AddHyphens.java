class Solution {

    public String addHyphens(String s) {

        // YOUR CODE HERE
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
                result.append('-');
                result.append(c);
                result.append('-');
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}


public class AddHyphens {

    public static void main(String[] args) {

        Solution solution = new Solution();

        System.out.println(solution.addHyphens("hello"));
        System.out.println(solution.addHyphens("Apple"));
        System.out.println(solution.addHyphens("aeiou"));
        System.out.println(solution.addHyphens("HELLO"));
        System.out.println(solution.addHyphens("programming"));
    }
}