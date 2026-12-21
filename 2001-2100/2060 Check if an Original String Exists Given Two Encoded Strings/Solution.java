
import java.util.*;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        Set<Integer>[][] dp = new HashSet[n + 1][m + 1];

        // Initialize DP array
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                dp[i][j] = new HashSet<>();
            }
        }

        dp[0][0].add(0);

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {

                for (int delta : dp[i][j]) {

                    int num = 0;

                    // Process numbers in s1
                    if (delta <= 0) {
                        for (int p = i; p < Math.min(i + 3, n); p++) {

                            if (Character.isDigit(s1.charAt(p))) {
                                num = num * 10 + (s1.charAt(p) - '0');
                                dp[p + 1][j].add(delta + num);
                            } else {
                                break;
                            }
                        }
                    }

                    num = 0;

                    // Process numbers in s2
                    if (delta >= 0) {
                        for (int q = j; q < Math.min(j + 3, m); q++) {

                            if (Character.isDigit(s2.charAt(q))) {
                                num = num * 10 + (s2.charAt(q) - '0');
                                dp[i][q + 1].add(delta - num);
                            } else {
                                break;
                            }
                        }
                    }

                    // Process characters in s1
                    if (i < n && delta < 0 &&
                        !Character.isDigit(s1.charAt(i))) {

                        dp[i + 1][j].add(delta + 1);
                    }

                    // Process characters in s2
                    if (j < m && delta > 0 &&
                        !Character.isDigit(s2.charAt(j))) {

                        dp[i][j + 1].add(delta - 1);
                    }

                    // Match characters when delta is zero
                    if (i < n && j < m &&
                        delta == 0 &&
                        s1.charAt(i) == s2.charAt(j)) {

                        dp[i + 1][j + 1].add(0);
                    }
                }
            }
        }

        return dp[n][m].contains(0);
    }
}
