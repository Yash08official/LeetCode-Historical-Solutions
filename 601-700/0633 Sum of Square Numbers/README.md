---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0633 Sum of Square Numbers/README.md
tags:
  - Math
  - Two Pointers
  - Binary Search
---

<!-- problem:start -->

# [633. Sum of Square Numbers](https://leetcode.com/problems/sum-of-square-numbers)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/sum-of-square-numbers)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./633sum-of-square-numbers.java)

## Description

<!-- description:start -->

Given a non-negative integer `c`, decide whether there're two integers `a` and `b` such that `a^2 + b^2 = c`.

 
Example 1:


Input: c = 5
Output: true
Explanation: 1 * 1 + 2 * 2 = 5


Example 2:


Input: c = 3
Output: false


 
Constraints:


	- `0 <= c <= 2^31 - 1`

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public boolean judgeSquareSum(int c) {
        int n = (int) Math.sqrt(c);
        for (int i = 2; i <= n; ++i) {
            if (c % i == 0) {
                int exp = 0;
                while (c % i == 0) {
                    c /= i;
                    ++exp;
                }
                if (i % 4 == 3 && exp % 2 != 0) {
                    return false;
                }
            }
        }
        return c % 4 != 3;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(sqrt(c))
- **Space Complexity:** O(1)

<!-- problem:end -->
