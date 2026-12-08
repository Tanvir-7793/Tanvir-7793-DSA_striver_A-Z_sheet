package MathsForDSA;

import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
         * We use this loop because the problem asks us to calculate the GCD of multiple
         * pairs of numbers, where T tells us how many test cases we need to process.
         * 
         * Let's understand it step by step.
         * 1. What does T mean?
         * int T = sc.nextInt();
         * 
         * 
         * T stores the number of test cases entered by the user.
         * 
         * For example, suppose the input is:
         * 3
         * 12 18
         * 20 30
         * 15 25
         * 
         * 
         * Here, T = 3, which means we have 3 pairs of numbers to process.
         * 2. Why do we use this for loop?
         * for (int t = 0; t < T; t++) {
         * int x = sc.nextInt();
         * int y = sc.nextInt();
         * }
         * 
         * 
         * Let's break it down:
         * Code Meaning
         * int t = 0 Start counting from 0
         * t < T Continue until all test cases are processed
         * t++ Increase the counter by 1 after each test case
         * int x = sc.nextInt() Read the first number
         * int y = sc.nextInt() Read the second number
         */
        		int T = sc.nextInt();
for(int t = 0; t < T; t++) {
    int x = sc.nextInt();
    int y = sc.nextInt();
    // GCD logic here
	// int gcd =1;

	// 	for(int i=1; i<= Math.min(x,y);i++){
    //        if(x%i==0 && y%i==0){
	// 		   gcd= Math.max(gcd,i);
	// 	   }
	// 	}
	// 	System.out.println(gcd);

		
        


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

            //************************************BEST APROACH BY EUCLIDEAN ALGO***************************************************** */
        while (x>0 && y>0) {
            if (x>y) {
                x=x%y;
            }
            else{
                y=y%x;
            }
            
        }
        if (x==0) {
            System.out.println(y);
        }
        else{
            System.out.println(x);
        }

        }


        
    }
}
