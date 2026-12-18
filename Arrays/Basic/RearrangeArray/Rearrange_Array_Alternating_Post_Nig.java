
package Arrays.Basic.RearrangeArray;
/*
Que - Rearrange the array in alternating positive and negative iteams.
Verity 1 = no of posite and negative elements are equal.
arr[] = {3,1,-2,-5,2,-4}
ans [] = {3,-2,1,-5,2,-4}

 */
import java.util.Arrays;

public class Rearrange_Array_Alternating_Post_Nig {

    public static void brute_force(int[] array, int n) {

        int[] post = new int[n/2];
        int[] nig = new int[n/2];

        int posIndex = 0;
        int negIndex = 0;

        // Step 1: Separate positive and negative elements
        for (int i = 0; i < n; i++) {

            if (array[i] > 0) {
                post[posIndex++] = array[i];
            } else {
                nig[negIndex++] = array[i];
            }
        }

        // Step 2: Rearrange alternately
        for (int i = 0; i < n/2; i++) {

            array[2*i] = post[i];
            array[2*i+1] = nig[i];

        }

        System.out.println(Arrays.toString(array));
    }

    public static void main(String[] args) {

        int arr[] = {3, 1, -2, -5, 2, -4};

        brute_force(arr, arr.length);
    }
}
