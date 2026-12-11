package Arrays.Basic;

import java.util.Arrays;
import java.util.Scanner;

public class Left_Rotate_Array_By_One_Place {
    static int [] rotate_array(int [] array, int n){
        int temp = array[0];
        for (int i = 1; i < n; i++) {
            array[i-1]= array[i];
        }
        array[n-1] = temp;

        return array;
    }
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int q = sc.nextInt();

        // This loop is for taking the no of queries from user. it act like a "test cases".
        while (q>0) {
            int n = sc.nextInt();
            int [] array = new int[n];
            for (int i = 0; i < n; i++) {
                array[i] = sc.nextInt();
            }
            q--;

            int temp = array[0];
        for (int i = 1; i < n; i++) {
            array[i-1]= array[i];
        }
        array[n-1] = temp;

            System.out.println(array); // Java does not print the array like this either we need to use Arrays.tostring method or for loop.
            System.out.println(Arrays.toString(array));
        }

        
    }
}
