---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0583 Delete Operation for Two Strings/README.md
tags:
  - String
  - Dynamic Programming
  - Longest Common Subsequence
---

<!-- problem:start -->

# [583. Delete Operation for Two Strings](https://leetcode.com/problems/delete-operation-for-two-strings)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/delete-operation-for-two-strings)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./583delete-operation-for-two-strings.java)

## Description

<!-- description:start -->

Given two strings `word1` and `word2`, return the minimum number of steps required to make `word1` and `word2` the same.

In one step, you can delete exactly one character in either string.

 
Example 1:


Input: word1 = "sea", word2 = "eat"
Output: 2
Explanation: You need one step to make "sea" to "ea" and another step to make "eat" to "ea".


Example 2:


Input: word1 = "leetcode", word2 = "etco"
Output: 4


 
Constraints:


	- `1 <= word1.length, word2.length <= 500`
	- `word1` and `word2` consist of only lowercase English letters.

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] f = new int[m + 1][n + 1];
        for (int i = 0; i <= m; ++i) {
            f[i][0] = i;
        }
        for (int j = 0; j <= n; ++j) {
            f[0][j] = j;
        }
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                char a = word1.charAt(i - 1);
                char b = word2.charAt(j - 1);
                if (a == b) {
                    f[i][j] = f[i - 1][j - 1];
                } else {
                    f[i][j] = Math.min(f[i - 1][j], f[i][j - 1]) + 1;
                }
            }
        }
        return f[m][n];
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(m * n)
- **Space Complexity:** O(m * n) for 2D DP table

<!-- problem:end -->
