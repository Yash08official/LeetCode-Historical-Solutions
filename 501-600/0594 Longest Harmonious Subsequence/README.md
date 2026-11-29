---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0594 Longest Harmonious Subsequence/README.md
tags:
  - Array
  - Hash Table
  - Sliding Window
  - Sorting
  - Counting
---

<!-- problem:start -->

# [594. Longest Harmonious Subsequence](https://leetcode.com/problems/longest-harmonious-subsequence)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/longest-harmonious-subsequence)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./594longest-harmonious-subsequence.java)

## Description

<!-- description:start -->

We define a harmonious array as an array where the difference between its maximum value and its minimum value is exactly `1`.

Given an integer array `nums`, return the length of its longest harmonious subsequence among all its possible subsequences.

 
Example 1:


Input: nums = [1,3,2,2,5,2,3,7]

Output: 5

Explanation:

The longest harmonious subsequence is `[3,2,2,2,3]`.


Example 2:


Input: nums = [1,2,3,4]

Output: 2

Explanation:

The longest harmonious subsequences are `[1,2]`, `[2,3]`, and `[3,4]`, all of which have a length of 2.


Example 3:


Input: nums = [1,1,1,1]

Output: 0

Explanation:

No harmonic subsequence exists.


 
Constraints:


	- `1 <= nums.length <= 2 * 10^4`
	- `-10^9 <= nums[i] <= 10^9`

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public int findLHS(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        int ans = 0;
        for (var e : cnt.entrySet()) {
            int x = e.getKey(), c = e.getValue();
            if (cnt.containsKey(x + 1)) {
                ans = Math.max(ans, c + cnt.get(x + 1));
            }
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N)
- **Space Complexity:** O(N) for frequency map

<!-- problem:end -->
