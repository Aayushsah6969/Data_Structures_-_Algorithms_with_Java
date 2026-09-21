class FirstUnique {
    public int firstUniqChar(String s) {
        int i, j;
        for (i = 0; i < s.length(); i++) {
            boolean repeated = false;
            for (j = 0; j < s.length(); j++) {
                if (i != j) {
                    if (s.charAt(i) == s.charAt(j)) {
                        repeated = true;
                        break;
                    }
                }
            }
            if (!repeated) {
                return i;
            }
        }
        return -1;
    }
}