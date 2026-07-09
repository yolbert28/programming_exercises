# 1. Two Sum (LeetCode - Easy)

Given an array of integers `nums` and an integer `target`, return indices of the two numbers such that they add up to `target`.

You may assume that each input would have **exactly one solution**, and you may not use the same element twice.

You can return the answer in any order.

#### Example 1:
- **Input:** `nums = [2,7,11,15]`, `target = 9`
- **Output:** `[0,1]`
- **OutpuExplanation:** Porque `nums[0] + nums[1] == 9`, we return `[0, 1]`.

#### Example 2:
- **Input:** `nums = [3,2,4]`, `target = 6`
- **Output:** `[1,2]`

#### Example 3:
- **Input:** `nums = [3,3]`, `target = 6`
- **Output:** `[0,1]`

**Constraints:**

- `2 <= nums.length <= 104`
- `109 <= nums[i] <= 109`
- `109 <= target <= 109`
- **Only one valid answer exists.**
 

**Follow-up:** Can you come up with an algorithm that is less than `O(n2)` time complexity?

---

## 🚀 My Solution: One-pass Hash Table

### Logic Explanation
A brute-force approach would require comparing each number against all others using two nested loops, resulting in a time complexity of **O(n²)**. To optimize this for a real-world backend environment, I applied a **Space-Time Tradeoff** pattern.

I used a Go `map` (Hash Map) to keep track of the numbers I have already iterated through. For each number:
1. I calculate the difference (or complement) needed to reach the `target` (`rest := target - num`).
2. I check the map to see if I have already encountered that difference.
    - If it exists, I return the stored index of that number along with the current index.
    - If it doesn't exist, I store the current number in the map, using the number as the key and its original index as the value for future lookups.

This approach allows solving the problem by traversing the array **only once**.
