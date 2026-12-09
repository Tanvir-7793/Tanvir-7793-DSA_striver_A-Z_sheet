package Hashing;

import java.util.Scanner;

// Que Find how many times a character appears in the String.
public class No_Of_Occurance_In_String {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        //Precomputation- (Hashing)
        int hash[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i)- 'a']= hash[s.charAt(i)- 'a'] +1;
            //It uses ASCCI value 
            // any character from a to z - char 'a' is becomes index value in hash from 0
            // ex- hash of 'f' is  'f'-'a'= 5(index in the hash);
        }

        int q = sc.nextInt(); // taking no of queris we want to add
        // it is act as like how many char we want to check at a time 
        // it act as a test cases also
        while (q>=1) {
            
            char ch = sc.next().charAt(0);// there is no method like s.nextChar to take input as a charactor so we use sc.next().charAt(0).
            //Fetch
            System.out.println(hash[ch-'a']);
            q--;
        }
    }
}
