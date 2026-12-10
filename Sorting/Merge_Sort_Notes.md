# Merge Sort --- DSA Notes

> **Topic:** Sorting · **Technique:** Divide and Conquer · **Order:**
> Ascending (unless specified)

------------------------------------------------------------------------

## 1. What is Merge Sort?

**Merge Sort** is a comparison-based sorting algorithm that follows the
**divide-and-conquer** strategy.

It repeatedly: 1. **Divides** the array into two smaller halves. 2.
**Sorts** each half recursively. 3. **Merges** the two sorted halves
into one sorted array.

The key idea: an array containing one element is already sorted. Merge
Sort uses this fact to build larger sorted sections.

## 2. How It Works

Consider this array:

``` text
[38, 12, 27, 43, 9, 31, 18, 25]
```

### Phase A --- Divide

Split the array into halves until every subarray contains exactly one
element.

``` text
                 [38, 12, 27, 43, 9, 31, 18, 25]
                    /                         \
          [38, 12, 27, 43]                 [9, 31, 18, 25]
             /          \                    /          \
         [38, 12]     [27, 43]            [9, 31]     [18, 25]
          /   \        /   \               /   \        /   \
        [38] [12]    [27] [43]           [9] [31]    [18] [25]
```

### Phase B --- Merge

Merge adjacent subarrays in sorted order.

``` text
Pass 1: [12, 38]   [27, 43]   [9, 31]   [18, 25]
Pass 2: [12, 27, 38, 43]      [9, 18, 25, 31]
Pass 3: [9, 12, 18, 25, 27, 31, 38, 43]
```

**Final sorted array:** `[9, 12, 18, 25, 27, 31, 38, 43]`

> **Remember:** Dividing does not sort the values. The actual sorting
> happens during the merge phase.

## 3. Algorithm / Pseudocode

### `mergeSort(arr, left, right)`

``` text
MERGE-SORT(arr, left, right)
    if left >= right
        return

    mid = left + (right - left) / 2

    MERGE-SORT(arr, left, mid)
    MERGE-SORT(arr, mid + 1, right)

    MERGE(arr, left, mid, right)
```

### `merge(arr, left, mid, right)`

Assume both parts are already sorted: - Left part: `arr[left ... mid]` -
Right part: `arr[mid + 1 ... right]`

``` text
MERGE(arr, left, mid, right)
    create temporary array temp

    i = left
    j = mid + 1

    while i <= mid AND j <= right
        if arr[i] <= arr[j]
            add arr[i] to temp
            i = i + 1
        else
            add arr[j] to temp
            j = j + 1

    while i <= mid
        add arr[i] to temp
        i = i + 1

    while j <= right
        add arr[j] to temp
        j = j + 1

    copy temp back into arr[left ... right]
```

**Why do we copy the remaining elements?** Once one half is exhausted,
the other half may still contain values. Since that half is already
sorted, its remaining values can be appended directly.

## 4. Java Implementation

``` java
import java.util.Arrays;

public class MergeSort {

    static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return; // Base case: one element (or empty range)
        }

        int mid = left + (right - left) / 2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);

        merge(arr, left, mid, right);
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];

        int i = left;      // Pointer for left half
        int j = mid + 1;   // Pointer for right half
        int k = 0;          // Pointer for temp array

        // Compare and copy the smaller element
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy any remaining elements from the left half
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy any remaining elements from the right half
        while (j <= right) {
            temp[k++] = arr[j++];
        }

        // Copy merged values back to the original array
        for (int p = 0; p < temp.length; p++) {
            arr[left + p] = temp[p];
        }
    }

    public static void main(String[] args) {
        int[] arr = {38, 12, 27, 43, 9, 31, 18, 25};

        mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}
```

**Output**

``` text
[9, 12, 18, 25, 27, 31, 38, 43]
```

## 5. Time and Space Complexity

  ------------------------------------------------------------------------
  Case                               Time Complexity Reason
  --------------------- ---------------------------- ---------------------
  Best                                  `O(n log n)` The array is still
                                                     divided and merged at
                                                     every level.

  Average                               `O(n log n)` There are
                                                     logarithmically many
                                                     levels, with linear
                                                     merge work per level.

  Worst                                 `O(n log n)` The same
                                                     divide-and-merge
                                                     structure applies
                                                     regardless of input
                                                     order.
  ------------------------------------------------------------------------

### Why is the time complexity `O(n log n)`?

-   Each division approximately halves the problem size.
-   The number of levels is `log₂(n)`.
-   At each level, merging all subarrays processes `n` elements in
    total.

Therefore:

``` text
Total time = Work per level × Number of levels
           = O(n) × O(log n)
           = O(n log n)
```

**Auxiliary space:** `O(n)` for the temporary arrays used during
merging.

**Recursion stack:** `O(log n)` for a balanced recursive implementation.

> For the standard array implementation above, the overall auxiliary
> space is **O(n)**; the recursion stack is an additional **O(log n)**.

