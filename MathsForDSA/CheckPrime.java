package MathsForDSA;
/*
Problem statement
Write a Program to check whether the given number N is prime or not.

For a given number N check if it is prime or not. A prime number is a number that is only divisible by 1 and itself.
Detailed explanation ( Input/output format, Notes, Images )
Constraints :
0 <= N <= 10,000
Sample Input 1 :
5
Sample Output 1 :
true
Sample Input 2 :
10
Sample Output 2 :
false
Explanation of Input 2:
10 has 2 factors 2, 5.

*/
import java.util.Scanner;

public class CheckPrime {
    	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
			int count = 0;
		for(int i=1; i<= Math.sqrt(n);i++){
			if(n%i==0){
				count++;
				if((n/i)!=i){
					count++;
				}
			}
		
	}
	System.out.println(count==2);

		}
}
