---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0590 N-ary Tree Postorder Traversal/README.md
tags:
  - Stack
  - Tree
  - Depth-First Search
---

<!-- problem:start -->

# [590. N-ary Tree Postorder Traversal](https://leetcode.com/problems/n-ary-tree-postorder-traversal)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/n-ary-tree-postorder-traversal)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./590n-ary-tree-postorder-traversal.java)

## Description

<!-- description:start -->

Given the `root` of an n-ary tree, return the postorder traversal of its nodes' values.

Nary-Tree input serialization is represented in their level order traversal. Each group of children is separated by the null value (See examples)

 
Example 1:


Input: root = [1,null,3,2,4,null,5,6]
Output: [5,6,3,2,4,1]


Example 2:


Input: root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
Output: [2,6,14,11,7,3,12,8,4,13,9,10,5,1]


 
Constraints:


	- The number of nodes in the tree is in the range `[0, 10^4]`.
	- `0 <= Node.val <= 10^4`
	- The height of the n-ary tree is less than or equal to `1000`.


 
Follow up: Recursive solution is trivial, could you do it iteratively?

<!-- description:end -->

## Solutions

### Java

``` java
/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public List<Integer> postorder(Node root) {
        LinkedList<Integer> ans = new LinkedList<>();
        if (root == null) {
            return ans;
        }
        Deque<Node> stk = new ArrayDeque<>();
        stk.offer(root);
        while (!stk.isEmpty()) {
            root = stk.pollLast();
            ans.addFirst(root.val);
            for (Node child : root.children) {
                stk.offer(child);
            }
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N)
- **Space Complexity:** O(N) for stack and result list

<!-- problem:end -->
