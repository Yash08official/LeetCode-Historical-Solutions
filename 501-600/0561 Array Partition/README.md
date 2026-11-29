---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0561 Array Partition/README.md
tags:
  - Array
  - Greedy
  - Sorting
  - Counting Sort
---

<!-- problem:start -->

# [561. Array Partition](https://leetcode.com/problems/array-partition)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/array-partition)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./561array-partition.java)

## Description

<!-- description:start -->

Given an integer array `nums` of `2n` integers, group these integers into `n` pairs `(a<sub>1</sub>, b<sub>1</sub>), (a<sub>2</sub>, b<sub>2</sub>), ..., (a<sub>n</sub>, b<sub>n</sub>)` such that the sum of `min(a<sub>i</sub>, b<sub>i</sub>)` for all `i` is maximized. Return the maximized sum.

 
Example 1:


Input: nums = [1,4,3,2]
Output: 4
Explanation: All possible pairings (ignoring the ordering of elements) are:
1. (1, 4), (2, 3) -> min(1, 4) + min(2, 3) = 1 + 2 = 3
2. (1, 3), (2, 4) -> min(1, 3) + min(2, 4) = 1 + 2 = 3
3. (1, 2), (3, 4) -> min(1, 2) + min(3, 4) = 1 + 3 = 4
So the maximum possible sum is 4.

Example 2:


Input: nums = [6,2,6,5,1,2]
Output: 9
Explanation: The optimal pairing is (2, 1), (2, 5), (6, 6). min(2, 1) + min(2, 5) + min(6, 6) = 1 + 2 + 6 = 9.


 
Constraints:


	- `1 <= n <= 10^4`
	- `nums.length == 2 * n`
	- `-10^4 <= nums[i] <= 10^4`

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for (int i = 0; i < nums.length; i += 2) {
            ans += nums[i];
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N log N)
- **Space Complexity:** O(log N) sorting space

<!-- problem:end -->
