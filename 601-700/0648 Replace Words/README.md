---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0648 Replace Words/README.md
tags:
  - Array
  - Hash Table
  - String
  - Trie
---

<!-- problem:start -->

# [648. Replace Words](https://leetcode.com/problems/replace-words)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/replace-words)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./648replace-words.java)

## Description

<!-- description:start -->

In English, we have a concept called root, which can be followed by some other word to form another longer word - let's call this word derivative. For example, when the root `"help"` is followed by the word `"ful"`, we can form a derivative `"helpful"`.

Given a `dictionary` consisting of many roots and a `sentence` consisting of words separated by spaces, replace all the derivatives in the sentence with the root forming it. If a derivative can be replaced by more than one root, replace it with the root that has the shortest length.

Return the `sentence` after the replacement.

 
Example 1:


Input: dictionary = ["cat","bat","rat"], sentence = "the cattle was rattled by the battery"
Output: "the cat was rat by the bat"


Example 2:


Input: dictionary = ["a","b","c"], sentence = "aadsfasf absbs bbab cadsfafs"
Output: "a a b c"


 
Constraints:


	- `1 <= dictionary.length <= 1000`
	- `1 <= dictionary[i].length <= 100`
	- `dictionary[i]` consists of only lower-case letters.
	- `1 <= sentence.length <= 10^6`
	- `sentence` consists of only lower-case letters and spaces.
	- The number of words in `sentence` is in the range `[1, 1000]`
	- The length of each word in `sentence` is in the range `[1, 1000]`
	- Every two consecutive words in `sentence` will be separated by exactly one space.
	- `sentence` does not have leading or trailing spaces.

<!-- description:end -->

## Solutions

### Java

```java
class Trie {
    Trie[] children = new Trie[26];
    boolean isEnd = false;

    void insert(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    String search(String w) {
        Trie node = this;
        for (int i = 0; i < w.length(); i++) {
            int idx = w.charAt(i) - 'a';
            if (node.children[idx] == null) {
                return w;
            }
            node = node.children[idx];
            if (node.isEnd) {
                return w.substring(0, i + 1);
            }
        }
        return w;
    }
}

class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        Trie trie = new Trie();
        for (String w : dictionary) {
            trie.insert(w);
        }

        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            words[i] = trie.search(words[i]);
        }
        return String.join(" ", words);
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(D * L_d + S * L_s)
- **Space Complexity:** O(D * L_d) Trie

<!-- problem:end -->
