package Sorting;

import java.util.Scanner;

// Selection Sort Implementation
// for detailed notes see "Selection_Sort_Notes.md" file
public class Selection_Sort {
    static int[] selection_sort(int [] array, int n){
        for (int i = 0; i < array.length; i++) {
            int min = i;//assume the first element is small
            for (int j = i; j < array.length; j++) {
                if (array[j]<array[min]) {
                    min= j;
                }
            }

            // swap logic
            int temp = array[i];
            array[i]=array[min];
            array[min]= temp;

        }
        return array;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();// Size of an array
        int [] Orignal_Array = new int[n];

        // Take input of all elements of array
        for (int i = 0; i < Orignal_Array.length; i++) {
            Orignal_Array[i] = sc.nextInt();
        }

        // Call the Selection sort function and store it in an array
        int[] sorted_arr= selection_sort(Orignal_Array, n);

        // print the forted array
        for (int i = 0; i < sorted_arr.length; i++) {
            System.out.println(sorted_arr[i]);
        }
    }
}
