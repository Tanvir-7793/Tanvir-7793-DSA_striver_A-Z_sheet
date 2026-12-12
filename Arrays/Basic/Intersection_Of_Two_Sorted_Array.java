package Arrays.Basic;

import java.util.ArrayList;
import java.util.HashSet;

public class Intersection_Of_Two_Sorted_Array {
    public static HashSet <Integer> brut_force_method(int[] arr1, int [] arr2){
        int i=0;
        int j=0;
         HashSet <Integer> intersection = new  HashSet<>();
        // while (i<arr1.length && j<arr2.length) {
        //     if (arr1[i] == arr2[j]) {
        //         intersection.add(arr1[i]);
        //     }
        // }
        for (int k = 0; k < arr1.length; k++) {
            for (int k2 = 0; k2 < arr2.length; k2++) {
                if (arr1[k]==arr2[k2]) {
                    intersection.add(arr1[k]);
                }
            }
        }
        return intersection;
    }

    public static ArrayList <Integer> optimal_method(int[] arr1, int [] arr2){
        ArrayList <Integer> intersection = new ArrayList<>();
        int i =0;
        int j=0;
        
        while (i<arr1.length && j<arr2.length ) {
             if (arr1[i] < arr2[j]) {
            i++;
        }

        else if (arr1[i] > arr2[j]) {
            j++;
        }
            else {
                //iska matlab dono element equal hai = arr1[i]=arr2[b]
                //us same element ko intersection me add karne se pehle wo intersection me hai ki nahi dekhna padega kuke same elements ko intesection me add nahi karna hai isliye =>
                if (intersection.isEmpty() ||intersection.get(intersection.size()-1)!= arr2[j]) {
                    //iskamatlab wo same element intersection me nahi hai.
                    intersection.add(arr2[j]);// add that element in intersection.
                    i++;
                     j++;
                }
                
            }
        }
        return intersection;
    }
    public static void main(String[] args) {
        int [] arr1 = {1,2,3,4,5,6};
        int [] arr2 = {4,5,6,7,9,9};
        //System.out.println(brut_force_method(arr1, arr2));
        System.out.println(optimal_method(arr1, arr2));


    }
}
