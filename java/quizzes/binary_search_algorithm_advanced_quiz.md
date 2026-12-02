# 🔍 Binary Search Algorithm (Theory + Code) — Advanced Quiz

> **Source Video:** [Binary Search Algorithm - Theory + Code](https://www.youtube.com/watch?v=f6UU7V3szVw)  
> **Track:** DSA in Java (Big-Tech Interview Prep)  
> **Format:** Click any **Hint** or **Reveal Answer** dropdown to check your thinking.

## 📊 Progress Tracker
- [ ] Section 1: Sorted Prerequisites, Core Mechanics & Pointer Updates
- [ ] Section 2: Best-Case, Worst-Case & Mathematical $\log_2 N$ Proof
- [ ] Section 3: Java Implementation, Integer Overflow & Debugging Traps
- [ ] Section 4: Descending & Order-Agnostic Binary Search
- [ ] Section 5: Big-Tech Interview Follow-Ups & Pattern Recognition

---

## Section 1: Sorted Prerequisites, Core Mechanics & Pointer Updates

### Q1. `[Concept / Prerequisite]` `[Timestamp: 00:03:52]`
Which of the following arrays is a **valid** input for Binary Search (including Order-Agnostic Binary Search) without any preprocessing?

- **A)** `[2, 4, 9, 14, 12, 18, 25]`
- **B)** `[75, 42, 19, 19, 6, -3, -18]`
- **C)** `[-18, -12, 0, 5, 14, 9, 22]`
- **D)** `[10, 20, 30, 5, 15, 25]`

<details>
<summary>💡 Hint</summary>

Binary Search requires a **monotonic sorted** array—either non-decreasing (ascending) or non-increasing (descending). Negative numbers and duplicate values are completely valid.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:** `[75, 42, 19, 19, 6, -3, -18]` is monotonically sorted in descending order (largest to smallest), and duplicates (`19, 19`) plus negative values (`-3, -18`) are valid.
- **Why others fail:**
  - **A & C:** Both violate monotonic order (`14 > 12` in A; `14 > 9` in C).
  - **D:** It is a rotated/concatenated pair of sorted subarrays, not a single globally sorted array; standard Binary Search fails here without modified pivot logic.
</details>

---

### Q2. `[Memory & Mechanics]` `[Timestamp: 00:14:04]`
When iterative Binary Search eliminates half of the array after checking `arr[mid]`, what actually happens to the array in memory?

- **A)** A new array of length $N / 2$ is allocated on the heap and populated with the surviving half.
- **B)** The discarded half is shifted out in-place so the active search space always starts at index `0`.
- **C)** No new array is created; the algorithm simply updates the `start` or `end` index pointer to narrow the active window.
- **D)** The JVM Garbage Collector immediately reclaims the discarded indices of the array.

<details>
<summary>💡 Hint</summary>

Think about why iterative Binary Search achieves $O(1)$ auxiliary space complexity.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **C**

- **Why C is right:** Binary Search never slices or copies the array in memory. It keeps the original array untouched and moves either `start = mid + 1` or `end = mid - 1`, using only $O(1)$ auxiliary space.
- **Why others fail:**
  - **A & B:** Copying or shifting elements would cost $O(N)$ time, completely defeating the $O(\log N)$ advantage.
  - **D:** Java arrays occupy a fixed contiguous block on the heap; individual index ranges cannot be garbage-collected independently.
</details>

---

### Q3. `[Dry-Run Trace]` `[Timestamp: 00:18:16]`
Consider the ascending sorted array `arr = [2, 4, 6, 9, 11, 12, 14, 20, 36, 48]` with `target = 12`. Starting with `start = 0` and `end = 9`, what are the values of `(start, end)` immediately after the **second** midpoint comparison?

- **A)** `(5, 9)`
- **B)** `(5, 6)`
- **C)** `(6, 9)`
- **D)** `(0, 4)`

<details>
<summary>💡 Hint</summary>

Trace two iterations carefully: Iteration 1 computes `mid = 4` (`arr[4] = 11`). Update `start`, then compute the new `mid` for Iteration 2 and compare `12` with `arr[mid]`.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:**
  1. **Iteration 1:** `start = 0, end = 9` $\implies$ `mid = 4` (`arr[4] = 11`). Since `12 > 11`, update `start = mid + 1 = 5`, giving `(5, 9)`.
  2. **Iteration 2:** `start = 5, end = 9` $\implies$ `mid = 7` (`arr[7] = 20`). Since `12 < 20`, update `end = mid - 1 = 6`, giving `(5, 6)`.
