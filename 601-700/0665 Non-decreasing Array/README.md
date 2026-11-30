---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0665 Non-decreasing Array/README.md
tags:
  - Array
---

<!-- problem:start -->

# [665. Non-decreasing Array](https://leetcode.com/problems/non-decreasing-array)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/non-decreasing-array)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./665non-decreasing-array.java)

## Description

<!-- description:start -->

Given an array `nums` with `n` integers, your task is to check if it could become non-decreasing by modifying at most one element.

We define an array is non-decreasing if `nums[i] <= nums[i + 1]` holds for every `i` (0-based) such that (`0 <= i <= n - 2`).

 
Example 1:


Input: nums = [4,2,3]
Output: true
Explanation: You could modify the first 4 to 1 to get a non-decreasing array.


Example 2:


Input: nums = [4,2,1]
Output: false
Explanation: You cannot get a non-decreasing array by modifying at most one element.


 
Constraints:


	- `n == nums.length`
	- `1 <= n <= 10^4`
	- `-10^5 <= nums[i] <= 10^5`

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public boolean checkPossibility(int[] nums) {
        for (int i = 0; i < nums.length - 1; ++i) {
            int a = nums[i], b = nums[i + 1];
            if (a > b) {
                nums[i] = b;
                if (isSorted(nums)) {
                    return true;
                }
                nums[i] = a;
                nums[i + 1] = a;
                return isSorted(nums);
            }
        }
        return true;
    }

    private boolean isSorted(int[] nums) {
        for (int i = 0; i < nums.length - 1; ++i) {
            if (nums[i] > nums[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N)
- **Space Complexity:** O(1)

<!-- problem:end -->
