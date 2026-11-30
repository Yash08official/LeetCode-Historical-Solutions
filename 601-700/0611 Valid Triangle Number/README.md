---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0611 Valid Triangle Number/README.md
tags:
  - Array
  - Two Pointers
  - Binary Search
  - Greedy
  - Sorting
---

<!-- problem:start -->

# [611. Valid Triangle Number](https://leetcode.com/problems/valid-triangle-number)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/valid-triangle-number)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./611valid-triangle-number.java)

## Description

<!-- description:start -->

Given an integer array `nums`, return the number of triplets chosen from the array that can make triangles if we take them as side lengths of a triangle.

 
Example 1:


Input: nums = [2,2,3,4]
Output: 3
Explanation: Valid combinations are: 
2,3,4 (using the first 2)
2,3,4 (using the second 2)
2,2,3


Example 2:


Input: nums = [4,2,3,4]
Output: 4


 
Constraints:


	- `1 <= nums.length <= 1000`
	- `0 <= nums[i] <= 1000`

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for (int i = 0, n = nums.length; i < n - 2; ++i) {
            for (int j = i + 1; j < n - 1; ++j) {
                int left = j + 1, right = n;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (nums[mid] >= nums[i] + nums[j]) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                ans += left - j - 1;
            }
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N^2 log N)
- **Space Complexity:** O(log N) sorting space

<!-- problem:end -->