- **Why others fail:**
  - **A:** That is the window after the *first* comparison, not the second.
  - **C & D:** Move the wrong boundary pointer or search the wrong half.
</details>

---

### Q4. `[Termination Invariant]` `[Timestamp: 00:19:01]`
When searching for a target that does **not** exist in the array, what exact pointer state causes `while (start <= end)` to terminate and return `-1`?

- **A)** `start == end`
- **B)** `mid == start`
- **C)** `start > end`
- **D)** `end == 0`

<details>
<summary>💡 Hint</summary>

When only $1$ candidate element remains (`start == end`), the loop must still inspect it. What happens to the pointers if that final element does not match `target`?
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **C**

- **Why C is right:** When `start == end`, `mid` equals both `start` and `end`. If `arr[mid] != target`, either `start = mid + 1` (making `start = end + 1`) or `end = mid - 1` (making `end = start - 1`). In either case, `start > end`, signaling that the search space is empty.
- **Why others fail:**
  - **A & B:** Both occur while a valid unchecked element still exists in the search window.
  - **D:** If `start == 0` and `end == 0`, index `0` still has to be checked.
</details>

---

## Section 2: Best-Case, Worst-Case & Mathematical $\log_2 N$ Proof

### Q5. `[Complexity Analysis]` `[Timestamp: 00:19:31]`
Suppose you run Binary Search on an array of $10$ elements and then on an array of $100{,}000{,}000$ elements. In the **best case**, how does the number of comparisons change as $N$ grows?

- **A)** It grows logarithmically from $\approx 3$ to $\approx 27$.
- **B)** It stays constant at $1$ comparison ($O(1)$), independent of $N$.
- **C)** It halves from $N$ to $N / 2$.
- **D)** It depends on whether the target sits at index `0` or index `N - 1`.

<details>
<summary>💡 Hint</summary>

Consider the scenario where `target` happens to be located at the very first `mid` index checked.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:** In the best case, `arr[mid] == target` on the very first comparison. Whether $N = 10$ or $N = 10^8$, only $1$ comparison is performed, giving a constant best-case time complexity of $O(1)$.
- **Why others fail:**
  - **A:** Describes the *worst-case* complexity $O(\log_2 N)$.
  - **C:** Confuses halving the search space with the number of comparisons.
  - **D:** Index `0` is Linear Search's best case; in Binary Search, both endpoints are worst-case positions.
</details>

---

### Q6. `[Mathematical Proof]` `[Timestamp: 00:25:30]`
In the worst-case derivation, the active search space starts at $N / 2^0$ at level $0$, shrinks to $N / 2^1$ at level $1$, $N / 2^2$ at level $2$, and reaches size $1$ at the final level $k$. Which algebraic derivation correctly solves for $k$?

- **A)** $\frac{N}{2^k} = 1 \implies N = 2^k \implies \log N = k \log 2 \implies k = \frac{\log N}{\log 2} = \log_2 N$
- **B)** $\frac{N}{2k} = 1 \implies N = 2k \implies k = \frac{N}{2}$
- **C)** $N \cdot 2^k = 1 \implies k = -\log_2 N$
- **D)** $\frac{N}{k^2} = 1 \implies N = k^2 \implies k = \sqrt{N}$

<details>
<summary>💡 Hint</summary>

At level $k$, the original size $N$ has been divided by $2$ a total of $k$ times. Apply the logarithm power rule $\log(a^b) = b \log a$.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **A**

- **Why A is right:** Setting the final level size $\frac{N}{2^k} = 1$ yields $N = 2^k$. Taking $\log$ on both sides gives $\log N = k \log 2$, so $k = \frac{\log N}{\log 2} = \log_2 N$.
- **Why others fail:**
  - **B & D:** Incorrectly model repeated halving as $2k$ or $k^2$ instead of $2^k$.
  - **C:** Multiplies by $2^k$ instead of dividing by $2^k$.
</details>

---

### Q7. `[Concrete Scale]` `[Timestamp: 00:27:33]`
You need to search a sorted array of $1{,}000{,}000$ elements in the worst case. How does Binary Search compare against Linear Search?

- **A)** Linear Search: $500{,}000$ comparisons; Binary Search: $1{,}000$ comparisons
- **B)** Linear Search: $1{,}000{,}000$ comparisons; Binary Search: $\approx 20$ comparisons
- **C)** Linear Search: $1{,}000{,}000$ comparisons; Binary Search: $\approx 6$ comparisons
- **D)** Linear Search: $1{,}000{,}000$ comparisons; Binary Search: $\approx 100$ comparisons

