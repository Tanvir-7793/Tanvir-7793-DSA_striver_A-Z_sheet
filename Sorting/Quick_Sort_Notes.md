# Quick Sort — Important Notes & Revision Guide

## 1. Overview & Core Idea
* **Paradigm:** Divide and Conquer
* **Inventor:** Tony Hoare (1959)
* **In-Place:** Yes (requires no extra array for sorting, only recursion call stack space)
* **Stable:** No (relative order of equal elements is not guaranteed to be preserved)
* **Core Mechanism:** Pick an element as a **pivot** and **partition** the array around the picked pivot so that:
  1. All elements smaller than (or equal to) the pivot are placed to its left.
  2. All elements greater than the pivot are placed to its right.
  3. The pivot lands in its final sorted position.
  4. Recursively apply the same process to the left and right subarrays.

---

## 2. Complexity Analysis

| Metric / Case | Complexity | Condition / Explanation |
| :--- | :--- | :--- |
| **Best Time** | $O(n \log n)$ | Pivot always divides the array into two nearly equal halves. |
| **Average Time** | $O(n \log n)$ | Random/typical input orderings produce balanced partitions on average. |
| **Worst Time** | $O(n^2)$ | Array is already sorted (ascending/descending) or all elements are identical, and the first/last element is chosen as pivot. |
| **Best/Avg Space** | $O(\log n)$ | Auxiliary recursion call stack depth for balanced partitions. |
| **Worst Space** | $O(n)$ | Auxiliary recursion call stack depth when partitions are completely unbalanced (skewed recursion tree). |

> **Recurrence Relations:**
> * **Best/Average Case:** $T(n) = 2T(n/2) + O(n) \implies O(n \log n)$
> * **Worst Case:** $T(n) = T(n - 1) + O(n) \implies O(n^2)$

---

## 3. Pivot Selection Strategies
Choosing a good pivot is critical to avoiding the $O(n^2)$ worst-case scenario:
1. **First Element (`arr[low]`):** Simple to implement, but degrades to $O(n^2)$ on sorted or reverse-sorted arrays.
2. **Last Element (`arr[high]`):** Used in standard Lomuto partitioning; also degrades to $O(n^2)$ on sorted inputs.
3. **Middle Element (`arr[low + (high - low) / 2]`):** Performs well on already-sorted inputs.
4. **Random Pivot (`Randomized Quick Sort`):** Picks a random index in `[low, high]` and swaps it with `low` or `high` before partitioning. Makes worst-case $O(n^2)$ behavior practically impossible regardless of input order.
5. **Median-of-Three:** Picks the median of `arr[low]`, `arr[mid]`, and `arr[high]` as the pivot.

---

## 4. Partitioning Schemes

### A. Hoare Partition Scheme (Two-Pointer Approach)
* Uses two pointers (`i` from the left, `j` from the right) moving toward each other until they cross (`i >= j`).
* Performs fewer swaps on average (~3x fewer than Lomuto).
* **Important Caveat:** When using the first element as pivot, `j` marks the final pivot position after `swap(arr[low], arr[j])`. Always check array bounds (`i <= high` and `j >= low + 1`) to avoid `ArrayIndexOutOfBoundsException`.

### B. Lomuto Partition Scheme (Single-Pass Approach)
* Uses the last element (`arr[high]`) as the pivot and maintains a boundary pointer `i` for elements smaller than the pivot.
* Easier to write and trace in exams/interviews, though it performs more swaps than Hoare's scheme.

---

## 5. Complete Java Implementations

### Implementation 1: Hoare Partitioning (First Element as Pivot)
```java
package Sorting;

public class QuickSortHoare {

    public static void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] array, int low, int high) {
        int pivot = array[low];
        int i = low + 1;
        int j = high;

        while (i <= j) {
            while (i <= high && array[i] <= pivot) {
                i++;
            }
            while (j >= low + 1 && array[j] > pivot) {
                j--;
            }
            if (i < j) {
                swap(array, i, j);
            }
        }
        swap(array, low, j);
        return j;
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
```

### Implementation 2: Lomuto Partitioning (Last Element as Pivot)
```java
package Sorting;

public class QuickSortLomuto {

    public static void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1; // Index of smaller element

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
```

---

## 6. Quick Sort vs. Merge Sort

| Feature | Quick Sort | Merge Sort |
| :--- | :--- | :--- |
| **Time Complexity (Worst)** | $O(n^2)$ | $O(n \log n)$ |
| **Time Complexity (Average)** | $O(n \log n)$ | $O(n \log n)$ |
| **Auxiliary Space** | $O(\log n)$ (In-place stack) | $O(n)$ (Requires extra temp arrays) |
| **Stability** | Unstable | Stable |
| **Cache Locality** | High (sequential memory access) | Moderate (allocates extra arrays) |
| **Best Use Case** | Arrays in memory where space is tight | Linked lists, external sorting, or when stability is required |

---

## 7. Common Mistakes & Exam Traps
1. **Comparing with Pivot Index instead of Pivot Value:** Always assign `int pivot = array[low]`, never `int pivot = low`.
2. **Forgetting Base Case (`low < high`):** Causes infinite recursion (`StackOverflowError`).
3. **Swapping Pivot Inside the Loop:** The final pivot swap must execute **after** the partitioning `while` loop terminates.
4. **Missing Bounds Checks:** Incrementing `i` or decrementing `j` without checking `i <= high` / `j >= low` causes `ArrayIndexOutOfBoundsException` when the pivot is the minimum or maximum element.
5. **Passing by Value in Java:** A standalone `swap(a, b)` for primitive `int` variables does not work in Java; always pass the array and indices `swap(arr, i, j)`.
