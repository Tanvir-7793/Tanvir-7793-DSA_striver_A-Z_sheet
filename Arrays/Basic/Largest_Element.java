package Arrays.Basic;

import java.util.Scanner;

public class Largest_Element {
    
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);

		
		int q = sc.nextInt(); // for the test cases
		
		while(q>0){
		int n = sc.nextInt();
		int [] array = new int[n];
		for(int i =0; i<n;i++){
		    array[i]= sc.nextInt();
		}
		q--;
	   
		
		int max = array[0];
		for (int i=1;i<n;i++ ) {
        if (array[i]> max) {
            max = array[i];
        }
        
	}
		
	System.out.println(max);
		}
	}
}
