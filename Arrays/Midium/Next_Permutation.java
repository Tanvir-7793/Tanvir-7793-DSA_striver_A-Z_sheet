package Arrays.Midium;

import java.util.Arrays;
/*
 * PROBLEM: NEXT PERMUTATION (LeetCode 31)
 *
 * 1. WHAT IS A PERMUTATION?
 * A permutation is a particular arrangement or ordering of elements.
 *
 * Example:
 * Array = [1, 2, 3]
 *
 * All possible permutations:
 * [1, 2, 3]
 * [1, 3, 2]
 * [2, 1, 3]
 * [2, 3, 1]
 * [3, 1, 2]
 * [3, 2, 1]
 *
 * 2. WHAT IS THE QUESTION ASKING?
 * Given an array of integers, rearrange its elements
 * into the next lexicographically greater permutation.
 *
 * Lexicographically means dictionary-like order.
 *
 * Example:
 * Input  = [1, 2, 3]
 * Output = [1, 3, 2]
 *
 * Example 2:
 * Input  = [3, 2, 1]
 * Output = [1, 2, 3]
 *
 * If no greater permutation exists, return the
 * smallest possible permutation (ascending order).
 *
 * IMPORTANT:
 * We must modify the original array in-place.
 * We cannot use extra arrays for the solution.
 *
 *
 * 3. APPROACH: GREEDY + TWO POINTERS
 *
 * STEP 1: FIND THE BREAKPOINT
 * Traverse the array from right to left.
 * Find the first index where nums[i] < nums[i+1].
 *
 * Why?
 * This is the position that we can increase to get
 * the next greater permutation.
 *
 * STEP 2: FIND THE NEXT GREATER ELEMENT
 * Traverse again from the right side.
 * Find the first element greater than nums[ind].
 *
 * Swap these two elements.
 *
 * Why?
 * We want the smallest possible increase at the
 * breakpoint position.
 *
 * STEP 3: REVERSE THE SUFFIX
 * Reverse all elements after the breakpoint.
 *
 * Why?
 * The suffix is in descending order before swapping.
 * Reversing it makes the suffix ascending, giving
 * the smallest possible arrangement.
 *
 * STEP 4: HANDLE THE EDGE CASE
 * If no breakpoint is found (ind == -1),
 * the entire array is in descending order.
 *
 * This is already the largest permutation.
 * Reverse the complete array to get the smallest
 * permutation and return.
 *
 *
 * 4. EXAMPLE DRY RUN
 *
 * Input = [1, 3, 5, 4, 2]
 *
 * Step 1: Find breakpoint
 * 3 < 5
 * ind = 1
 *
 * Step 2: Find the next greater element
 * 4 > 3
 * Swap 3 and 4.
 *
 * Array = [1, 4, 5, 3, 2]
 *
 * Step 3: Reverse suffix (index 2 to 4)
 *
 * Final = [1, 4, 2, 3, 5]
 *
 *
 * 5. COMPLEXITY ANALYSIS
 *
 * Time Complexity: O(n)
 * - Finding breakpoint takes O(n).
 * - Finding the next greater element takes O(n).
 * - Reversing the suffix takes O(n).
 *
 * Space Complexity: O(1)
 * - All operations are performed in-place.
 * - Only a few extra variables are used.
 *
 *
 * KEY CONCEPTS:
 * Greedy Algorithm
 * Two Pointers
 * Array Manipulation
 * Lexicographical Ordering
 */
public class Next_Permutation {

    public static void swap(int[] arr , int a, int b){
        int temp = arr[a];
        arr[a] =arr[b];
        arr[b] = temp;
    }

    public  static void reverse(int[] arr, int start, int end){
        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
    public static void nextPermutation(int[] nums) {
        int ind = -1;
        int n = nums.length;
        for(int i =n-2; i>=0;i--){
            if(nums[i]<nums[i+1]){
                ind = i;
                break;
                // TC = O(N)
            }
        }
        if(ind == -1){
            reverse(nums, 0, n - 1);
            return;
        }
        for(int i =n-1; i>ind ; i--){
            if(nums[i]>nums[ind]){
                swap(nums, i, ind);
                break;
                // TC = O(N)
            }
        }

       reverse(nums, ind + 1, n - 1);// TC = O(N)



        // Time Complexity: O(n)  => O(n)+O(n)+O(n) = O(3n) = O(n)
        // Space Complexity: O(1)
        // Array is modified in-place.
        // No extra array or data structure is used.

    }

    public static void main(String[] args) {
        int[] arr = {2,1,5,4,3,0,0};
        nextPermutation(arr);
        System.out.println(Arrays.toString(arr));
    }
}