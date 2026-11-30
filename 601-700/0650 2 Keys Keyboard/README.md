---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0650 2 Keys Keyboard/README.md
tags:
  - Math
  - Dynamic Programming
---

<!-- problem:start -->

# [650. 2 Keys Keyboard](https://leetcode.com/problems/2-keys-keyboard)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/2-keys-keyboard)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./6502-keys-keyboard.java)

## Description

<!-- description:start -->

There is only one character `'A'` on the screen of a notepad. You can perform one of two operations on this notepad for each step:


	- Copy All: You can copy all the characters present on the screen (a partial copy is not allowed).
	- Paste: You can paste the characters which are copied last time.


Given an integer `n`, return the minimum number of operations to get the character `'A'` exactly `n` times on the screen.

 
Example 1:


Input: n = 3
Output: 3
Explanation: Initially, we have one character 'A'.
In step 1, we use Copy All operation.
In step 2, we use Paste operation to get 'AA'.
In step 3, we use Paste operation to get 'AAA'.


Example 2:


Input: n = 1
Output: 0


 
Constraints:


	- `1 <= n <= 1000`

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public int minSteps(int n) {
        int res = 0;
        for (int i = 2; n > 1; ++i) {
            while (n % i == 0) {
                res += i;
                n /= i;
            }
        }
        return res;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(sqrt(n)) prime factorization
- **Space Complexity:** O(1)

<!-- problem:end -->
