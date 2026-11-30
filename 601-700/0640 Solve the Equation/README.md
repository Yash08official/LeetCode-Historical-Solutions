---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0640 Solve the Equation/README.md
tags:
  - Math
  - String
  - Simulation
  - Linear Algebra
---

<!-- problem:start -->

# [640. Solve the Equation](https://leetcode.com/problems/solve-the-equation)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/solve-the-equation)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./640solve-the-equation.java)

## Description

<!-- description:start -->

Solve a given equation and return the value of `'x'` in the form of a string `"x=#value"`. The equation contains only `'+'`, `'-'` operation, the variable `'x'` and its coefficient. You should return `"No solution"` if there is no solution for the equation, or `"Infinite solutions"` if there are infinite solutions for the equation.

If there is exactly one solution for the equation, we ensure that the value of `'x'` is an integer.

 
Example 1:


Input: equation = "x+5-3+x=6+x-2"
Output: "x=2"


Example 2:


Input: equation = "x=x"
Output: "Infinite solutions"


Example 3:


Input: equation = "2x=x"
Output: "x=0"


 
Constraints:


	- `3 <= equation.length <= 1000`
	- `equation` has exactly one `'='`.
	- `equation` consists of integers with an absolute value in the range `[0, 100]` without any leading zeros, and the variable `'x'`.
	- The input is generated that if there is a single solution, it will be an integer.

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public String solveEquation(String equation) {
        String[] es = equation.split("=");
        int[] a = f(es[0]), b = f(es[1]);
        int x1 = a[0], y1 = a[1];
        int x2 = b[0], y2 = b[1];
        if (x1 == x2) {
            return y1 == y2 ? "Infinite solutions" : "No solution";
        }
        return "x=" + (y2 - y1) / (x1 - x2);
    }

    private int[] f(String s) {
        int x = 0, y = 0;
        if (s.charAt(0) != '-') {
            s = "+" + s;
        }
        int i = 0, n = s.length();
        while (i < n) {
            int sign = s.charAt(i) == '+' ? 1 : -1;
            ++i;
            int j = i;
            while (j < n && s.charAt(j) != '+' && s.charAt(j) != '-') {
                ++j;
            }
            String v = s.substring(i, j);
            if (s.charAt(j - 1) == 'x') {
                x += sign * (v.length() > 1 ? Integer.parseInt(v.substring(0, v.length() - 1)) : 1);
            } else {
                y += sign * Integer.parseInt(v);
            }
            i = j;
        }
        return new int[] {x, y};
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(L) where L is equation length
- **Space Complexity:** O(L)

<!-- problem:end -->
