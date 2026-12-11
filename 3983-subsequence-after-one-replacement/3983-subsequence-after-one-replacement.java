class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        int i = 0; // Max prefix of s matched using 0 replacements
        int j = 0; // Max prefix of s matched using at most 1 replacement

        for (char ch : t.toCharArray()) {
            if (j == n) {
                return true;
            }
            
            // Option 1: Extend the 1-replacement state with an exact match
            if (s.charAt(j) == ch) {
                ++j;
            }
            
            // Option 2: Use our 1 replacement on the current character ch
            // If i < n, we can advance from i (0 replacements) to i + 1 (1 replacement)
            if (i < n && j < i + 1) {
                j = i + 1;
            }
            
            // Update the 0-replacement state
            if (i < n && s.charAt(i) == ch) {
                ++i;
            }
        }
        
        return j == n;
    }
}
