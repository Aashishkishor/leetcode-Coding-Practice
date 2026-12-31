class Solution {
    public int expressiveWords(String s, String[] words) {
        int res = 0;
        for (String w : words) {
            if (stretchy(s, w)) {
                res++;
            }
        }
        return res;
    }

    private boolean stretchy(String s, String w) {
        int i = 0;
        int j = 0;
        int n = s.length();
        int m = w.length();

        while (i < n && j < m) {
            if (s.charAt(i) != w.charAt(j)) {
                return false;
            }
            int lenS = 1;
            while (i + lenS < n && s.charAt(i + lenS) == s.charAt(i)) {
                lenS++;
            }
            int lenW = 1;
            while (j + lenW < m && w.charAt(j + lenW) == w.charAt(j)) {
                lenW++;
            }
            if (lenS != lenW && (lenS < lenW || lenS < 3)) {
                return false;
            }
            i += lenS;
            j += lenW;
        }

        return i == n && j == m;
    }
}