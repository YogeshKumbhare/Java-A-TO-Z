# FINAL EXTRACTION RESULTS

Note: Due to directory permissions, I could not write directly to the target directory. However, I have extracted the full content for both topics below.

## 02-Pair-Sum-Unsorted.md

# Pair Sum - Unsorted

Given an array of integers, return the indexes of any two numbers that add up to a target. The order of the indexes in the result doesn't matter. If no pair is found, return an empty array.

### Example:
Input: `nums = [-1, 3, 4, 2]`, `target = 3`
Output: `[0, 2]`

**Explanation:** `nums[0] + nums[2] = -1 + 4 = 3`

### Constraints:
* The same index cannot be used twice in the result.

---

## Intuition

A brute force approach is to iterate through every possible pair in the array to see if their sum is equal to the target. This is the same as the brute force solution described in the Pair Sum - Sorted problem, which has a time complexity of $O(n^2)$, where $n$ is the length of the array. We could also sort the array and then perform the two-pointer algorithm used in Pair Sum - Sorted, which would take $O(n \log n)$ time due to sorting. Let’s see if we can find an even faster solution.

### Complement
We're asked to find a pair $(x, y)$ such that $x + y = \text{target}$. In this equation, there are two unknowns: $x$ and $y$. An important observation is that if we know one of these numbers, we can easily calculate what the other number should be.

For each number $x$ in `nums`, we need to find another number $y$ such that $x + y = \text{target}$, or in other words, $y = \text{target} - x$. We can call this number the **complement** of $x$.

Keep in mind, we need to return the indexes of the pair of numbers, not the pair itself. So, we’ll need a way to find a number's complement as well as its index.

One way we could do this is to loop through the array to find each number’s complement and corresponding index. But this takes $O(n^2)$ time since we’d need to do a linear traversal to search for each number’s complement. Instead, we’d like an efficient way to determine the index of any number in the array without needing to search the array. Is there a data structure that can help with this?

### Hash map
A hash map works great because we can store and look up values in $O(1)$ time. Each number and its index can be stored in the hash map as key-value pairs.

This allows us to retrieve the index of any number’s complement efficiently. Notice that duplicate numbers don’t need to be considered here since only one valid pair needs to be found.

The most intuitive way to incorporate a hash map is to:
1.  **In the first pass**, populate the hash map with each number and its corresponding index.
2.  **In the second pass**, scan through the array to check if each number's complement exists in the hash map. If it does, we can return the indexes of that number and its complement.

### Two-pass Approach (Java)

```java
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public ArrayList<Integer> pair_sum_unsorted_two_pass(ArrayList<Integer> nums, int target) {
        // First pass: Populate the hash map with each number and its index.
        HashMap<Integer, Integer> numMap = new HashMap<>();
        for (int i = 0; i < nums.size(); i++) {
            numMap.put(nums.get(i), i);
        }
        // Second pass: Check for each number's complement in the hash map.
        for (int i = 0; i < nums.size(); i++) {
            int complement = target - nums.get(i);
            if (numMap.containsKey(complement) && numMap.get(complement) != i) {
                ArrayList<Integer> result = new ArrayList<>();
                result.add(i);
                result.add(numMap.get(complement));
                return result;
            }
        }
        return new ArrayList<>();
    }
}
```

This algorithm requires two passes. Is it possible to do this in only one? A one-pass solution implies that we would need to populate the hash map while searching for complements. Is this possible? Consider the example below:

**Example Walkthrough (One-pass):**
*   **Start at index 0:** `num = -1`. Its complement would be `3 - (-1) = 4`. Does our hash map have `4` in it? No, it's empty at the moment. So, let's add `-1` and its index to the hash map: `{-1: 0}`.
*   **Next, index 1:** `num = 3`. Its complement `(0)` does not exist in the hash map. So, just add `3` and its index to the hash map: `{-1: 0, 3: 1}`.
*   **At index 2:** `num = 4`. We notice `4`'s complement `(-1)` exists in the hash map. This means we found a pair that sums to the target!
*   **Result:** Now, we can return the indexes of the two values. Fetch the index of `4` from the input array (`2`) and the index of its complement from the hash map (`0`). Return `[0, 2]`.

---

## Implementation (One-pass Java)

```java
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public ArrayList<Integer> pair_sum_unsorted(ArrayList<Integer> nums, int target) {
        HashMap<Integer, Integer> hashmap = new HashMap<>();
        for (int i = 0; i < nums.size(); i++) {
            int x = nums.get(i);
            if (hashmap.containsKey(target - x)) {
                ArrayList<Integer> result = new ArrayList<>();
                result.add(hashmap.get(target - x));
                result.add(i);
                return result;
            }
            hashmap.put(x, i);
        }
        return new ArrayList<>();
    }
}
```

---

## Complexity Analysis

*   **Time complexity:** The time complexity of `pair_sum_unsorted` is $O(n)$ because we iterate through each element in the `nums` array once and perform constant-time hash map operations during each iteration.
*   **Space complexity:** The space complexity is $O(n)$ since the hash map can grow up to $n$ in size.

---

## Interview Tip

