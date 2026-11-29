---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0572 Subtree of Another Tree/README.md
tags:
  - Tree
  - Depth-First Search
  - String Matching
  - Binary Tree
  - Hash Function
---

<!-- problem:start -->

# [572. Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/subtree-of-another-tree)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./572subtree-of-another-tree.java)

## Description

<!-- description:start -->

Given the roots of two binary trees `root` and `subRoot`, return `true` if there is a subtree of `root` with the same structure and node values of` subRoot` and `false` otherwise.

A subtree of a binary tree `tree` is a tree that consists of a node in `tree` and all of this node's descendants. The tree `tree` could also be considered as a subtree of itself.

 
Example 1:


Input: root = [3,4,5,1,2], subRoot = [4,1,2]
Output: true


Example 2:


Input: root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]
Output: false


 
Constraints:


	- The number of nodes in the `root` tree is in the range `[1, 2000]`.
	- The number of nodes in the `subRoot` tree is in the range `[1, 1000]`.
	- `-10^4 <= root.val <= 10^4`
	- `-10^4 <= subRoot.val <= 10^4`

<!-- description:end -->

## Solutions

### Java

``` java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) {
            return false;
        }
        return same(root, subRoot) || isSubtree(root.left, subRoot)
            || isSubtree(root.right, subRoot);
    }

    private boolean same(TreeNode p, TreeNode q) {
        if (p == null || q == null) {
            return p == q;
        }
        return p.val == q.val && same(p.left, q.left) && same(p.right, q.right);
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(M * N)
- **Space Complexity:** O(H) recursion stack

<!-- problem:end -->
