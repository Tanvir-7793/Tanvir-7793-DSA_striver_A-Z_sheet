package Arrays.Basic;
//Que - Find longest subarray that has sum = k 
//IMP
public class Longest_Subarray_With_Sum_K {
    public static int brute_force(int [] array, int k){
        int length = 0;
        for (int i = 0; i < array.length; i++) {
            
            for (int j = i; j < array.length; j++) {
                int sum = 0;
                for (int l = i; l <= j; l++) {
                    sum  += array[l];
                    
                }
                if (sum == k) {
                        length = Math.max(length, j-i+1);
                    }               
            }
        }
        return length;

        // TC = O(n^3)
        // SC = O(1) // no extra space used.
    }


public static int optimal_approach(int[] array, int k) {

    int sum = 0;       // Stores the sum of the current subarray (window)
    int length = 0;    // Stores the maximum length of subarray whose sum = k

    int i = 0;         // Right pointer: used to expand the window
    int j = 0;         // Left pointer: used to shrink the window

    while (i < array.length) {  // Continue until the right pointer reaches the end

        if (sum <= k) {         // If current sum is less than or equal to k,
                                // we can expand the window

            sum = sum + array[i]; // Add the current right element to the sum

            
        }

        while (sum > k && j <= i) { // If sum exceeds k, shrink the window
                                   // by removing elements from the left side

            sum -= array[j];       // Remove the leftmost element from current sum

            j++;                   // Move left pointer forward
        }
        if (sum == k) {       // Check whether the current window sum equals k

                length = Math.max(length, i - j + 1);
                // Calculate current window length (right - left + 1)
                // Update length only if the current window is longer

                i++;              // Move right pointer to include the next element
            }
            else {

                i++;              // Sum is not equal to k, move right pointer forward
            }
    }

    return length;                 // Return the maximum subarray length

    // two pointer/ Sliding Window (Non-negative array)
// TC = O(n)
// SC = O(1)
}

    public static void main(String[] args) {
        int [] array = {1,2,1,3};
        int k = 2 ; // sum;
        //System.out.println(brute_force(array, k));
        System.out.println(optimal_approach(array, k));
    }
}