<details>
<summary>💡 Hint</summary>

Recall that $2^{10} = 1{,}024 \approx 10^3$, which means $2^{20} = 1{,}048{,}576 \approx 10^6$.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:** Linear Search requires up to $1{,}000{,}000$ comparisons in the worst case, while Binary Search requires $\lceil \log_2(1{,}000{,}000) \rceil = 20$ comparisons ($\log_2(10^6) \approx 19.93$).
- **Why others fail:**
  - **A:** Confuses $\log_2 N$ with $\sqrt{N}$ and uses average case for Linear Search.
  - **C:** Uses base-$10$ logarithm ($\log_{10}(10^6) = 6$) instead of base-$2$.
  - **D:** Overestimates $\log_2(10^6)$ by $5\times$.
</details>

---

## Section 3: Java Implementation, Integer Overflow & Debugging Traps

### Q8. `[Integer Overflow Bug]` `[Timestamp: 00:32:35]`
In Java, why can `int mid = (start + end) / 2;` fail on very large arrays, and why is `int mid = start + (end - start) / 2;` mathematically equivalent yet safe?

- **A)** `start + end` can exceed `Integer.MAX_VALUE` ($2^{31} - 1$) and overflow to a negative number; `start + (end - start) / 2` simplifies algebraically to $\frac{2\text{start} + \text{end} - \text{start}}{2} = \frac{\text{start} + \text{end}}{2}$ without ever computing `start + end`.
- **B)** `(start + end) / 2` throws an `ArithmeticException` when `start == 0`; the safe formula avoids division.
- **C)** `(start + end) / 2` rounds up instead of down, causing an `ArrayIndexOutOfBoundsException`.
- **D)** Java's compiler rejects `(start + end) / 2` inside `while` loops for type-safety reasons.

<details>
<summary>💡 Hint</summary>

Check what happens to a 32-bit signed Java `int` (max value $2{,}147{,}483{,}647$) when both `start` and `end` are greater than $1.08 \times 10^9$.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **A**

- **Why A is right:** When `start` and `end` are both large positive integers, `start + end` can exceed `Integer.MAX_VALUE` and wrap around to a negative value, causing `arr[mid]` to throw `ArrayIndexOutOfBoundsException`. Computing `end - start` first keeps all intermediate values safely within `[0, end]`, while algebraically giving:
  $$s + \frac{e - s}{2} = \frac{2s + e - s}{2} = \frac{s + e}{2}$$
- **Why others fail:**
  - **B, C, & D:** All factually incorrect; both expressions divide by `2` and truncate toward zero.
</details>

---

### Q9. `[Spot-the-Flaw]` `[Timestamp: 00:30:34]`
Identify the exact bug in the following Java Binary Search implementation:

```java
static int binarySearch(int[] arr, int target) {
    int start = 0;
    int end = arr.length; // Line 3
    while (start <= end) {
        int mid = start + (end - start) / 2;
        if (target < arr[mid]) {
            end = mid - 1;
        } else if (target > arr[mid]) {
            start = mid + 1;
        } else {
            return mid;
        }
    }
    return -1;
}
```

- **A)** `start` should be initialized to `1` instead of `0`.
- **B)** Line 3 initializes `end = arr.length` instead of `arr.length - 1`, which can throw an `ArrayIndexOutOfBoundsException` when `target` is greater than all elements in `arr`.
- **C)** The `else` branch must explicitly check `else if (target == arr[mid])` or it will never return `-1`.
- **D)** Negative numbers in `arr` break the `target < arr[mid]` comparison.

<details>
<summary>💡 Hint</summary>

Dry-run `arr = [2, 4, 6]` with `target = 99`. What value does `mid` reach on the final iteration?
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:** Valid array indices run from `0` to `arr.length - 1`. With `end = arr.length` and `while (start <= end)`, a target larger than every element drives `start` up to `arr.length`, making `mid = arr.length` and crashing on `arr[mid]`.
- **Why others fail:**
  - **A:** Java arrays are 0-indexed.
  - **C:** By trichotomy, if `target` is neither `< arr[mid]` nor `> arr[mid]`, it must equal `arr[mid]`.
  - **D:** Standard relational operators `<` and `>` work identically on negative integers in sorted arrays.
</details>

---

### Q10. `[Code Flow]` `[Timestamp: 00:35:57]`
In the standard Binary Search method, why is `return -1;` placed directly after the `while (start <= end)` loop with no extra `if` condition?

