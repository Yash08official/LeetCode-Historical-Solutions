---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0507 Perfect Number/README.md
tags:
  - Math
---

<!-- problem:start -->

# [507. Perfect Number](https://leetcode.com/problems/perfect-number)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/perfect-number)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./507perfect-number.java)

## Description

<!-- description:start -->

A <a href="https://en.wikipedia.org/wiki/Perfect_number" target="_blank">perfect number</a> is a positive integer that is equal to the sum of its positive divisors, excluding the number itself. A divisor of an integer `x` is an integer that can divide `x` evenly.

Given an integer `n`, return `true` if `n` is a perfect number, otherwise return `false`.

 
Example 1:


Input: num = 28
Output: true
Explanation: 28 = 1 + 2 + 4 + 7 + 14
1, 2, 4, 7, and 14 are all divisors of 28.


Example 2:


Input: num = 7
Output: false


 
Constraints:


	- `1 <= num <= 10^8`

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public boolean checkPerfectNumber(int num) {
        if (num == 1) {
            return false;
        }
        int s = 1;
        for (int i = 2; i <= num / i; ++i) {
            if (num % i == 0) {
                s += i;
                if (i != num / i) {
                    s += num / i;
                }
            }
        }
        return s == num;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(sqrt(num))
- **Space Complexity:** O(1)

<!-- problem:end -->
