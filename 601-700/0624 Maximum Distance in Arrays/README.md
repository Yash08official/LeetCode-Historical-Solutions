---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0624 Maximum Distance in Arrays/README.md
tags:
  - Array
  - Greedy
---

<!-- problem:start -->

# [624. Maximum Distance in Arrays](https://leetcode.com/problems/maximum-distance-in-arrays)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/maximum-distance-in-arrays)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./624maximum-distance-in-arrays.java)

## Description

<!-- description:start -->

You are given `m` `arrays`, where each array is sorted in ascending order.

You can pick up two integers from two different arrays (each array picks one) and calculate the distance. We define the distance between two integers `a` and `b` to be their absolute difference `|a - b|`.

Return the maximum distance.

 
Example 1:


Input: arrays = [[1,2,3],[4,5],[1,2,3]]
Output: 4
Explanation: One way to reach the maximum distance 4 is to pick 1 in the first or third array and pick 5 in the second array.


Example 2:


Input: arrays = [[1],[1]]
Output: 0


 
Constraints:


	- `m == arrays.length`
	- `2 <= m <= 10^5`
	- `1 <= arrays[i].length <= 500`
	- `-10^4 <= arrays[i][j] <= 10^4`
	- `arrays[i]` is sorted in ascending order.
	- There will be at most `10^5` integers in all the arrays.

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int ans = 0;
        int mi = arrays.get(0).get(0);
        int mx = arrays.get(0).get(arrays.get(0).size() - 1);
        for (int i = 1; i < arrays.size(); ++i) {
            var arr = arrays.get(i);
            int a = Math.abs(arr.get(0) - mx);
            int b = Math.abs(arr.get(arr.size() - 1) - mi);
            ans = Math.max(ans, Math.max(a, b));
            mi = Math.min(mi, arr.get(0));
            mx = Math.max(mx, arr.get(arr.size() - 1));
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(M) where M is number of arrays
- **Space Complexity:** O(1)

<!-- problem:end -->
