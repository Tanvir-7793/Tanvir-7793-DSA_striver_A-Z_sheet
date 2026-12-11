package Sorting;

public class Quick_Sort {

    public static void quick_sort(int[] array, int l, int h) {
        // 1. Base case: stop when subarray has 1 or 0 elements
        if (l < h) {
            int j = partition(array, l, h);
            
            // 2. Recursively sort elements before and after partition
            quick_sort(array, l, j - 1);
            quick_sort(array, j + 1, h);
        }
    }

    private static int partition(int[] array, int l, int h) {
        int pivot = array[l]; // 3. Store the VALUE, not the index
        int i = l + 1;        // Start right after pivot
        int j = h;            // Start at the exact end

        while (i <= j) {
            // 4. Check bounds (i <= h) to prevent ArrayIndexOutOfBoundsException
            while (i <= h && array[i] <= pivot) {
                i++;
            }
            while (j >= l + 1 && array[j] > pivot) {
                j--;
            }

            if (i < j) {
                swap(array, i, j);
            }
        }

        // 5. Swap pivot into its final sorted position OUTSIDE the while loop
        swap(array, l, j);
        return j; // Return the pivot's new index
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {
        int[] array = {4, 6, 1, 10, 3, 5, 18};
        int n = array.length;

        quick_sort(array, 0, n - 1);

        for (int num : array) {
            System.out.println(num);
        }
    }
}

