package Arrays.Midium;
// IMP AND INTERESTING QUE. 
// NEW CONCEPT - 3 POINTER & DNF
import java.util.Arrays;

public class Sort_Array_Of_Zeros_Ones_Twos {
    public static int [] brute_force_approach(int array[]){
        // BY USING MERGE SORT

        //TIME COMPLEXITY IS O(NlogN).
        return array;
    }

    public static int [] better_approach(int[] array){
        int count_zero = 0;
        int count_one = 0;
        int count_two = 0;
        // count no of zeros ones and 2s
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                count_zero ++;
            }
            else if (array[i] == 1) {
                count_one ++;
            }
            else{
                count_two++;
            }
        }
        //O(N)

        // reassign new numbers to the array according to count 
        for (int i = 0; i < count_zero; i++) {
            array[i] =0;
        }
        for (int i = count_one; i < count_zero + count_one; i++) {
            array[i] = 1;
        }
        for (int i = count_zero + count_one; i < array.length; i++) {
            array[i]= 2;
        }
        return array;
        // O(N)


        //TC - O(2N) 
    }

    public static int[] optimal(int array[]){
         /*
        Duntch National Falg Algo (DNF)
        it uses 3 ponter - 
        1. low 
        2. mid 
        3. high

        where -
        [0-low-1] = 0's
        [low-mid-1] = 1's
        [mid-high] = unsorted array ( we have to solve)
        [high-n-1] = 2's
        */
        // FOR BETTER EXPLANATION AND UNDERSTANDING SEE HANDWRITTEN NOTES ON TANVIR

        int low = 0;
        int mid = 0;
        int high = array.length-1;

        for (int i = 0; i < array.length; i++) {
           if (array[mid]==0) {
            swap(array, mid, low);
            low++;
            mid++;
           } 
           else if (array[mid] == 1) {
            mid++;
           }
           else if (array[mid]==2) {
            swap(array, mid, high);
            high--;
           }
        }

        return array;

        //Time Complexity = O(N)
        // Space Complexity = O(1)
    }
    public static void swap(int array[], int a, int b){
        int temp = array[a];
        array[a]= array[b];
        array[b] = temp;
        
        
    }
    public static void main(String[] args) {
        int [] array = {0,1,2,0,1,2,1,0,0,0,1};
        //System.out.println(Arrays.toString(better_approach(array)));
        System.out.println(Arrays.toString(optimal(array)));
    }


}
