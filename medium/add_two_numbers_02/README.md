# 2. Add Two Numbers (LeetCode - Medium)

You are given two **non-empty** linked lists representing two non-negative integers. The digits are stored in **reverse order**, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

#### Example 1:
- **Input:** `l1 = [2,4,3]`, `l2 = [5,6,4]`
- **Output:** `[7,0,8]`
- **Explanation:** `342 + 465 = 807`.

#### Example 2:
- **Input:** `l1 = [0]`, `l2 = [0]`
- **Output:** `[0]`

#### Example 3:
- **Input:** `l1 = [9,9,9,9,9,9,9]`, `l2 = [9,9,9,9]`
- **Output:** `[8,9,9,9,0,0,0,1]`

**Constraints:**

- The number of nodes in each linked list is in the range `[1, 100]`
- `0 <= Node.val <= 9`
- It is guaranteed that the list represents a number that does not have leading zeros.
 
---

## 🚀 My Solution: Elementary Math Simulation

### Logic Explanation
Converting the linked lists into standard integers is not a viable approach because numbers with up to 100 digits will cause an integer overflow. Instead, the optimal solution simulates column-by-column addition, just like elementary math, taking advantage of the fact that the digits are already in reverse order.

The process works as follows:
1. A `dummyHead` node is created to simplify building the result list, alongside a `carry` variable initialized to `0`.
2. We traverse both linked lists simultaneously in a single pass. If one list is shorter, we treat its missing nodes as `0`.
3. At each step, we calculate the total sum of the current nodes' values plus the `carry` from the previous step.
4. The unit digit of this total sum (`sum % 10`) becomes the value of the new node, and the tens digit (`sum / 10`) becomes the new `carry` for the next iteration.
5. We keep traversing and creating nodes until both lists are completely exhausted and the carry is zero.

This approach guarantees that we only traverse the lists exactly once, resulting in an optimal time and space complexity of **O(max(m, n))**, where `m` and `n` are the lengths of the given lists.
