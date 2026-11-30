class Solution {
    private String s1, s2;
    private Boolean[][][] memo;

    public boolean isScramble(String s1, String s2) {
        int n = s1.length();
        if (n != s2.length()) return false;
        this.s1 = s1;
        this.s2 = s2;
        memo = new Boolean[n][n][n + 1];
        return solve(0, 0, n);
    }

    private boolean solve(int i, int j, int len) {
        if (memo[i][j][len] != null) return memo[i][j][len];

        if (s1.regionMatches(i, s2, j, len)) {
            return memo[i][j][len] = true;
        }

        // Prune: the substrings must have identical letter counts.
        int[] cnt = new int[26];
        for (int t = 0; t < len; t++) {
            cnt[s1.charAt(i + t) - 'a']++;
            cnt[s2.charAt(j + t) - 'a']--;
        }
        for (int c : cnt) {
            if (c != 0) return memo[i][j][len] = false;
        }

        for (int k = 1; k < len; k++) {
            // No swap
            if (solve(i, j, k) && solve(i + k, j + k, len - k)) {
                return memo[i][j][len] = true;
            }
            // Swap
            if (solve(i, j + len - k, k) && solve(i + k, j, len - k)) {
                return memo[i][j][len] = true;
            }
        }
        return memo[i][j][len] = false;
    }
}

        
    
