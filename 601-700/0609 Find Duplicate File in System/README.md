---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0609 Find Duplicate File in System/README.md
tags:
  - Array
  - Hash Table
  - String
---

<!-- problem:start -->

# [609. Find Duplicate File in System](https://leetcode.com/problems/find-duplicate-file-in-system)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/find-duplicate-file-in-system)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./609find-duplicate-file-in-system.java)

## Description

<!-- description:start -->

Given a list `paths` of directory info, including the directory path, and all the files with contents in this directory, return all the duplicate files in the file system in terms of their paths. You may return the answer in any order.

A group of duplicate files consists of at least two files that have the same content.

A single directory info string in the input list has the following format:


	- `"root/d1/d2/.../dm f1.txt(f1_content) f2.txt(f2_content) ... fn.txt(fn_content)"`


It means there are `n` files `(f1.txt, f2.txt ... fn.txt)` with content `(f1_content, f2_content ... fn_content)` respectively in the directory "`root/d1/d2/.../dm"`. Note that `n >= 1` and `m >= 0`. If `m = 0`, it means the directory is just the root directory.

The output is a list of groups of duplicate file paths. For each group, it contains all the file paths of the files that have the same content. A file path is a string that has the following format:


	- `"directory_path/file_name.txt"`


 
Example 1:
Input: paths = ["root/a 1.txt(abcd) 2.txt(efgh)","root/c 3.txt(abcd)","root/c/d 4.txt(efgh)","root 4.txt(efgh)"]
Output: [["root/a/2.txt","root/c/d/4.txt","root/4.txt"],["root/a/1.txt","root/c/3.txt"]]
Example 2:
Input: paths = ["root/a 1.txt(abcd) 2.txt(efgh)","root/c 3.txt(abcd)","root/c/d 4.txt(efgh)"]
Output: [["root/a/2.txt","root/c/d/4.txt"],["root/a/1.txt","root/c/3.txt"]]

 
Constraints:


	- `1 <= paths.length <= 2 * 10^4`
	- `1 <= paths[i].length <= 3000`
	- `1 <= sum(paths[i].length) <= 5 * 10^5`
	- `paths[i]` consist of English letters, digits, `'/'`, `'.'`, `'('`, `')'`, and `' '`.
	- You may assume no files or directories share the same name in the same directory.
	- You may assume each given directory info represents a unique directory. A single blank space separates the directory path and file info.


 
Follow up:


	- Imagine you are given a real file system, how will you search files? DFS or BFS?
	- If the file content is very large (GB level), how will you modify your solution?
	- If you can only read the file by 1kb each time, how will you modify your solution?
	- What is the time complexity of your modified solution? What is the most time-consuming part and memory-consuming part of it? How to optimize?
	- How to make sure the duplicated files you find are not false positive?

<!-- description:end -->

## Solutions

### Java

```java
class Solution {
    public List<List<String>> findDuplicate(String[] paths) {
        Map<String, List<String>> d = new HashMap<>();
        for (String p : paths) {
            String[] ps = p.split(" ");
            for (int i = 1; i < ps.length; ++i) {
                int j = ps[i].indexOf('(');
                String content = ps[i].substring(j + 1, ps[i].length() - 1);
                String name = ps[0] + '/' + ps[i].substring(0, j);
                d.computeIfAbsent(content, k -> new ArrayList<>()).add(name);
            }
        }
        List<List<String>> ans = new ArrayList<>();
        for (var e : d.values()) {
            if (e.size() > 1) {
                ans.add(e);
            }
        }
        return ans;
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N * L) where N is total files and L is avg path/content length
- **Space Complexity:** O(N * L)

<!-- problem:end -->
