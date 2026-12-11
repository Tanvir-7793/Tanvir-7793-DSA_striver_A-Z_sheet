package Arrays.Basic;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Left_Rotate_Array_By_D_Place {
    public static void left_rotate_array(int [] array, int n, int d){
        
        int [] result = new int[n];//int [] result= new array to store the shifted array. And int []array orignal array.

        /* 
        for shifting {1,2 to the end of the array}
        [0, 0, 0, 0, 0, 1, 2]
        Move first D elements to the end
        - Executes d times.
        - Time complexity: O(d).
        */
        for (int i = 0; i < d; i++) {
            result[n-d+i] = array[i];
        }



        /* 
       for shifting the elements by -d at left side
        [3, 4, 5, 6, 7, 0, 0]
        Move remaining elements to the left
        - Executes n-d times.
        - Time complexity: O(n-d).
         */
        for (int i = d; i < n; i++) {
            result[i-d] = array[i]; 
        }
        
        System.out.println(Arrays.toString(result));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();

        while (q>0) {
            int n = sc.nextInt(); // array size
            int d = sc.nextInt(); // d = by how much rotate the array.
            int [] array = new int[n];
            
            d = d%n;  // condition to tackele if d>n.
            q-- ;

            //taking each elements of array from user.
            for (int i = 0; i < n; i++) {
                array[i] = sc.nextInt();
            }

            //System.out.println(Arrays.toString(left_rotate_array(array, n, d)));
            left_rotate_array(array, n, d);

            

            
        }

        
    }

}
// Combined time complexity:
// O(d)+O(n-d)
// = O(n)
