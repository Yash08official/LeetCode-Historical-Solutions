---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0566 Reshape the Matrix/README.md
tags:
  - Array
  - Matrix
  - Simulation
---

<!-- problem:start -->

# [566. Reshape the Matrix](https://leetcode.com/problems/reshape-the-matrix)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/reshape-the-matrix)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./566reshape-the-matrix.java)

## Description

<!-- description:start -->

In MATLAB, there is a handy function called `reshape` which can reshape an `m x n` matrix into a new one with a different size `r x c` keeping its original data.

You are given an `m x n` matrix `mat` and two integers `r` and `c` representing the number of rows and the number of columns of the wanted reshaped matrix.

The reshaped matrix should be filled with all the elements of the original matrix in the same row-traversing order as they were.

If the `reshape` operation with given parameters is possible and legal, output the new reshaped matrix; Otherwise, output the original matrix.

 
Example 1:


Input: mat = [[1,2],[3,4]], r = 1, c = 4
Output: [[1,2,3,4]]


Example 2:


Input: mat = [[1,2],[3,4]], r = 2, c = 4
Output: [[1,2],[3,4]]


 
Constraints:


	- `m == mat.length`
	- `n == mat[i].length`
	- `1 <= m, n <= 100`
	- `-1000 <= mat[i][j] <= 1000`
	- `1 <= r, c <= 300`

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length, n = mat[0].length;
        if (m * n != r * c) {
            return mat;
        }
        int[][] ans = new int[r][c];
        for (int i = 0; i < m * n; ++i) {
            ans[i / c][i % c] = mat[i / n][i % n];
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(m * n)
- **Space Complexity:** O(1) excluding output matrix

<!-- problem:end -->
