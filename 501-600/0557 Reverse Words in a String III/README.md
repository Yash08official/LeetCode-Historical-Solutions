---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0557 Reverse Words in a String III/README.md
tags:
  - Two Pointers
  - String
---

<!-- problem:start -->

# [557. Reverse Words in a String III](https://leetcode.com/problems/reverse-words-in-a-string-iii)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/reverse-words-in-a-string-iii)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./557reverse-words-in-a-string-iii.java)

## Description

<!-- description:start -->

Given a string `s`, reverse the order of characters in each word within a sentence while still preserving whitespace and initial word order.

 
Example 1:


Input: s = "Let's take LeetCode contest"
Output: "s'teL ekat edoCteeL tsetnoc"


Example 2:


Input: s = "Mr Ding"
Output: "rM gniD"


 
Constraints:


	- `1 <= s.length <= 5 * 10^4`
	- `s` contains printable ASCII characters.
	- `s` does not contain any leading or trailing spaces.
	- There is at least one word in `s`.
	- All the words in `s` are separated by a single space.

<!-- description:end -->

## Solutions

### Java

``` java
class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        for (int i = 0; i < words.length; ++i) {
            words[i] = new StringBuilder(words[i]).reverse().toString();
        }
        return String.join(" ", words);
    }
}
```

**Complexity Analysis:**

- **Time Complexity:** O(N)
- **Space Complexity:** O(N)

<!-- problem:end -->
