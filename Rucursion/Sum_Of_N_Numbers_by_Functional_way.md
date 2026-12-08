1. What is wrong with your code?
Your current code:
static int PrintSum(int n){
    if (n<1) {
        return 0;
    }

    return PrintSum(n + PrintSum(n-1));
}


The problem is this line:
return PrintSum(n + PrintSum(n-1));


You are making an unnecessary recursive call.

You should return:
return n + PrintSum(n-1);


Why?

Because you want to:
1. Add the current number n.
2. Calculate the sum of all previous numbers using recursion.
2. Correct code
Corrected version
public class Sum_Of_N_Numbers_by_Functional_way {

    static int PrintSum(int n) {

        if (n < 1) {
            return 0;
        }

        return n + PrintSum(n - 1);
    }

    public static void main(String[] args) {

        int n = 5;

        int sum = PrintSum(n);
        System.out.println(sum);
    }
}


Output:
15


3. Understand the logic with an example
Suppose:
int n = 5;


You want to calculate:
\[
5+4+3+2+1=15
\]

Instead of using a loop, recursion breaks this problem into smaller problems.

The logic is:
\[
Sum(n)=n+Sum(n-1)
\]

And our base condition is:
\[
Sum(0)=0
\]

Now let's see what happens.
Step 1: Recursive calls
When you call:
PrintSum(5);


Java starts calling the same function with smaller values.
Recursion call stack
PrintSum(5)

5 + PrintSum(4)


PrintSum(4)

4 + PrintSum(3)


PrintSum(3)

3 + PrintSum(2)


PrintSum(2)

2 + PrintSum(1)


PrintSum(1)

1 + PrintSum(0)


PrintSum(0)

Base condition reached → returns 0


Notice that the function keeps calling itself until n becomes 0.
Step 2: Returning values (backtracking)
Now something interesting happens!

Once PrintSum(0) returns 0, Java starts completing the pending calculations.
Function	Calculation	Returns
PrintSum(0)	0	0
PrintSum(1)	1 + 0	1
PrintSum(2)	2 + 1	3
PrintSum(3)	3 + 3	6
PrintSum(4)	4 + 6	10
PrintSum(5)	5 + 10	15

Final answer: 15
This process is called backtracking or unwinding the recursion stack.

Remember: Recursion has two important phases:
1. Calling phase: Functions keep calling themselves with smaller inputs.
2. Returning phase: Functions start returning values and completing calculations.
4. Why is this called Functional Recursion?
There are two common approaches to solving the sum of N numbers using recursion.

Approach 1: Functional recursion
static int PrintSum(int n) {

    if (n == 0) {
        return 0;
    }

    return n + PrintSum(n - 1);
}


Here, the function returns the calculated answer.

For example:
int sum = PrintSum(5);


The returned value is 15.

Approach 2: Parameterized recursion
static void PrintSum(int i, int sum) {

    if (i < 1) {
        System.out.println(sum);
        return;
    }

    PrintSum(i - 1, sum + i);
}


Calling it:
PrintSum(5, 0);


Here, instead of returning the sum, you carry the accumulated sum as a parameter.
Functional	Parameterized
Returns the answer	Carries the answer in a parameter
Uses int return type	Uses void
Uses n + PrintSum(n-1)	Uses sum + i
Easier to understand mathematically	Useful for understanding accumulator-based recursion

Both approaches are valid.
5. Time and Space Complexity
Let's analyse your corrected functional recursion.
static int PrintSum(int n) {

    if (n < 1) {
        return 0;
    }

    return n + PrintSum(n - 1);
}


Time Complexity
Every function call decreases n by 1.

For n = 5:
- PrintSum(5)
- PrintSum(4)
- PrintSum(3)
- PrintSum(2)
- PrintSum(1)
- PrintSum(0)
Total calls = 6.

For a general input n, the number of calls is n + 1.

Therefore:
\[
\boxed{O(n)}
\]

Space Complexity
This is particularly important in recursion.

Every recursive call occupies some memory in the Call Stack.

For example, when n = 5, multiple function calls remain pending until the base condition is reached.

Maximum stack depth = n + 1.

Therefore:
\[
\boxed{O(n)}
\]

Complexity summary
TIME COMPLEXITY
O(n)
n recursive steps


SPACE COMPLEXITY
O(n)
Recursive call stack




6. Is this a good approach?
Yes! It is a very good approach when your goal is to learn recursion and understand how the call stack works.

However, if we compare it with other approaches:
Approach	Time	Auxiliary Space
For loop	O(n)	O(1)
Functional recursion	O(n)	O(n)
Mathematical formula	O(1)	O(1)

Mathematical formula:
\[
Sum=\frac{n(n+1)}{2}
\]

For n = 5:
\[
\frac{5(5+1)}{2}=\frac{30}{2}=15
\]

For actual production code, the formula is generally more efficient for this particular problem (assuming suitable integer types and no overflow).

But for DSA learning, recursion is absolutely worth practisin