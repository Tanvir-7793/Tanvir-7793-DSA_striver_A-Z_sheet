# Bubble Sort in Java

## 1. What is Bubble Sort?

**Bubble Sort** is a simple comparison-based sorting algorithm. It
repeatedly compares adjacent elements and swaps them if they are in the
wrong order.

For ascending order, larger elements gradually move toward the end of
the array during each pass. This is why it is called Bubble Sort: larger
values "bubble up" to the end.

## 2. How Does It Work?

1.  Start from the first element.
2.  Compare it with the next adjacent element.
3.  If the left element is greater than the right element, swap them.
4.  Move to the next adjacent pair.
5.  Repeat until the end of the unsorted portion.
6.  Repeat passes until the array is sorted.

For ascending order:

``` java
if (arr[j] > arr[j + 1])
```

## 3. Step-by-Step Example

Sort this array in ascending order:

``` text
[5, 3, 8, 2, 1]
```

### Pass 1

  Comparison   Action    Array
  ------------ --------- -------------------
  5 and 3      Swap      `[3, 5, 8, 2, 1]`
  5 and 8      No swap   `[3, 5, 8, 2, 1]`
  8 and 2      Swap      `[3, 5, 2, 8, 1]`
  8 and 1      Swap      `[3, 5, 2, 1, 8]`

The largest element, `8`, has reached its correct position.

### Pass 2

``` text
[3, 5, 2, 1, 8]
[3, 2, 5, 1, 8]
[3, 2, 1, 5, 8]
```

Now `5` has reached its correct position.

### Pass 3

``` text
[3, 2, 1, 5, 8]
[2, 3, 1, 5, 8]
[2, 1, 3, 5, 8]
```

### Pass 4

``` text
[2, 1, 3, 5, 8]
[1, 2, 3, 5, 8]
```

**Final sorted array:**

``` text
[1, 2, 3, 5, 8]
```

## 4. Java Code (Basic Bubble Sort)

``` java
public class BubbleSort {

    public static void main(String[] args) {

        int[] arr = {5, 3, 8, 2, 1};
        int n = arr.length;

        // Outer loop controls the passes
        for (int i = 0; i < n - 1; i++) {

            // Compare adjacent elements in the unsorted part
            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    // Swap adjacent elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Print sorted array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
```

**Output:**

``` text
1 2 3 5 8
```

## 5. Understanding the Loops

### Outer loop

``` java
for (int i = 0; i < n - 1; i++)
```

-   Controls the number of passes.
-   After each pass, the largest remaining element reaches its correct
    position at the end.
-   The unsorted portion becomes smaller after every pass.

### Inner loop

``` java
for (int j = 0; j < n - i - 1; j++)
```

-   Compares adjacent elements: `arr[j]` and `arr[j + 1]`.
-   Swaps them if they are in the wrong order.
-   `n - i - 1` avoids comparing the already-sorted suffix and prevents
    accessing beyond the array.

### Swap logic

``` java
int temp = arr[j];
arr[j] = arr[j + 1];
arr[j + 1] = temp;
```

This exchanges two adjacent elements.

## 6. Optimized Bubble Sort

The basic version continues performing passes even if the array becomes
sorted early.

We can optimize it using a boolean variable called `swapped`.

-   At the beginning of each pass, set `swapped = false`.
-   Whenever a swap occurs, set `swapped = true`.
-   If no swap occurs during a complete pass, the array is already
    sorted, so stop.

``` java
public class OptimizedBubbleSort {

    public static void main(String[] args) {

        int[] arr = {5, 3, 8, 2, 1};
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            // Stop if no swaps occurred
            if (!swapped) {
                break;
            }
        }

        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
```

## 7. Time and Space Complexity

### Basic Bubble Sort

  Case           Time Complexity
  -------------- -----------------
  Best case      O(n²)
  Average case   O(n²)
  Worst case     O(n²)

### Optimized Bubble Sort (with `swapped`)

  Case                         Time Complexity
  ---------------------------- -----------------
  Best case (already sorted)   O(n)
  Average case                 O(n²)
  Worst case                   O(n²)

-   **Auxiliary space:** O(1), because sorting happens in the original
    array.
-   **Stable:** Yes, when equal elements are not swapped.
-   **In-place:** Yes.

## 8. Advantages

-   Easy to understand and implement.
-   Uses constant extra space.
-   Stable sorting algorithm.
-   Optimized version can finish quickly when the array is already
    sorted.
-   Useful for learning comparisons and swapping.

## 9. Disadvantages

-   Inefficient for large arrays.
-   Average and worst-case time complexity is O(n²).
-   Makes many comparisons and swaps compared with efficient sorting
    algorithms.

## 10. Selection Sort vs Bubble Sort

  -----------------------------------------------------------------------
  Feature                 Selection Sort          Bubble Sort
  ----------------------- ----------------------- -----------------------
  Main operation          Select minimum and swap Compare adjacent
                                                  elements and swap

  Best-case time          O(n²)                   O(n²) basic; O(n)
                                                  optimized

  Average time            O(n²)                   O(n²)

  Worst-case time         O(n²)                   O(n²)

  Auxiliary space         O(1)                    O(1)

  Stable (standard        No                      Yes
  version)                                        

  In-place                Yes                     Yes
  -----------------------------------------------------------------------

## 11. Important Points to Remember

1.  Bubble Sort compares **adjacent elements**.
2.  If two adjacent elements are in the wrong order, swap them.
3.  In ascending order, the largest unsorted element moves to the end in
    each pass.
4.  The inner loop becomes shorter after every pass.
5.  Basic Bubble Sort has O(n²) best-case time complexity.
6.  The optimized version uses a `swapped` flag and has O(n) best-case
    time complexity.
7.  Bubble Sort is stable and in-place when implemented as shown.

## 12. Quick Practice

Given this array:

``` text
[7, 4, 9, 2, 5]
```

**Questions:**

1.  Which two elements are compared first?
2.  What is the array after the first comparison?
3.  Which element reaches its correct position after the first complete
    pass?
4.  Why does the inner loop use `n - i - 1`?
5.  What is the purpose of the `swapped` variable in optimized Bubble
    Sort?

------------------------------------------------------------------------

**Revision summary:** Bubble Sort repeatedly compares adjacent elements
and swaps them when they are in the wrong order. In ascending order, the
largest unsorted element moves to the end after each pass. It is stable
and uses O(1) auxiliary space. Its optimized version runs in O(n) time
when the array is already sorted.
