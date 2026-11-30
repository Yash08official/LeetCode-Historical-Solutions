---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0647 Palindromic Substrings/README.md
tags:
  - Two Pointers
  - String
  - Dynamic Programming
---

<!-- problem:start -->

# [647. Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/palindromic-substrings)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./647palindromic-substrings.java)

## Description

<!-- description:start -->

Given a string `s`, return the number of palindromic substrings in it.

A string is a palindrome when it reads the same backward as forward.

A substring is a contiguous sequence of characters within the string.

 
Example 1:


Input: s = "abc"
Output: 3
Explanation: Three palindromic strings: "a", "b", "c".


Example 2:


Input: s = "aaa"
Output: 6
Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".


 
Constraints:


	- `1 <= s.length <= 1000`
	- `s` consists of lowercase English letters.

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public int countSubstrings(String s) {
        StringBuilder sb = new StringBuilder("^#");
        for (char ch : s.toCharArray()) {
            sb.append(ch).append('#');
        }
        String t = sb.append('$').toString();
        int n = t.length();
        int[] p = new int[n];
        int pos = 0, maxRight = 0;
        int ans = 0;
        for (int i = 1; i < n - 1; i++) {
            p[i] = maxRight > i ? Math.min(maxRight - i, p[2 * pos - i]) : 1;
            while (t.charAt(i - p[i]) == t.charAt(i + p[i])) {
                p[i]++;
            }
            if (i + p[i] > maxRight) {
                maxRight = i + p[i];
                pos = i;
            }
            ans += p[i] / 2;
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N) using Manacher's algorithm
- **Space Complexity:** O(N)

<!-- problem:end -->
