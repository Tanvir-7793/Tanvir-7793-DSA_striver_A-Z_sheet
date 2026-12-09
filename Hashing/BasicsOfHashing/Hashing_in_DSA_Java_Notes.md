---
subtitle: Java • Data Structures & Algorithms
title: Hashing in DSA
---

# HASHING IN DSA

> **Quick definition**
>
> Hashing is a technique used to store and retrieve data quickly. It
> uses a **hash function** to calculate where data should be stored in a
> **hash table**.

**In one line:** Key → Hash Function → Index → Hash Table

------------------------------------------------------------------------

## 01 --- Why do we need hashing?

Imagine your college has 1,000 students and you want to find the student
whose roll number is `105`.

### Without hashing --- Linear Search

You may have to check students one by one until you find roll number
105.

### With hashing

A calculation helps you find the location where the student's record is
stored, so you do not need to scan every record.

  ------------------------------------------------------------------------
  Approach              How it works                     Worst-case search
  --------------------- --------------------- ----------------------------
  Linear search         Checks elements one                         `O(n)`
                        by one                

  Hashing               Calculates a location       Usually `O(1)` average
                        using a hash function 
  ------------------------------------------------------------------------

**Why it matters:** Hashing is useful when a program performs frequent
searching, insertion, or deletion.

------------------------------------------------------------------------

## 02 --- The three basic terms

### A. Hash function

A **hash function** takes a key as input and calculates an index in the
hash table.

For learning, use this simple example:

``` text
h(key) = key % 10
```

Here: - `h` means hash function. - `key` is the input value. - `%` is
the modulus operator. It gives the remainder. - `10` is the table size
used in this example.

**Example calculations**

    Key   Calculation   Index
  ----- ------------- -------
     12     `12 % 10`     `2`
     25     `25 % 10`     `5`
     37     `37 % 10`     `7`
     48     `48 % 10`     `8`
     19     `19 % 10`     `9`

For example, `37 % 10 = 7` because the remainder after dividing 37 by 10
is 7.

> **Remember:** A hash function follows a rule to map a key to an index.
> It does not simply choose a random location.

### B. Hash table

A **hash table** is a data structure that stores values in an array-like
structure, using indexes calculated by a hash function.

Suppose the table has 10 positions and we insert `12, 25, 37, 48, 19`.

    Index   Stored value
  ------- --------------
        0            ---
        1            ---
        2           `12`
        3            ---
        4            ---
        5           `25`
        6            ---
        7           `37`
        8           `48`
        9           `19`

Each value is placed at the index produced by the hash function.

### C. Hashing

**Hashing is the complete process** of:

1.  Taking a key.
2.  Passing it to a hash function.
3.  Calculating an index.
4.  Storing data at that index --- or using the index to retrieve data.

``` text
       INPUT KEY
          25
           |
           v
     HASH FUNCTION
        25 % 10
           |
           v
    CALCULATED INDEX
           5
           |
           v
       HASH TABLE
     Store at index 5
```

------------------------------------------------------------------------

## 03 --- Load factor and rehashing

### Load factor

The **load factor** tells us how full a hash table is.

Formula:

\[ `\text{Load Factor}`{=tex} =
`\frac{\text{Number of stored elements}}{\text{Size of hash table}}`{=tex}
\]

**Example**

-   Hash table size = `10`
-   Number of stored elements = `7`

\[ `\text{Load Factor}`{=tex} = `\frac{7}{10}`{=tex} = 0.7 \]

So, the table is **70% full**.

A higher load factor can lead to more crowded buckets and may affect
performance.

### Rehashing

**Rehashing** means creating a larger hash table and inserting the
existing elements into it again, calculating their positions according
to the new table's hashing rules.

Example:

``` text
Old table size: 10
       |
       v
Create a larger table
       |
       v
New table size: 20
       |
       v
Insert existing elements again
```

**Why?** A larger table can reduce crowding and help maintain efficient
operations.

------------------------------------------------------------------------

## 04 --- Hashing in Java

Java provides collection classes that use hashing internally. The two
most important ones for beginner DSA are:

  -----------------------------------------------------------------------
  Collection              What it stores          Common use
  ----------------------- ----------------------- -----------------------
  `HashSet`               Unique elements         Detect duplicates

  `HashMap`               Key-value pairs         Count frequencies, map
                                                  values to indexes
  -----------------------------------------------------------------------

### A. HashSet

A **HashSet** stores unique elements. If you try to add the same element
again, it does not create a duplicate.

``` java
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // Duplicate: not added again

        System.out.println(set);
    }
}
```

Possible output:

``` text
[20, 10, 30]
```

> **Note:** HashSet does not guarantee insertion order, so the output
> order may vary.

**Important HashSet methods**

  Method         Purpose
  -------------- ---------------------------------
  `add()`        Insert an element
  `contains()`   Check whether an element exists
  `remove()`     Delete an element
  `size()`       Return the number of elements
  `isEmpty()`    Check whether the set is empty

**Searching example**

``` java
System.out.println(set.contains(20)); // true
```

Average time complexity for `add()`, `contains()` and `remove()` is
`O(1)`.

### B. HashMap

A **HashMap** stores data as **key-value pairs**.

Example student records:

    Key (Roll number) Value (Name)
  ------------------- --------------
                  101 Rahul
                  102 Amit
                  103 Tanvir
                  104 Akash

-   **Key:** Used to identify or look up an entry.
-   **Value:** The data associated with that key.

``` java
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Rahul");
        map.put(102, "Amit");
        map.put(103, "Tanvir");
        map.put(104, "Akash");

        System.out.println(map.get(103));
    }
}
```

