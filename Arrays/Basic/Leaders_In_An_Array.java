package Arrays.Basic;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

/*
512. Leaders in an Array
Given an integer array nums, return a list of all the leaders in the array.
A leader in an array is an element whose value is strictly greater than all elements to its right in the given array. The rightmost element is always a leader. The elements in the leader array must appear in the order they appear in the nums array.

Example 1:
Input: nums = [1, 2, 5, 3, 1, 2]

Output: [5, 3, 2]

Explanation:

2 is the rightmost element, 3 is the largest element in the index range [3, 5], 5 is the largest element in the index range [2, 5]

Example 2:
Input: nums = [-3, 4, 5, 1, -4, -5]

Output: [5, 1, -4, -5]

Explanation:

-5 is the rightmost element, -4 is the largest element in the index range [4, 5], 1 is the largest element in the index range [3, 5] and 5 is the largest element in the range [2, 5]

Now Your Turn!
Pick the correct output for the given input
Input: nums = [-3, 4, 5, 1, -30, -10]
[-3, 4, 5]
[5, 1, -30]
[5, 1, -10]
[5, -10, 1]
Still unsure what the problem is asking ?
Let’s go through a few more examples, step by step, to make it clearer.
Constraints:
1 <= nums.length <= 105
-104 <= nums[i] <= 104
*/
public class Leaders_In_An_Array {
    public static ArrayList<Integer> brute_Force(int [] arr, int n){
        ArrayList<Integer> ans = new ArrayList<>();
        
        for (int i = 0; i < arr.length; i++) {
            boolean ok = true;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[j]>arr[i]) {
                    ok = false;
                    break;
                }
            }
            if (ok == true) {
                ans.add(arr[i]);
            }
        }
        return ans;
    }
   public static ArrayList<Integer> optimal(int [] arr, int n){
    ArrayList<Integer> ans = new ArrayList<>();

    int max = Integer.MIN_VALUE;

    for (int i = n-1; i >= 0; i--) {
        if (arr[i]>max) {
            ans.add(arr[i]);
            max = arr[i];
        }
    }
    return ans;
   }
    public static void main(String[] args) {
        int [] arr = {-3, 4, 5, 1, -4, -5};
        int n = arr.length;
        System.out.println(brute_Force(arr, n));
        System.out.println(optimal(arr, n));
    }
}