## 6. Important Properties

  -----------------------------------------------------------------------
  Property                            Merge Sort
  ----------------------------------- -----------------------------------
  Paradigm                            Divide and Conquer

  Stable?                             Yes, if equal elements are taken
                                      from the left half first (`<=`).

  In-place?                           No, not in the standard array
                                      implementation.

  Adaptive?                           No, standard Merge Sort remains
                                      `O(n log n)` even for nearly sorted
                                      input.

  Best / Average / Worst              `O(n log n)`

  Auxiliary space                     `O(n)`

  Recursive depth                     `O(log n)`
  -----------------------------------------------------------------------

### What does stable sorting mean?

A sorting algorithm is **stable** if equal-key elements keep their
original relative order.

Example:

``` text
Before: [(A, 5), (B, 3), (C, 5)]
After:  [(B, 3), (A, 5), (C, 5)]
```

`A` remains before `C`, because both have key `5`.

In the merge step, using `<=` ensures the left-side element is selected
first when values are equal.

## 7. Advantages and Disadvantages

### Advantages

-   Guaranteed `O(n log n)` time in best, average, and worst cases.
-   Stable when implemented with the correct tie-handling rule.
-   Performs well on large datasets.
-   Works well for linked lists and external sorting (sorting data too
    large to fit in memory).

### Disadvantages

-   Standard array implementation needs `O(n)` extra memory.
-   Recursive calls add stack overhead.
-   For small arrays, simpler algorithms such as insertion sort may be
    faster in practice due to lower overhead.

## 8. Merge Sort vs. Quick Sort

  -----------------------------------------------------------------------
  Feature                 Merge Sort              Quick Sort
  ----------------------- ----------------------- -----------------------
  Main technique          Divide and Conquer      Divide and Conquer

  Best time               `O(n log n)`            `O(n log n)`

  Average time            `O(n log n)`            `O(n log n)`

  Worst time              `O(n log n)`            `O(n²)` with poor pivot
                                                  choices

  Extra space             `O(n)` for standard     Typically `O(log n)`
                          arrays                  average stack space;
                                                  partitioning is
                                                  in-place

  Stable?                 Yes, with stable merge  Usually no

  Common strength         Predictable             Often fast in-memory
                          performance; stable     array sorting
                          sorting                 
  -----------------------------------------------------------------------

## 9. Important DSA / Interview Points

1.  **Base case:** `left >= right`. A range with zero or one element is
    already sorted.
2.  **Mid calculation:** `left + (right - left) / 2` avoids possible
    integer overflow from `(left + right) / 2`.
3.  **Two recursive calls:** Sort the left half and right half before
    merging.
4.  **Merge precondition:** Both input halves must already be sorted.
5.  **Three pointers:** `i` traverses the left half, `j` the right half,
    and `k` the temporary array.
6.  **Remainder loops:** Copy all remaining elements after one half is
    exhausted.
7.  **Copy back:** Write the merged result into the correct original
    range.
8.  **Stability:** Use `<=` to choose from the left half first when
    values are equal.
9.  **Unequal split:** For an odd-sized range, one half has one more
    element; the algorithm still works.
10. **Not in-place:** The standard array implementation uses a temporary
    array.

## 10. Common Mistakes to Avoid

-   Forgetting the base condition, causing infinite recursion.
-   Calling the second recursion with `mid` instead of `mid + 1`.
-   Using incorrect loop boundaries (`<` instead of `<=`).
-   Forgetting to copy leftover elements.
-   Copying merged values to the wrong starting index.
-   Assuming that splitting the array itself sorts it.
-   Claiming the standard array implementation is in-place.

## 11. Quick Revision

```{=html}
<details>
```
```{=html}
<summary>
```
`<strong>`{=html}Merge Sort in 30 seconds`</strong>`{=html}
```{=html}
</summary>
```
-   **Concept:** Divide → Sort recursively → Merge.
-   **Base case:** One element is already sorted.
-   **Merge:** Compare the front elements of two sorted halves; copy the
    smaller one.
-   **Time:** `O(n log n)` in all three cases.
-   **Auxiliary space:** `O(n)` for arrays.
-   **Stable:** Yes, when equal elements from the left half are selected
    first.
-   **In-place:** No, in the standard array implementation.

```{=html}
</details>
```
## 12. Practice Questions

1.  Sort `[8, 3, 5, 1, 9, 2]` using Merge Sort. Show every divide and
    merge step.
2.  Why is the merge operation `O(n)`?
3.  Why does Merge Sort have `O(log n)` recursion levels?
4.  What is the difference between a stable and an unstable sorting
    algorithm?
5.  Why is standard array Merge Sort not considered in-place?
6.  What changes when the input array contains duplicate values?
7.  Compare Merge Sort and Quick Sort in terms of worst-case time and
    extra space.

------------------------------------------------------------------------

**One-line memory trick:** *Merge Sort breaks the array into single
elements, then builds the sorted array by merging smaller sorted parts.*