Output:

``` text
Tanvir
```

The key `103` is used to retrieve its value, `"Tanvir"`.

**Important HashMap methods**

  Method              Purpose
  ------------------- ------------------------------------------------
  `put()`             Insert or update a key-value pair
  `get()`             Retrieve a value using its key
  `containsKey()`     Check whether a key exists
  `containsValue()`   Check whether a value exists
  `remove()`          Delete an entry
  `keySet()`          Get all keys
  `values()`          Get all values
  `getOrDefault()`    Get a value, or a default if the key is absent

**Important: duplicate keys**

A HashMap cannot contain duplicate keys. If you insert an existing key
again, its value is replaced.

``` java
map.put(101, "Rahul");
map.put(101, "Amit");

// Key 101 now maps to "Amit"
```

------------------------------------------------------------------------

## 05 --- HashSet vs HashMap

  Feature         HashSet               HashMap
  --------------- --------------------- ----------------------------
  Stores          Elements              Key-value pairs
  Uniqueness      Elements are unique   Keys are unique
  Insert method   `add()`               `put()`
  Search method   `contains()`          `containsKey()`
  Example         Unique roll numbers   Roll number → student name

**Easy memory trick**

-   `HashSet` = A collection of unique items.
-   `HashMap` = A mapping from a key to a value.

------------------------------------------------------------------------

## 06 --- Time complexity

For common hash-table operations, average performance is usually
constant time.

  Operation     Average case   Worst case (basic model)
  ----------- -------------- --------------------------
  Insert              `O(1)`                     `O(n)`
  Search              `O(1)`                     `O(n)`
  Delete              `O(1)`                     `O(n)`

> **Interview point:** `O(1)` is the average-case expectation, not a
> guarantee for every operation. Performance depends on the hash
> function, table implementation and distribution of keys. Java's
> `HashMap` also uses tree-based bins in certain heavily populated
> buckets.

------------------------------------------------------------------------

## 07 --- Where is hashing used in DSA?

Hashing appears in many common coding interview problems.

  Problem                         How hashing helps
  ------------------------------- ------------------------------------------------
  Find duplicates                 Store seen elements in a `HashSet`
  Two Sum                         Store numbers and their indexes in a `HashMap`
  Frequency counter               Count occurrences using a `HashMap`
  Find common elements            Use a `HashSet`
  First non-repeating character   Count character frequencies
  Anagram checking                Compare character frequencies

### Example --- Find duplicates in an array

**Problem**

Given:

``` java
int[] arr = {10, 20, 30, 20, 40, 10};
```

Print the values that appear more than once.

**Java solution using HashSet**

``` java
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 10};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (set.contains(num)) {
                System.out.println("Duplicate: " + num);
            } else {
                set.add(num);
            }
        }
    }
}
```

Output:

``` text
Duplicate: 20
Duplicate: 10
```

**Dry run**

    Current number Already in set?   Action
  ---------------- ----------------- -----------------
                10 No                Add 10
                20 No                Add 20
                30 No                Add 30
                20 Yes               Print duplicate
                40 No                Add 40
                10 Yes               Print duplicate

Instead of comparing every element with every other element, the set
gives us an efficient membership check on average.

------------------------------------------------------------------------

## 08 --- Hashing vs linear search

  -----------------------------------------------------------------------
  Feature                 Linear search           Hash-based lookup
  ----------------------- ----------------------- -----------------------
  Search time             `O(n)`                  `O(1)` average

  Main idea               Check elements one by   Calculate a location /
                          one                     use a hash

  Extra memory            Usually little          Hash table needs extra
                                                  memory

  Order                   Array order is          `HashSet` / `HashMap`
                          preserved               do not guarantee
                                                  iteration order

  Useful when             Data is small or a      Many lookups are needed
                          simple scan is enough   
  -----------------------------------------------------------------------

Hashing is not automatically better for every task. Consider memory use,
ordering requirements and how often you need to search.

------------------------------------------------------------------------

# 09 --- Quick revision sheet

  Term            Meaning
  --------------- -----------------------------------------------
  Hashing         Technique for efficient storage and retrieval
  Hash function   Converts a key into a table index
  Hash table      Structure where values are stored
  Load factor     Number of stored elements ÷ table size
  Rehashing       Resize the table and insert elements again
  HashSet         Stores unique elements
  HashMap         Stores key-value pairs

### Must-remember points

-   Hashing is used for efficient data lookup.
-   A hash function maps a key to an index.
-   A hash table stores data at calculated positions.
-   Load factor measures how full the table is.
-   Rehashing rebuilds the table, usually with a larger capacity.
-   `HashSet` stores unique elements.
-   `HashMap` stores key-value pairs.
-   Hash-based operations are generally `O(1)` on average.

------------------------------------------------------------------------

## 10 --- Your Java DSA practice order

Learn and practise hashing in this order:

1.  Understand the hashing fundamentals.
2.  Practise `HashSet` and `HashMap` in Java.
3.  Solve frequency-counting problems.
4.  Find duplicates in arrays.
5.  Solve the Two Sum problem.
6.  Practise anagram problems.
7.  Solve Longest Consecutive Sequence.

### Java methods to become comfortable with

``` java
// HashSet
set.add(value);
set.contains(value);
set.remove(value);

// HashMap
map.put(key, value);
map.get(key);
map.containsKey(key);
map.getOrDefault(key, defaultValue);
map.remove(key);
```

> **Study tip:** Do not rush into difficult problems. First, write small
> programs using these methods and dry-run them by hand. Understanding
> when to use a `HashSet` versus a `HashMap` is the key first step.
