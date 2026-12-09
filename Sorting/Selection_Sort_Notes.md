# Selection Sort in Java

## 1. What is Selection Sort?

**Selection Sort** is a simple sorting algorithm that arranges elements
in ascending or descending order.

It works by repeatedly: 1. Finding the smallest element in the unsorted
part of the array. 2. Swapping it with the first element of the unsorted
part. 3. Moving the boundary between the sorted and unsorted parts one
position to the right.

## 2. How Does It Work?

Imagine this array:

``` text
[6, 3, 8, 2, 7]
```

Selection Sort finds the smallest value in the entire unsorted array and
places it at the beginning.

Then it finds the smallest value in the remaining unsorted section and
places it in the next position.

This process continues until the array is sorted.

## 3. Step-by-Step Example

Sort the array in ascending order:

``` text
[6, 3, 8, 2, 7]
```

  Pass     Smallest element found Action                            Array after the pass
  ------ ------------------------ --------------------------------- ----------------------
  1                             2 Swap 2 and 6                      `[2, 3, 8, 6, 7]`
  2                             3 Already in the correct position   `[2, 3, 8, 6, 7]`
  3                             6 Swap 6 and 8                      `[2, 3, 6, 8, 7]`
  4                             7 Swap 7 and 8                      `[2, 3, 6, 7, 8]`

The array is now sorted.

**Important:** After every pass, one more element is placed in its
correct final position.

## 4. Java Code

``` java
public class SelectionSort {

    public static void main(String[] args) {

        int[] arr = {6, 3, 8, 2, 7};
        int n = arr.length;

        // Traverse the unsorted part of the array
        for (int i = 0; i < n - 1; i++) {

            // Assume the first unsorted element is minimum
            int minIndex = i;

            // Find the actual minimum element
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap the minimum element with arr[i]
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        // Print the sorted array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
```

**Output:**

``` text
2 3 6 7 8
```

## 5. Understanding the Loops

### Outer loop

``` java
for (int i = 0; i < n - 1; i++)
```

-   Controls the number of passes.
-   `i` represents the first index of the unsorted part.
-   After each pass, the sorted section grows by one element.

### Inner loop

``` java
for (int j = i + 1; j < n; j++)
```

-   Searches for the smallest element in the unsorted section.
-   `j` moves through the remaining elements.
-   If a smaller element is found, `minIndex` is updated.

### Swap

``` java
int temp = arr[i];
arr[i] = arr[minIndex];
arr[minIndex] = temp;
```

Swaps the smallest element found with the first element of the unsorted
section.

## 6. Time and Space Complexity

  Case           Time Complexity
  -------------- -----------------
  Best case      O(n²)
  Average case   O(n²)
  Worst case     O(n²)

-   **Space Complexity:** O(1) auxiliary space.
-   **Comparisons:** The algorithm makes `n(n - 1) / 2` comparisons.
-   It performs at most `n - 1` swaps.

Selection Sort still scans the unsorted section even if the array is
already sorted. That is why its best-case time complexity is also O(n²).

## 7. Advantages

-   Easy to understand and implement.
-   Uses very little extra memory.
-   Performs at most `n - 1` swaps.
-   Useful for learning basic sorting concepts.

## 8. Disadvantages

-   Slow for large arrays.
-   Always performs O(n²) comparisons.
-   Standard Selection Sort is generally **not stable**: equal elements
    may change their relative order.

## 9. Important Points to Remember

1.  Selection Sort divides the array into a sorted part and an unsorted
    part.
2.  It selects the minimum element from the unsorted part.
3.  It swaps that minimum element into the first unsorted position.
4.  The sorted part grows from left to right.
5.  It uses in-place sorting, requiring O(1) auxiliary space.
6.  Its time complexity is O(n²) in best, average, and worst cases.

## 10. Quick Practice

Given this array:

``` text
[9, 4, 6, 2, 7]
```

**Questions:** 1. Which element is selected in the first pass? 2. What
does the array look like after the first pass? 3. What is the time
complexity of Selection Sort? 4. What does `minIndex` store?

------------------------------------------------------------------------

**Revision summary:** Selection Sort repeatedly finds the minimum
element from the unsorted section and swaps it into the next correct
position. It is simple and memory-efficient, but not suitable for large
datasets because it takes O(n²) time.
