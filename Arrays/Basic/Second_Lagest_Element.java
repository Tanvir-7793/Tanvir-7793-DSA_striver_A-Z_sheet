package Arrays.Basic;

import java.util.Scanner;

//IMP
//Striver a-z
public class Second_Lagest_Element {
    //WORST CASE APPROCH--------
    public static  void wort_case(){
        // Best / worst approch 
        // using largest element aparoch---
        int arr[] = {9,4,12,1,3,4,7}; // largest is 12 and second lagest is 7

        // FOR LARGEST ELEMENT--
        int Largest_Element= arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > Largest_Element) {
                Largest_Element = arr[i];
            }
        }


        int Second_Lagest_Element = -1; //asume second large element is -1 .
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>Second_Lagest_Element && arr[i]!=Largest_Element) {// we want current value is greater than Second larget and also same time it is not eqal to the largest value
                Second_Lagest_Element = arr[i];
            }
        }
        System.out.println(Second_Lagest_Element);
    }

    //OPTIMAL APPROCH -------

    public static int optimal(int []arr, int n){
        int largest = arr[0];
    int s_largest= -1;
    for(int i =1; i<n;i++){
        if (arr[i]> largest){
            s_largest = largest;
            largest = arr[i];
        } 
        else if(arr[i]< largest && arr[i] > s_largest){
            s_largest = arr[i];
        }
    }
    return s_largest;
    }

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            // CALLING WORST SOLUTION FUNCTION--
           // wort_case();

            // CALLING OPTIMAL SOLUTION FUNCTION--
            int s_largest= optimal(a, n);
            System.out.println(s_largest);
        }
        
    }
}