- **A)** Because Java requires every `int` method to end with `return -1;` even if a previous branch already returned.
- **B)** Because executing `return mid;` inside the loop exits the entire method immediately; reaching the line after the loop guarantees `start > end` and that `target` was never found.
- **C)** Because `-1` is automatically converted to `false` by the JVM.
- **D)** Because `return mid;` only breaks out of the `if-else` block, not the method.

<details>
<summary>💡 Hint</summary>

Think about what a `return` statement does to the current stack frame.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:** If `target` is found, `return mid;` immediately pops the stack frame and returns the index to the caller. Execution can only fall through past the `while` loop if the loop terminated without ever finding `target`, making `return -1;` unconditionally valid.
- **Why others fail:**
  - **A:** Java only requires a return statement on all reachable paths, not specifically `-1`.
  - **C & D:** `return` exits the entire method and returns the literal `int` value `-1`.
</details>

---

## Section 4: Descending & Order-Agnostic Binary Search

### Q11. `[Descending Order Logic]` `[Timestamp: 00:43:55]`
You are searching for `target = 75` in the descending array `arr = [90, 75, 18, 12, 6, 4, 3, 1]`. On iteration 1, `mid = 3` (`arr[3] = 12`). Since `target > arr[mid]`, how must the pointers update?

- **A)** `start = mid + 1` (search right half)
- **B)** `end = mid - 1` (search left half)
- **C)** `start = mid - 1` (shift `start` left)
- **D)** `end = mid + 1` (expand `end` right)

<details>
<summary>💡 Hint</summary>

In a descending array, all values **greater** than `arr[mid]` lie to its **left**.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:** Because the array is sorted from largest to smallest, elements greater than `12` (`90, 75, 18`) are strictly to the left of index `3`. Therefore, `start` stays `0` and `end` updates to `mid - 1 = 2`.
- **Why others fail:**
  - **A:** That is ascending-order logic; the right half contains elements `< 12` (`6, 4, 3, 1`).
  - **C & D:** Break the shrinking window invariant and can cause infinite loops or out-of-bounds accesses.
</details>

---

### Q12. `[Edge-Case Trap]` `[Timestamp: 00:47:12]`
Why is checking `arr[0] < arr[1]` a **flawed** way to detect whether a sorted array is ascending or descending in Order-Agnostic Binary Search?

- **A)** Because `arr[0] < arr[1]` runs in $O(N)$ time.
- **B)** Because if the array starts with duplicates such as `[3, 3, 3, 10, 25]`, `arr[0] < arr[1]` evaluates to `false` and misclassifies an ascending array as descending—and it also crashes on a 1-element array—whereas comparing `arr[start] < arr[end]` handles both safely.
- **C)** Because Java forbids comparing two adjacent elements of the same array.
- **D)** Because `arr[0]` is always smaller than `arr[1]` in both ascending and descending arrays.

<details>
<summary>💡 Hint</summary>

Think about two edge cases: leading duplicates like `[3, 3, 3, 10, 25]` and a single-element array like `[7]`.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:** Leading duplicates (`arr[0] == arr[1]`) hide the sort direction, and a 1-element array (`arr.length == 1`) throws `ArrayIndexOutOfBoundsException` on `arr[1]`. Comparing `arr[start] < arr[end]` avoids both bugs: the only time `arr[start] == arr[end]` in a sorted array is when *every* element is identical, in which case `arr[mid] == target` succeeds on iteration 1 if the target exists (and returns `-1` otherwise).
- **Why others fail:**
  - **A, C, & D:** All factually false.
</details>

---

### Q13. `[Clean Code Refactor]` `[Timestamp: 00:50:47]`
Which single line cleanly replaces the following verbose block in Order-Agnostic Binary Search?

```java
boolean isAsc;
if (arr[start] < arr[end]) {
    isAsc = true;
} else {
    isAsc = false;
}
```

- **A)** `boolean isAsc = arr[start] <= arr[end];`
- **B)** `boolean isAsc = arr[start] < arr[end];`
- **C)** `boolean isAsc = arr[start] > arr[end];`
- **D)** `boolean isAsc = (start < end);`

<details>
<summary>💡 Hint</summary>

In Java, a relational expression already evaluates directly to a `boolean` value.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **B**

