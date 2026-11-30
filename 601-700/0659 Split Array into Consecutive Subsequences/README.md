---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0659 Split Array into Consecutive Subsequences/README.md
tags:
  - Array
  - Hash Table
  - Greedy
  - Heap (Priority Queue)
---

<!-- problem:start -->

# [659. Split Array into Consecutive Subsequences](https://leetcode.com/problems/split-array-into-consecutive-subsequences)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/split-array-into-consecutive-subsequences)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./659split-array-into-consecutive-subsequences.java)

## Description

<!-- description:start -->

You are given an integer array `nums` that is sorted in non-decreasing order.

Determine if it is possible to split `nums` into one or more subsequences such that both of the following conditions are true:


	- Each subsequence is a consecutive increasing sequence (i.e. each integer is exactly one more than the previous integer).
	- All subsequences have a length of `3` or more.


Return `true` if you can split `nums` according to the above conditions, or `false` otherwise.

A subsequence of an array is a new array that is formed from the original array by deleting some (can be none) of the elements without disturbing the relative positions of the remaining elements. (i.e., `[1,3,5]` is a subsequence of `[<u>1</u>,2,<u>3</u>,4,<u>5</u>]` while `[1,3,2]` is not).

 
Example 1:


Input: nums = [1,2,3,3,4,5]
Output: true
Explanation: nums can be split into the following subsequences:
[<u>1</u>,<u>2</u>,<u>3</u>,3,4,5] --> 1, 2, 3
[1,2,3,<u>3</u>,<u>4</u>,<u>5</u>] --> 3, 4, 5


Example 2:


Input: nums = [1,2,3,3,4,4,5,5]
Output: true
Explanation: nums can be split into the following subsequences:
[<u>1</u>,<u>2</u>,<u>3</u>,3,<u>4</u>,4,<u>5</u>,5] --> 1, 2, 3, 4, 5
[1,2,3,<u>3</u>,4,<u>4</u>,5,<u>5</u>] --> 3, 4, 5


Example 3:


Input: nums = [1,2,3,4,4,5]
Output: false
Explanation: It is impossible to split nums into consecutive increasing subsequences of length 3 or more.


 
Constraints:


	- `1 <= nums.length <= 10^4`
	- `-1000 <= nums[i] <= 1000`
	- `nums` is sorted in non-decreasing order.

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public boolean isPossible(int[] nums) {
        Map<Integer, PriorityQueue<Integer>> d = new HashMap<>();
        for (int v : nums) {
            if (d.containsKey(v - 1)) {
                var q = d.get(v - 1);
                d.computeIfAbsent(v, k -> new PriorityQueue<>()).offer(q.poll() + 1);
                if (q.isEmpty()) {
                    d.remove(v - 1);
                }
            } else {
                d.computeIfAbsent(v, k -> new PriorityQueue<>()).offer(1);
            }
        }
        for (var v : d.values()) {
            if (v.peek() < 3) {
                return false;
            }
        }
        return true;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N log N)
- **Space Complexity:** O(N) heap map

<!-- problem:end -->
