package Hashing;
//Que - Find the highest Frequency elemnet in an array by using Hashing

import java.util.Scanner;

public class Find_Highest_Freq_Element {
    
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int size_of_array = sc.nextInt();
    //Taking input the element of an array.
     int [] array = new int[size_of_array];
        for (int i = 0; i < size_of_array; i++) {// assing elemnets to each element of array
            array[i] = sc.nextInt();
        }

    //precomputing - storing elemnets in hashtable (hashing)
        int [] hash = new int[20];
        // {0,0,0,0,.......0}
        int Highest_Freq_Element =0;
        for (int i = 0; i < size_of_array; i++) {
            hash[array[i]] = hash[array[i]] +1;
            
        }
    
    // for checking the hash array for max element - because ash stores the no of frequency of each elemnt.
        int max = hash[0]; // assume thate first element of hash is max
        for (int i = 0; i < size_of_array; i++) {
            if (hash[i]>max) {
                max=hash[i];
                Highest_Freq_Element = i;
            }
         
        }
            System.out.println("Highest Frequency Element is: " + Highest_Freq_Element);

        System.out.println("Frequency is: " + max);
    }
}
