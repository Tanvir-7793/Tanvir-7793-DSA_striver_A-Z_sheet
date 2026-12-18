package Arrays.Basic.RearrangeArray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 Que - Rearrange the array in alternating positive and negative iteams.
Verity 2 = no of posite and negative elements are NOT equal.
arr[] = {1,2,-4,-5,3,6}
ans [] = {-4,1,-5,2,3,6}
 */
public class Rearrange_Array_Verient_2 {

    public static int [] rearrange(int[] arr) {
        // Write you code here
        
       ArrayList<Integer> post = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        int postive=0;
        int negative =0;
        int n = arr.length;
        for(int i =0;i<n; i++){
            if(arr[i]< 0){
                neg.add(arr[i]);
            }
            else{
                post.add(arr[i]);
            }
        }
int x =Math.min(neg.size(),post.size());
        for(int i=0; i<x;i++){
            arr[i*2] = neg.get(i);
            arr[i*2+1] = post.get(i);
        }
        
        for(int i=x*2;i<arr.length;i++){
            if(post.size()>neg.size()){
              arr[i] = post.get(x); 
              x++;
            }
            else{
                arr[i] = neg.get(x);
                x++;
            }
        }
        return arr;
    
    }

    public static void main(String[] args) {
        int [] arr = {1,2,-4,-5,3,6};
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int[] arr = new int[n];
        // for (int i = 0; i < n; i++) {
        //     arr[i] = sc.nextInt();
        // }
        System.out.println(Arrays.toString(rearrange(arr)));
    }
}