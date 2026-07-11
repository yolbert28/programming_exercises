# 3. Longest Substring Without Repeating Characters (LeetCode - Medium)

Given a string s, find the length of the **longest** substring without duplicate characters.

#### Example 1:
- **Input:** `s = "abcabcbb"`
- **Output:** `3`
- **Explanation:** The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

#### Example 2:
- **Input:** `s = "bbbbb"`
- **Output:** `1`

#### Example 3:
- **Input:** `s = "pwwkew"`
- **Output:** `3`

**Constraints:**

- `0 <= s.length <= 5 * 10**4`
- s consists of English letters, digits, symbols and spaces.
 
---

## 🚀 My Solution: Optimized Sliding Window with HashMap

### Logic Explanation
The optimal way to solve this problem is by using an optimized **Sliding Window** technique combined with a `HashMap`. Instead of removing characters one by one from our set when a duplicate is found, we use a map to store the index of each character, allowing our window to "jump" instantly and save time.

The process works as follows:
1. We initialize a `HashMap` called `letters` to store each character as the key and its **latest index** in the string as the value.
2. We use two pointers to define our current valid window: `left` (the start of the substring) and `right` (the current character we are adding).
3. We traverse the string with the `right` pointer. At each iteration, we check two things:
   - Is the current character already in the `HashMap`?
   - Is the previously saved index of this character greater than or equal to our `left` pointer? (This ensures the duplicate is actually *inside* our current valid window, not outside of it).
4. If a duplicate is found inside the window, we instantly move the `left` pointer to jump right after the previous occurrence (`letters.get(character) + 1`). This avoids a costly inner `while` loop.
5. We then calculate the current valid window size (`right - left + 1`) and update `maxCounter` if the current size is the largest we've seen so far.
6. Finally, we put the current character into the `HashMap` along with its new index (`right`).

This approach guarantees that we iterate through the string exactly once without nested loops shrinking the window.
- **Time Complexity:** **O(n)**, where `n` is the length of the string, since both pointers only move forward.
- **Space Complexity:** **O(min(m, n))**, where `m` is the size of the character set (e.g., 128 or 256 for ASCII) and `n` is the string length. The `HashMap` will at most store the unique characters of the string.
