---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0565 Array Nesting/README.md
tags:
  - Array
  - Depth-First Search
---

<!-- problem:start -->

# [565. Array Nesting](https://leetcode.com/problems/array-nesting)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/array-nesting)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./565array-nesting.java)

## Description

<!-- description:start -->

You are given an integer array `nums` of length `n` where `nums` is a permutation of the numbers in the range `[0, n - 1]`.

You should build a set `s[k] = {nums[k], nums[nums[k]], nums[nums[nums[k]]], ... }` subjected to the following rule:


	- The first element in `s[k]` starts with the selection of the element `nums[k]` of `index = k`.
	- The next element in `s[k]` should be `nums[nums[k]]`, and then `nums[nums[nums[k]]]`, and so on.
	- We stop adding right before a duplicate element occurs in `s[k]`.


Return the longest length of a set `s[k]`.

 
Example 1:


Input: nums = [5,4,0,3,1,6,2]
Output: 4
Explanation: 
nums[0] = 5, nums[1] = 4, nums[2] = 0, nums[3] = 3, nums[4] = 1, nums[5] = 6, nums[6] = 2.
One of the longest sets s[k]:
s[0] = {nums[0], nums[5], nums[6], nums[2]} = {5, 6, 2, 0}


Example 2:


Input: nums = [0,1,2]
Output: 1


 
Constraints:


	- `1 <= nums.length <= 10^5`
	- `0 <= nums[i] < nums.length`
	- All the values of `nums` are unique.

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public int arrayNesting(int[] nums) {
        int ans = 0, n = nums.length;
        for (int i = 0; i < n; ++i) {
            int cnt = 0;
            int j = i;
            while (nums[j] < n) {
                int k = nums[j];
                nums[j] = n;
                j = k;
                cnt++;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N)
- **Space Complexity:** O(1) in-place cycle traversal

<!-- problem:end -->
