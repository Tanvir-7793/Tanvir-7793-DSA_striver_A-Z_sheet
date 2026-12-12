package Arrays.Basic;
 /*
     Que - RIGHT rotate array by ONE / by 'D'
     arr =   [1,2,3,4,5,6,7]
     result = [7,1,2,3,4,5,6]
 */

import java.util.Arrays;
import java.util.Scanner;

class Right_Rotate_Array_By_One_Place {

    public static void right_rotate(int [] array, int n){
        int [] result = new int[n];
        // result = [0,0,0,0,0,0,0]
        int d = 1;

        //To change the postion of last one (d) element to staring of new array(result)
        // result = [7,0,0,0,0,0,0]
        for (int i = 0; i <d ; i++) {
            result[i]= array[n-d+i];
        }

        //To shift remainimg elements by d to RIGHT SIDE
        // result = [7,1,2,3,4,5,6]
        for (int i = d; i <n; i++) {
            result[i]= array[i-d];
        }

        System.out.println(Arrays.toString(result));
    }
    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        int n = sc.nextInt();
        int [] array = new  int[n];

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        right_rotate(array, n);
    }
    
}