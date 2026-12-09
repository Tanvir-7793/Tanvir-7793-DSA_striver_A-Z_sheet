package Sorting;
// Selection Sort Implementation
// for detailed notes see "Bubble_Sort_Notes.md"

import java.util.Scanner;

public class Bubble_Sort {

    static int[] bubble_sort(int[] array, int n){
        for (int i = n-1; i >= 0; i--) {
            for (int j = 0; j < i; j++) {
                if (array[j]>array[j+1]) {
                    int temp = array[j+1];
                  array[j+1] =array[j];
                    array[j]= temp;
                }
            }
        }




        return array;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // taking array input from user
        int n = sc.nextInt(); //size of ay array.
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i]= sc.nextInt();
        }

        array = bubble_sort(array, n);
        //Output
        for (int i = 0; i < n; i++) {
           System.out.println(array[i]); 
        }
    }

}
