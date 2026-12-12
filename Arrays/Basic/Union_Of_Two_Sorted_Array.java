package Arrays.Basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Union_Of_Two_Sorted_Array {
    public static ArrayList<Integer> brut_force_method(int[] arr1, int [] arr2){
        HashSet <Integer> set = new HashSet<>();

        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for (int i = 0; i < arr2.length; i++) {
            set.add(arr2[i]);
        }

        //Copy Set into an ArrayList
        ArrayList<Integer> union = new ArrayList<>(set);
        return union;
    }

    public static ArrayList<Integer> optimal_method(int[] arr1, int [] arr2){
        // two pointer
        int i= 0;
        int j = 0;
        ArrayList <Integer> union = new  ArrayList<>();
        while (i<arr1.length && j<arr2.length) {
            if (arr1[i]<= arr2[j]) {
                if (union.size()==0 || union.get(i-1) != arr1[i]) {
                    union.add(arr1[i]);
                }
                i++;
            }
            else{
                    if (union.size()==0 || union.get(i-1) != arr2[j]) {
                    union.add(arr2[j]);
                }
                j++;
                }
        }
        while (j<arr2.length) {
            if (union.size()==0 || union.get(i-1) != arr2[j]) {
                    union.add(arr2[j]);
                }
                j++;
        }

        while (i< arr1.length) {
            if (union.size()==0 || union.get(i-1) != arr1[i]) {
                    union.add(arr1[i]);
                }
                i++;
        }
        
        
        return union;
    }
    public static void main(String[] args) {
        int [] arr1 = {1,2,3,4,5,6};
        int [] arr2 = {4,5,6,7,9,9};
        //System.out.println(brut_force_method(arr1, arr2));
        System.out.println(optimal_method(arr1, arr2));
    }
}
