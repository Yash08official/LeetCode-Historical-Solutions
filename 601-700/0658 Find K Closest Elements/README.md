---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0658 Find K Closest Elements/README.md
tags:
  - Array
  - Two Pointers
  - Binary Search
  - Sliding Window
  - Sorting
  - Heap (Priority Queue)
---

<!-- problem:start -->

# [658. Find K Closest Elements](https://leetcode.com/problems/find-k-closest-elements)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/find-k-closest-elements)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./658find-k-closest-elements.java)

## Description

<!-- description:start -->

Given a sorted integer array `arr`, two integers `k` and `x`, return the `k` closest integers to `x` in the array. The result should also be sorted in ascending order.

An integer `a` is closer to `x` than an integer `b` if:


	- `|a - x| < |b - x|`, or
	- `|a - x| == |b - x|` and `a < b`


 
Example 1:


Input: arr = [1,2,3,4,5], k = 4, x = 3

Output: [1,2,3,4]


Example 2:


Input: arr = [1,1,2,3,4,5], k = 4, x = -1

Output: [1,1,2,3]


 
Constraints:


	- `1 <= k <= arr.length`
	- `1 <= arr.length <= 10^4`
	- `arr` is sorted in ascending order.
	- `-10^4 <= arr[i], x <= 10^4`

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0;
        int right = arr.length - k;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (x - arr[mid] <= arr[mid + k] - x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = left; i < left + k; ++i) {
            ans.add(arr[i]);
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(log(N - k) + k)
- **Space Complexity:** O(1) excluding output

<!-- problem:end -->
