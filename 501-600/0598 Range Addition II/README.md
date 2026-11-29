---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0598 Range Addition II/README.md
tags:
  - Array
  - Math
---

<!-- problem:start -->

# [598. Range Addition II](https://leetcode.com/problems/range-addition-ii)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/range-addition-ii)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./598range-addition-ii.java)

## Description

<!-- description:start -->

You are given an `m x n` matrix `M` initialized with all `0`'s and an array of operations `ops`, where `ops[i] = [a<sub>i</sub>, b<sub>i</sub>]` means `M[x][y]` should be incremented by one for all `0 <= x < a<sub>i</sub>` and `0 <= y < b<sub>i</sub>`.

Count and return the number of maximum integers in the matrix after performing all the operations.

 
Example 1:


Input: m = 3, n = 3, ops = [[2,2],[3,3]]
Output: 4
Explanation: The maximum integer in M is 2, and there are four of it in M. So return 4.


Example 2:


Input: m = 3, n = 3, ops = [[2,2],[3,3],[3,3],[3,3],[2,2],[3,3],[3,3],[3,3],[2,2],[3,3],[3,3],[3,3]]
Output: 4


Example 3:


Input: m = 3, n = 3, ops = []
Output: 9


 
Constraints:


	- `1 <= m, n <= 4 * 10^4`
	- `0 <= ops.length <= 10^4`
	- `ops[i].length == 2`
	- `1 <= a<sub>i</sub> <= m`
	- `1 <= b<sub>i</sub> <= n`

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public int maxCount(int m, int n, int[][] ops) {
        for (int[] op : ops) {
            m = Math.min(m, op[0]);
            n = Math.min(n, op[1]);
        }
        return m * n;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(k)
- **Space Complexity:** O(1) where k is ops.length

<!-- problem:end -->
