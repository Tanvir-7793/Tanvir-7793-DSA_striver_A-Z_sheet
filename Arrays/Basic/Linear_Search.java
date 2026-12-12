package Arrays.Basic;

import java.util.Scanner;
// EASY
public class Linear_Search {
    public static int linear_search(int []arr, int n, int num){
        
        for (int i = 0; i < n; i++) {
            if (arr[i]==num) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num = sc.nextInt();// no to search.
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(linear_search(arr, n, num));

    }
}
