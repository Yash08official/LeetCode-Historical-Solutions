---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0646 Maximum Length of Pair Chain/README.md
tags:
  - Array
  - Dynamic Programming
  - Greedy
  - Sorting
  - Longest Increasing Subsequence
---

<!-- problem:start -->

# [646. Maximum Length of Pair Chain](https://leetcode.com/problems/maximum-length-of-pair-chain)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/maximum-length-of-pair-chain)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./646maximum-length-of-pair-chain.java)

## Description

<!-- description:start -->

You are given an array of `n` pairs `pairs` where `pairs[i] = [left<sub>i</sub>, right<sub>i</sub>]` and `left<sub>i</sub> < right<sub>i</sub>`.

A pair `p2 = [c, d]` follows a pair `p1 = [a, b]` if `b < c`. A chain of pairs can be formed in this fashion.

Return the length longest chain which can be formed.

You do not need to use up all the given intervals. You can select pairs in any order.

 
Example 1:


Input: pairs = [[1,2],[2,3],[3,4]]
Output: 2
Explanation: The longest chain is [1,2] -> [3,4].


Example 2:


Input: pairs = [[1,2],[7,8],[4,5]]
Output: 3
Explanation: The longest chain is [1,2] -> [4,5] -> [7,8].


 
Constraints:


	- `n == pairs.length`
	- `1 <= n <= 1000`
	- `-1000 <= left<sub>i</sub> < right<sub>i</sub> <= 1000`

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
        int ans = 0, pre = Integer.MIN_VALUE;
        for (var p : pairs) {
            if (pre < p[0]) {
                ++ans;
                pre = p[1];
            }
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N log N)
- **Space Complexity:** O(log N) sorting space

<!-- problem:end -->