- **Why B is right:** `arr[start] < arr[end]` evaluates to `true` when ascending and `false` otherwise, preserving the exact semantics of the `if-else` block in a single clean line.
- **Why others fail:**
  - **A:** Evaluates to `true` instead of `false` when `arr[start] == arr[end]` (not strictly identical to the original snippet).
  - **C:** Tests for descending order instead of ascending.
  - **D:** Compares array *indices* rather than array *values*.
</details>

---

### Q14. `[Control Flow Optimization]` `[Timestamp: 00:51:47]`
In Order-Agnostic Binary Search, why should `if (arr[mid] == target) return mid;` be placed **before** `if (isAsc) { ... } else { ... }`?

- **A)** Because `arr[mid] == target` is identical for both ascending and descending arrays, avoiding duplicate code in both branches.
- **B)** Because evaluating `isAsc` modifies the value of `mid`.
- **C)** Because Java forbids `return` statements inside nested `if-else` blocks.
- **D)** Because placing it inside `if (isAsc)` degrades worst-case time complexity to $O(N)$.

<details>
<summary>💡 Hint</summary>

Apply the DRY (Don't Repeat Yourself) principle: which of the three comparison outcomes (`<`, `>`, `==`) is independent of sort direction?
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **A**

- **Why A is right:** Regardless of whether the array is sorted ascending or descending, finding `arr[mid] == target` immediately returns `mid`. Checking it once before `if (isAsc)` keeps the code concise and eliminates duplication.
- **Why others fail:**
  - **B, C, & D:** All factually incorrect.
</details>

---

### Q15. `[Complexity Check]` `[Timestamp: 00:54:26]`
Does Order-Agnostic Binary Search have a worse asymptotic time complexity than standard ascending Binary Search?

- **A)** Yes—it becomes $O(2 \log N)$ because there are two `if-else` branches.
- **B)** Yes—it becomes $O(N + \log N)$ because it must scan the array first to detect the sort order.
- **C)** No—it remains $O(\log N)$ in the worst case and $O(1)$ in the best case, because order detection is a single $O(1)$ comparison and only one branch runs per iteration.
- **D)** No—it improves to $O(\log \log N)$.

<details>
<summary>💡 Hint</summary>

Can both the `if (isAsc)` block and the `else` block execute during the same loop iteration?
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Correct Answer:** **C**

- **Why C is right:** Checking `arr[start] < arr[end]` takes $O(1)$ time once before the loop begins. Inside the loop, only one of the two branches runs on any iteration, so the total comparisons and time complexity stay $O(\log N)$ worst-case and $O(1)$ best-case.
- **Why others fail:**
  - **A:** Both branches never run in the same iteration, and Big-O drops constant multipliers regardless.
  - **B:** No linear scan is needed to determine sort direction.
  - **D:** $O(\log \log N)$ applies to Interpolation Search on uniformly distributed data, not Binary Search.
</details>

---

## Section 5: Big-Tech Interview Follow-Ups & Pattern Recognition

### Q16. `[Interview Follow-Up / Pattern Recognition]` `[Timestamp: 00:56:32]`
**Open-Ended Prompt:** In big-tech interviews, you are rarely asked to implement plain Binary Search in isolation. Based on the video's key rule of thumb (*"whenever you see a sorted array or monotonic search space, try Binary Search"*), list **at least 4 classic interview problem patterns** previewed at the end of the lecture that build directly on this template.

<details>
<summary>💡 Hint</summary>

Think about boundary queries (ceiling/floor), duplicate ranges, unbounded arrays, arrays that rise then fall, and rotated arrays.
</details>

<details>
<summary>✅ Reveal Answer & Explanation</summary>

**Model Big-Tech Interview Answer:**
All of the following classic LeetCode / FAANG patterns extend this Binary Search template:
1. **Ceiling & Floor of a Number:** Finding the smallest element $\ge \text{target}$ (ceiling) or largest element $\le \text{target}$ (floor) by inspecting where `start` and `end` cross upon loop termination.
2. **First & Last Position (Duplicate Ranges):** Running Binary Search twice (biasing left, then biasing right) to locate the full index range of a target in a sorted array with duplicates.
3. **Search in an Infinite Sorted Array:** Doubling the `[start, end]` window size exponentially until `target <= arr[end]`, then running standard Binary Search inside that bounded window.
4. **Peak Index in a Mountain / Bitonic Array:** Using Binary Search on an array that strictly increases then strictly decreases—and combining it with **Order-Agnostic Binary Search** to search the ascending left half and descending right half.
5. **Search in a Rotated Sorted Array & Rotation Count:** Finding the pivot index where the sorted order breaks, then applying Binary Search to the appropriate sorted subarray.
</details>