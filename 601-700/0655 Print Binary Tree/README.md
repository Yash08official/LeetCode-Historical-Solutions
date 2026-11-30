---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0655 Print Binary Tree/README.md
tags:
  - Tree
  - Depth-First Search
  - Breadth-First Search
  - Binary Tree
---

<!-- problem:start -->

# [655. Print Binary Tree](https://leetcode.com/problems/print-binary-tree)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/print-binary-tree)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./655print-binary-tree.java)

## Description

<!-- description:start -->

Given the `root` of a binary tree, construct a 0-indexed `m x n` string matrix `res` that represents a formatted layout of the tree. The formatted layout matrix should be constructed using the following rules:


	- The height of the tree is `height` and the number of rows `m` should be equal to `height + 1`.
	- The number of columns `n` should be equal to `2^height+1 - 1`.
	- Place the root node in the middle of the top row (more formally, at location `res[0][(n-1)/2]`).
	- For each node that has been placed in the matrix at position `res[r][c]`, place its left child at `res[r+1][c-2^height-r-1]` and its right child at `res[r+1][c+2^height-r-1]`.
	- Continue this process until all the nodes in the tree have been placed.
	- Any empty cells should contain the empty string `""`.


Return the constructed matrix `res`.

 
Example 1:


Input: root = [1,2]
Output: 
[["","1",""],
 ["2","",""]]


Example 2:


Input: root = [1,2,3,null,4]
Output: 
[["","","","1","","",""],
 ["","2","","","","3",""],
 ["","","4","","","",""]]


 
Constraints:


	- The number of nodes in the tree is in the range `[1, 2^10]`.
	- `-99 <= Node.val <= 99`
	- The depth of the tree will be in the range `[1, 10]`.

<!-- description:end -->

## Solutions

### Java

```java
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
    public List<List<String>> printTree(TreeNode root) {
        int h = height(root);
        int m = h + 1, n = (1 << (h + 1)) - 1;
        String[][] res = new String[m][n];
        for (int i = 0; i < m; ++i) {
            Arrays.fill(res[i], "");
        }
        Deque<Tuple> q = new ArrayDeque<>();
        q.offer(new Tuple(root, 0, (n - 1) / 2));
        while (!q.isEmpty()) {
            Tuple p = q.pollFirst();
            root = p.node;
            int r = p.r, c = p.c;
            res[r][c] = String.valueOf(root.val);
            if (root.left != null) {
                q.offer(new Tuple(root.left, r + 1, c - (1 << (h - r - 1))));
            }
            if (root.right != null) {
                q.offer(new Tuple(root.right, r + 1, c + (1 << (h - r - 1))));
            }
        }
        List<List<String>> ans = new ArrayList<>();
        for (String[] t : res) {
            ans.add(Arrays.asList(t));
        }
        return ans;
    }

    private int height(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int h = -1;
        while (!q.isEmpty()) {
            ++h;
            for (int n = q.size(); n > 0; --n) {
                root = q.pollFirst();
                if (root.left != null) {
                    q.offer(root.left);
                }
                if (root.right != null) {
                    q.offer(root.right);
                }
            }
        }
        return h;
    }
}

class Tuple {
    TreeNode node;
    int r;
    int c;

    public Tuple(TreeNode node, int r, int c) {
        this.node = node;
        this.r = r;
        this.c = c;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(H * 2^H)
- **Space Complexity:** O(H * 2^H)

<!-- problem:end -->
