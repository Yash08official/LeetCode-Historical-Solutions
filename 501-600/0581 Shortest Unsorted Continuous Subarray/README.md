---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0581 Shortest Unsorted Continuous Subarray/README.md
tags:
  - Array
  - Two Pointers
  - Stack
  - Greedy
  - Sorting
  - Monotonic Stack
---

<!-- problem:start -->

# [581. Shortest Unsorted Continuous Subarray](https://leetcode.com/problems/shortest-unsorted-continuous-subarray)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/shortest-unsorted-continuous-subarray)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./581shortest-unsorted-continuous-subarray.java)

## Description

<!-- description:start -->

Given an integer array `nums`, you need to find one continuous subarray such that if you only sort this subarray in non-decreasing order, then the whole array will be sorted in non-decreasing order.

Return the shortest such subarray and output its length.

 
Example 1:


Input: nums = [2,6,4,8,10,9,15]
Output: 5
Explanation: You need to sort [6, 4, 8, 10, 9] in ascending order to make the whole array sorted in ascending order.


Example 2:


Input: nums = [1,2,3,4]
Output: 0


Example 3:


Input: nums = [1]
Output: 0


 
Constraints:


	- `1 <= nums.length <= 10^4`
	- `-10^5 <= nums[i] <= 10^5`


 
Follow up: Can you solve it in `O(n)` time complexity?

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[] arr = nums.clone();
        Arrays.sort(arr);
        int l = 0, r = arr.length - 1;
        while (l <= r && nums[l] == arr[l]) {
            l++;
        }
        while (l <= r && nums[r] == arr[r]) {
            r--;
        }
        return r - l + 1;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N log N)
- **Space Complexity:** O(N) for array clone

<!-- problem:end -->
