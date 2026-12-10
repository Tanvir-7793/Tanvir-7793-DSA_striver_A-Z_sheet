package Arrays.Basic;

import java.util.Scanner;

public class Check_If_Array_Is_Sorted {

    public static boolean if_array_sorted(int [] array, int n){
        
        for (int i = 1; i < n; i++) {
            if (array[i-1] <= array[i]) {
                
            }
            else {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int n = sc.nextInt();
        int array[] = new  int[n];
        for (int i = 0; i < array.length; i++) {
            array[i]= sc.nextInt();
        }

        System.out.println(if_array_sorted(array, n));
        
        // 2 3 4 5 6 
        // 5 2 3 4 2
        // int temp = array[1];
        // for (int i = 0; i < array.length; i++) {
        //     if (array[i]<=temp) {
        //         temp= array[i+1];
        //     }
        // }
    }
}
