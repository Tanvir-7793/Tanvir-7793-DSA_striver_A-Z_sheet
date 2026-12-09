package Hashing;

import java.util.Scanner;
// Que- no of times  element occcured in an array By using hashing

public class No_Of_Occurance_In_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // lenth of array

        int [] array = new int[n];
        for (int i = 0; i < n; i++) {// assing elemnets to each element of array
            array[i] = sc.nextInt();
        }

        //Precompute
        int[] hash = new int[13];
        for (int i = 0; i < n; i++) {
            hash[array[i]] +=1;
            // hash[array[i]]= hash[array[i]]+ 1
            // ex- hash[array[2]] = hash[array[2]]+1;
        }

        //after this pre computation hash array will created like 
        //[0,2,2,1,0,0,0,0,0,0,0,0,0]
        //  for the input 

        
        int q = sc.nextInt(); // taking no of queris we want to add
        // it is act as like how many int  we want to check at a time 
        // it act as a test cases also
        while (q>=1) {
            int number; 
            number = sc.nextInt();
            //Fetch
            System.out.println(hash[number]);
            q--;
        }


    }
}
