class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> ans = new ArrayList<>();
        
        for (String word : words) {
            if (check(word, pattern)) {
                ans.add(word);
            }
        }
        
        return ans;
    }

    public boolean check(String word, String pattern) {
        int[] map1 = new int[26];
        int[] map2 = new int[26];
        
        for (int i = 0; i < word.length(); i++) {
            int c1 = word.charAt(i) - 'a';
            int c2 = pattern.charAt(i) - 'a';
            
            if (map1[c1] != map2[c2]) {
                return false;
            }
            
            map1[c1] = i + 1;
            map2[c2] = i + 1;
        }
        
        return true;
        
    }
}