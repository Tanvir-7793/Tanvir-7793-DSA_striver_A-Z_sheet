# Insertion Sort in Java

## 1. What is Insertion Sort?

**Insertion Sort** is a comparison-based sorting algorithm that builds a
sorted portion of an array one element at a time. It takes each new
element and inserts it into its correct position among the elements
already sorted.

Think of arranging playing cards in your hand: pick one card and place
it where it belongs among the cards you have already arranged.

## 2. How Does It Work?

For ascending order:

1.  Treat the first element as sorted.
2.  Select the next element, called the **key**.
3.  Compare the key with elements to its left.
4.  Shift elements larger than the key one position to the right.
5.  Insert the key into the empty position.
6.  Repeat until all elements are inserted.

## 3. Step-by-Step Example

Sort this array:

``` text
[7, 3, 5, 2, 6]
```

-   **Initial:** First element is considered sorted: `[7 | 3, 5, 2, 6]`
-   **Pass 1 --- key = 3:** Shift 7 right and insert 3:
    `[3, 7 | 5, 2, 6]`
-   **Pass 2 --- key = 5:** Shift 7 right; 3 is smaller, so insert 5
    after 3: `[3, 5, 7 | 2, 6]`
-   **Pass 3 --- key = 2:** Shift 7, 5 and 3 right; insert 2 at the
    beginning: `[2, 3, 5, 7 | 6]`
-   **Pass 4 --- key = 6:** Shift 7 right; 5 is smaller, so insert 6
    after 5: `[2, 3, 5, 6, 7]`

**Final sorted array:**

``` text
[2, 3, 5, 6, 7]
```

## 4. Java Code

``` java
public class InsertionSort {

    public static void main(String[] args) {

        int[] arr = {7, 3, 5, 2, 6};
        int n = arr.length;

        // Start from the second element
        for (int i = 1; i < n; i++) {

            int key = arr[i];
            int j = i - 1;

            // Shift elements greater than key to the right
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            // Insert key into its correct position
            arr[j + 1] = key;
        }

        // Print sorted array
        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
```

**Output:**

``` text
2 3 5 6 7
```

## 5. Understanding the Loops and Variables

### Outer loop

``` java
for (int i = 1; i < n; i++)
```

-   Starts at index `1` because the first element alone is already
    sorted.
-   Selects one new element in each pass.
-   The sorted portion grows from left to right.

### Key

``` java
int key = arr[i];
```

Stores the element that needs to be inserted. Save it before shifting,
because shifting may overwrite its original position.

### Inner while loop

``` java
while (j >= 0 && arr[j] > key)
```

-   `j >= 0` ensures we do not access an invalid index.
-   `arr[j] > key` checks whether the left element is larger than the
    key.
-   If both conditions are true, shift that larger element to the right.

### Shifting

``` java
arr[j + 1] = arr[j];
j--;
```

Moves a larger element one position right, then checks the previous
position.

### Inserting the key

``` java
arr[j + 1] = key;
```

When the loop stops, `j + 1` is the correct position for the key.

**Important:** This implementation shifts elements to make space for the
key; it does not repeatedly swap adjacent elements.

## 6. Time and Space Complexity

  Case      Time Complexity   Explanation
  --------- ----------------- -------------------------------------------------
  Best      O(n)              Already sorted; one comparison per key
  Average   O(n²)             Keys may require several comparisons and shifts
  Worst     O(n²)             Reverse-sorted; each key moves to the beginning

-   **Auxiliary space:** O(1).
-   **Stable:** Yes, when using `arr[j] > key` (not `>=`).
-   **In-place:** Yes.
-   **Adaptive:** Yes; it performs well on already or nearly sorted
    arrays.

## 7. Advantages

-   Easy to understand and implement.
-   Uses constant extra space.
-   Stable sorting algorithm.
-   Efficient for small or nearly sorted arrays.
-   Can maintain sorted order as new values arrive.

## 8. Disadvantages

-   Inefficient for large, randomly ordered arrays.
-   Average and worst-case time complexity is O(n²).
-   May perform many shifts when elements are far from their correct
    positions.

## 9. Selection Sort vs Bubble Sort vs Insertion Sort

  -----------------------------------------------------------------------
  Feature           Selection Sort    Bubble Sort       Insertion Sort
  ----------------- ----------------- ----------------- -----------------
  Main operation    Select minimum    Compare adjacent  Shift larger
                    and swap          elements and swap elements and
                                                        insert key

  Best-case time    O(n²)             O(n²) basic; O(n) O(n)
                                      optimized         

  Average time      O(n²)             O(n²)             O(n²)

  Worst-case time   O(n²)             O(n²)             O(n²)

  Auxiliary space   O(1)              O(1)              O(1)

  Stable (standard  No                Yes               Yes
  version)                                              

  In-place          Yes               Yes               Yes
  -----------------------------------------------------------------------

## 10. Important Points to Remember

1.  Insertion Sort builds a sorted portion from left to right.
2.  The first element is treated as already sorted.
3.  The current element to insert is called the **key**.
4.  Elements larger than the key shift one position to the right.
5.  The key is placed at `arr[j + 1]` after shifting stops.
6.  Best-case time complexity is O(n), when the array is already sorted.
7.  Average and worst-case time complexity is O(n²).
8.  Insertion Sort is stable and in-place when implemented as shown.

## 11. Quick Practice

Given this array:

``` text
[8, 4, 6, 2, 5]
```

**Questions:**

1.  What is the key in the first pass?
2.  Which elements are shifted when inserting 4?
3.  What does the variable `j` represent?
4.  Why do we store the current element in `key` before shifting?
5.  What is the best-case time complexity?
6.  What is the purpose of `arr[j + 1] = key`?

------------------------------------------------------------------------

**Revision summary:** Insertion Sort takes one element at a time, shifts
larger elements in the sorted portion to the right, and inserts the
selected key into its correct position. It is stable, in-place, and
especially useful for small or nearly sorted arrays.
