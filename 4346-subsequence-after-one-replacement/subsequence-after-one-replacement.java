class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }

        // Check if s is already a subsequence of t (0 replacements)
        int si = 0, ti = 0;
        while (si < m && ti < n) {
            if (s.charAt(si) == t.charAt(ti)) {
                si++;
            }
            ti++;
        }
        if (si == m) {
            return true;
        }

        // pref[i] = earliest index in t after matching s[0..i-1]; n if impossible
        int[] pref = new int[m];
        int curT = 0;
        for (int i = 0; i < m; i++) {
            pref[i] = (curT <= n) ? curT - 1 : n;
            while (curT < n && t.charAt(curT) != s.charAt(i)) {
                curT++;
            }
            if (curT < n) {
                curT++;
            } else {
                curT = n + 1;
            }
        }

        // suff[i] = latest index in t before matching s[i+1..m-1]; -1 if impossible
        int[] suff = new int[m];
        curT = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            suff[i] = curT + 1;
            while (curT >= 0 && t.charAt(curT) != s.charAt(i)) {
                curT--;
            }
            if (curT >= 0) {
                curT--;
            } else {
                curT = -2;
            }
        }

        // Try replacing s[i] and placing it strictly between pref[i] and suff[i]
        for (int i = 0; i < m; i++) {
            if (pref[i] != n && suff[i] != -1 && suff[i] - pref[i] >= 2) {
                return true;
            }
        }

        return false;
    }
}