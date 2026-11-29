---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0560 Subarray Sum Equals K/README.md
tags:
  - Array
  - Hash Table
  - Prefix Sum
---

<!-- problem:start -->

# [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/subarray-sum-equals-k)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./560subarray-sum-equals-k.java)

## Description

<!-- description:start -->

Given an array of integers `nums` and an integer `k`, return the total number of subarrays whose sum equals to `k`.

A subarray is a contiguous non-empty sequence of elements within an array.

 
Example 1:
Input: nums = [1,1,1], k = 2
Output: 2
Example 2:
Input: nums = [1,2,3], k = 3
Output: 2

 
Constraints:


	- `1 <= nums.length <= 2 * 10^4`
	- `-1000 <= nums[i] <= 1000`
	- `-10^7 <= k <= 10^7`

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> counter = new HashMap<>();
        counter.put(0, 1);
        int ans = 0, s = 0;
        for (int x : nums) {
            s += x;
            ans += counter.getOrDefault(s - k, 0);
            counter.merge(s, 1, Integer::sum);
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N)
- **Space Complexity:** O(N) for prefix sum frequency map

<!-- problem:end -->
