---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0606 Construct String from Binary Tree/README.md
tags:
  - String
  - Tree
  - Depth-First Search
  - Binary Tree
---

<!-- problem:start -->

# [606. Construct String from Binary Tree](https://leetcode.com/problems/construct-string-from-binary-tree)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/construct-string-from-binary-tree)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./606construct-string-from-binary-tree.java)

## Description

<!-- description:start -->

Given the `root` node of a binary tree, your task is to create a string representation of the tree following a specific set of formatting rules. The representation should be based on a preorder traversal of the binary tree and must adhere to the following guidelines:


	<li>
	Node Representation: Each node in the tree should be represented by its integer value.
	</li>
	<li>
	Parentheses for Children: If a node has at least one child (either left or right), its children should be represented inside parentheses. Specifically:

	<ul>
		- If a node has a left child, the value of the left child should be enclosed in parentheses immediately following the node's value.
		- If a node has a right child, the value of the right child should also be enclosed in parentheses. The parentheses for the right child should follow those of the left child.
	
	</li>
	<li>
	Omitting Empty Parentheses: Any empty parentheses pairs (i.e., `()`) should be omitted from the final string representation of the tree, with one specific exception: when a node has a right child but no left child. In such cases, you must include an empty pair of parentheses to indicate the absence of the left child. This ensures that the one-to-one mapping between the string representation and the original binary tree structure is maintained.

	In summary, empty parentheses pairs should be omitted when a node has only a left child or no children. However, when a node has a right child but no left child, an empty pair of parentheses must precede the representation of the right child to reflect the tree's structure accurately.
	</li>
</ul>

 
Example 1:


Input: root = [1,2,3,4]
Output: "1(2(4))(3)"
Explanation: Originally, it needs to be "1(2(4)())(3()())", but you need to omit all the empty parenthesis pairs. And it will be "1(2(4))(3)".


Example 2:


Input: root = [1,2,3,null,4]
Output: "1(2()(4))(3)"
Explanation: Almost the same as the first example, except the `()` after `2` is necessary to indicate the absence of a left child for `2` and the presence of a right child.


 
Constraints:


	- The number of nodes in the tree is in the range `[1, 10^4]`.
	- `-1000 <= Node.val <= 1000`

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
    private static class Frame {
        TreeNode node;
        int state;

        Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public String tree2str(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        Deque<Frame> stk = new ArrayDeque<>();
        stk.push(new Frame(root, 0));
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            TreeNode node = cur.node;
            if (cur.state == 0) {
                if (node == null) {
                    continue;
                }
                sb.append(node.val);
                if (node.left == null && node.right == null) {
                    continue;
                }
                sb.append('(');
                stk.push(new Frame(node, 1));
                if (node.left != null) {
                    stk.push(new Frame(node.left, 0));
                }
                continue;
            }
            if (cur.state == 1) {
                sb.append(')');
                if (node.right != null) {
                    sb.append('(');
                    stk.push(new Frame(node, 2));
                    stk.push(new Frame(node.right, 0));
                }
                continue;
            }
            sb.append(')');
        }
        return sb.toString();
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N)
- **Space Complexity:** O(H) explicit stack

<!-- problem:end -->
