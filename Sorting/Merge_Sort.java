package Sorting;
// Merge sort - Divide and quanqer.
import java.util.*;

public class Merge_Sort {

    //merge the array with comparing the elements....
  static void merge(int[] array, int start, int mid, int end){
        List <Integer> temp = new ArrayList<>();
        // we are not using the array here because array need initalization so thats way we using "arraylist"

        int i = start, j=mid+1;

        while (i<=mid && j<=end) {
            if (array[i] <= array[j]) {
                temp.add(array[i]);
                i++;
            }
            else{
                temp.add(array[j]);
                j++;
            }
        }

        while (i<=mid) {
            temp.add(array[i]);
                i++;
        }

        while (j<= end) {
            temp.add(array[j]);
                j++;
        }

        for (int idx = 0; idx < temp.size(); idx++) {
            array[idx+start] = temp.get(idx);
        }
    }

    // Divide the array 
    static void merge_sort(int []array, int start, int end){
        if (start<end) {
            int mid = start + (end-start)/2;

            merge_sort(array, start, mid); // left half
            merge_sort(array, mid+1, end); //right half

            merge(array ,start,mid,end);
        }
    }
    public static void main(String[] args) {
        int[] array = {2,3,25,4,2,1,3};
        merge_sort(array,0,array.length-1);

        for (int i : array) {
            System.out.println(i);
        }
    }
}
