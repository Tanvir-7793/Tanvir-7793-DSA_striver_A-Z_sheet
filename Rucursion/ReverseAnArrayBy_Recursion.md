Let's understand exactly what is happening. The interesting part is that you're reversing the array without creating another array and without using a loop inside your recursive function.
1. First, understand the basic idea
Your original array is:
int array[] = {1, 4, 8, 4, 5, 5, 2, 19};


You want to reverse it:
Original array
1

0

4

1

8

2

4

3

5

4

5

5

2

6

19

7


Reverse the array

Reversed array
19

0

2

1

5

2

5

3

4

4

8

5

4

6

1

7



To achieve this, you're using two variables:
- l = Left pointer (starts from index 0).
- r = Right pointer (starts from the last index).
You swap their values and move both pointers towards the middle.
2. Understand your recursive function
Let's look at your code:
static void ReverseAnArray(int[] array, int l, int r) {

    if (l >= r) {
        return;
    }

    swap(array, l, r);

    ReverseAnArray(array, l + 1, r - 1);
}


There are three important operations here.

A. Base condition
if (l >= r) {
    return;
}


This tells Java when to stop recursion.

Why?

Because when both pointers meet or cross each other, the entire array has been reversed.

For example:
- If l = 4 and r = 4, they meet.
- If l = 5 and r = 4, they cross.
There is no need to swap anything further.

B. Swap operation
swap(array, l, r);


This swaps the elements at the left and right positions.

C. Recursive call
ReverseAnArray(array, l + 1, r - 1);


This is the most important line.

You are telling Java:
- Move the left pointer one step forward.
- Move the right pointer one step backward.
- Repeat the same process.
In other words, you are solving a smaller version of the same problem.
3. Dry run: Let's understand every recursive call
Your array:
{1, 4, 8, 4, 5, 5, 2, 19}


Initially, you call:
ReverseAnArray(array, 0, 7);


Now follow the execution.
Step-by-step pointer movement
The highlighted cells are the two elements being swapped.
Step 1
Swap 1 and 19

1

0

4

1

8

2

4

3

5

4

5

5

2

6

19

7


Left = 0, Right = 7


Step 2
Swap 4 and 2

19

0

4

1

8

2

4

3

5

4

5

5

2

6

1

7


Left = 1, Right = 6


Step 3
Swap 8 and 5

19

0

2

1

8

2

4

3

5

4

5

5

4

6

1

7


Left = 2, Right = 5


Step 4
Swap 4 and 5

19

0

2

1

5

2

4

3

5

4

8

5

4

6

1

7


Left = 3, Right = 4

Next call
Left = 4, Right = 3

Since 4 is greater than 3, the base condition is satisfied. Recursion stops.


Notice something important:

After four swaps, the entire array is reversed!
4. But how does Java remember the array?
This is probably the most interesting part of your question.

When you make this recursive call:
ReverseAnArray(array, l + 1, r - 1);


You're passing the same array reference to the next function call.

You're not creating a new array every time.

For example:
ReverseAnArray(array, 0, 7);
ReverseAnArray(array, 1, 6);
ReverseAnArray(array, 2, 5);
ReverseAnArray(array, 3, 4);


All these function calls operate on the same array object in memory.

Therefore, whenever swap() modifies the array, the changes are visible to all subsequent calls.

Important Java concept: Java passes the reference value by value. The copied reference still points to the same array object.
5. Visualize the recursion call stack
Your function creates these calls:
Call stack
ReverseAnArray(array, 0, 7)



ReverseAnArray(array, 1, 6)



ReverseAnArray(array, 2, 5)



ReverseAnArray(array, 3, 4)



ReverseAnArray(array, 4, 3)
Stop


Each call waits for the next call to finish. Once the base condition is reached, calls return one by one.

One interesting thing: Your swaps happen before the recursive call. So the actual array reversal is already completed during the calling phase.

When the base condition is reached, the remaining calls simply return. No additional swapping happens during backtracking.
6. Time and Space Complexity
Let's analyse your code.

Time Complexity: O(n)

For an array of 8 elements, you perform 4 swaps.

Generally, you perform approximately n/2 swaps.
\[
T(n)=O(n/2)=O(n)
\]

Auxiliary Space Complexity: O(n)

Why?

Because each recursive call occupies memory in the call stack.

For an array of 8 elements, you make 5 calls, including the final call where the pointers cross.

Maximum recursion depth is approximately n/2 + 1.

Therefore:
\[
S(n)=O(n)
\]

Complexity	Result
Time	O(n)
Auxiliary space	O(n)
Extra array	Not required
In-place modification	Yes