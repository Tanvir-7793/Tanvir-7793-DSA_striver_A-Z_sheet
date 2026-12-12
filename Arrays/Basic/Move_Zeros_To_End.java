package Arrays.Basic;
/*
QUE - Move all ZEROS to the END of the array.
arr = [1,0,3,6,0,4,7,0,5]
result = [1,3,6,4,7,5,0,0,0]
for proper notes refer notebook notes of page no - 2 (notebook3)
*/

import java.util.Arrays;
import java.util.Scanner;

public class Move_Zeros_To_End {
    static void swap(int[] arr, int i, int j) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
   }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr []= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        //First find the firts zero element in array and assign it to j.
        int j = -1;
        for (int i = 0; i <n; i++) {
            if (arr[i]==0) {
                j = i;
                break;
            }
        }

        // now iterate the loop from next to the first elemnts to n. (j+1 to n) & swap the (arr[i], arr[j] ) if arr[i]=0.    and increse j by 1(j++)
        for (int i = j+1; i < n; i++) {
            if (arr[i]!= 0) {
                swap(arr,i,j);
                j++;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