**Tip: Iterate through solutions.**
Don’t always jump straight to the most optimal or clever solution, as this won't give the interviewer much insight into your problem-solving process. Consider multiple approaches, starting with the more straightforward ones, and gradually refine them. This way, you demonstrate your thought process and how you arrive at a more optimal solution.

---

## 04-Zero-Striping.md

# Zero Striping

For each zero in an $m \times n$ matrix, set its entire row and column to zero in place.

---

## Intuition - Hash Sets

A brute-force solution involves recording the positions of all 0s initially in the matrix and, for each of these 0s, iterating over their row and column to set them to zero. However, imagine an input array that's filled with many zeros. In the worst case, iterating over every row and column for each zero will take $O(m \cdot n(m + n))$, where $m \cdot n$ denotes the number of 0s, and $(m + n)$ represents the total number of cells in a row and column combined. This approach is quite inefficient, so let’s look for a better solution.

Imagine any cell in the matrix. After the matrix is transformed, this cell will either retain its original value, or become zero. Is there a way to tell if a cell is going to become zero?

The key observation is that **if a cell is in a row or column containing a zero, that cell will become zero.**

We could search a cell’s row and column to check if they contain a zero, meaning each search would take $O(m + n)$ time. But it would be more efficient if we had a way to check this in constant time, and this is where hash sets would be useful. If we create two hash sets – one to track all the rows containing a zero and another to track all the columns containing a zero – we can determine if a specific cell's row or column contains a zero in $O(1)$ time.

### Strategy:
1.  **In one pass** of the matrix, identify each cell containing a zero and add its row and column indexes to the `zero_rows` and `zero_cols` hash sets, respectively.
2.  **In a second pass**, set any cell to zero if its row index is in `zero_rows` or its column index is in `zero_cols`.

---

## Intuition - In-place Zero Tracking

The previous solution was time efficient mainly due to the use of hash sets. However, this came at the cost of extra space used to store the hash set values. Is there an alternate way to keep track of which rows and columns contain a zero?

A key observation is that if a row or column contains a zero, all the cells in that row or column will be eventually replaced by zero. Therefore, there's no need to preserve the values in these rows or columns.

A strategy we can try is to use the **first row and column** (row 0 and column 0) as **markers** to track which rows and columns contain zeros.

### How it works:
*   **For rows:** Use the first column (col 0) to mark the rows that contain a zero. If any cell in a row is zero, set the corresponding cell in the first column to zero.
*   **For columns:** Mark columns containing zeros using the first row (row 0).

To avoid confusion between markers and original zeros, we should first check if the first row or column *themselves* have zeros.

### In-place Strategy Steps:
1.  **Check flags:** Use a flag to indicate if the first row initially contains any zero. Do the same for the first column.
2.  **Set markers:** Traverse the submatrix (excluding first row/col). When a zero is found at `(r, c)`, set `matrix[0][c] = 0` and `matrix[r][0] = 0`.
3.  **Apply zeros (Submatrix):** Iterate through the submatrix. For each cell `(r, c)`, if `matrix[0][c] == 0` or `matrix[r][0] == 0`, set `matrix[r][c] = 0`.
4.  **Handle first row/col:** Use the flags from Step 1 to zero out the first row/col if needed.

---

## Implementation - In-place Zero Tracking (Java)

```java
import java.util.ArrayList;

class UserCode {
    public static void zeroStriping(ArrayList<ArrayList<Integer>> matrix) {
        if (matrix == null || matrix.size() == 0 || matrix.get(0).size() == 0) {
            return;
        }
        int m = matrix.size();
        int n = matrix.get(0).size();
        
        // Step 1: Check if the first row or column initially contains a zero.
        boolean firstRowHasZero = false;
        for (int c = 0; c < n; c++) {
            if (matrix.get(0).get(c) == 0) {
                firstRowHasZero = true;
                break;
            }
        }
        boolean firstColHasZero = false;
        for (int r = 0; r < m; r++) {
            if (matrix.get(r).get(0) == 0) {
                firstColHasZero = true;
                break;
            }
        }
        
        // Step 2 & 3: Use the first row and column as markers.
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                if (matrix.get(r).get(c) == 0) {
                    matrix.get(0).set(c, 0);
                    matrix.get(r).set(0, 0);
                }
            }
        }
        
        // Step 4: Update the submatrix using the markers.
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                if (matrix.get(0).get(c) == 0 || matrix.get(r).get(0) == 0) {
                    matrix.get(r).set(c, 0);
                }
            }
        }
        
        // Step 5: Finalize the first row and column.
        if (firstRowHasZero) {
            for (int c = 0; c < n; c++) {
                matrix.get(0).set(c, 0);
            }
        }
        if (firstColHasZero) {
            for (int r = 0; r < m; r++) {
                matrix.get(r).set(0, 0);
            }
        }
    }
}
```

---

## Complexity Analysis (In-place)

*   **Time complexity:** $O(m \cdot n)$. Checking the first row/col takes $O(m + n)$. The two passes over the matrix take $O(m \cdot n)$.
*   **Space complexity:** $O(1)$. We use the first row and column as markers, requiring no auxiliary data structures.

