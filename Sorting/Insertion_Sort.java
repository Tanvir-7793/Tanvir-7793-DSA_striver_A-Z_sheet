package Sorting;
// Selection Sort Implementation
// for detailed notes see "Insertion_Sort_Notes.md"
import java.util.Scanner;

public class Insertion_Sort {

    static int[] insertion_sort(int[] array, int n){
        for (int i =0; i <n; i++) {
            int j=i;
            while (j>0 && array[j-1]>array[j]) { 
                    int temp = array[j-1];
                  array[j-1] =array[j];
                    array[j]= temp;
                j--;
            }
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

        // Call the Insertion  sort function and store it in an array
        int[] sorted_arr= insertion_sort(Orignal_Array, n);

        // print the sorted array
        for (int i = 0; i < sorted_arr.length; i++) {
            System.out.println(sorted_arr[i]);
        }
    }
}

