package MathsForDSA;

import static java.lang.Math.sqrt;



/*
Print all Divisors of a number

Problem statement
Given an integer ‘N’, your task is to write a program that returns all the divisors of ‘N’ in ascending order.

For example:
'N' = 5.
The divisors of 5 are 1, 5.


*/
public class NoOfDivisors {

    public static void  PrintDivisor(int n){
       
        for (int i = 1; i <= n; i++) {
            if(n%i==0) {
                System.out.println(i);
            }
        }
    }


    /* 
    Time complexity of above problem is 
    Operation	        Number of times
  Initialize i = 1       	1
  Check i <= n           	N + 1(here one means one extra last check of woring condition)
  Increment i++	            N
  Check n % i == 0       	N

  Total TIME COMPLEXTITY is = \[
T(N)=1+(N+1)+N+N,
T(N)=3N+2
means T(N) = O(N).
    But I want to solve this problem by less TIME COMPLEXITY
    so this same proble can be solved by Squareroot(N) becase after Sqaure root of N its repition the same valuse again 
    */

    public static void PrintDivision1(int n){
        for (int i = 1; i <= sqrt(n); i++) {
            if (n%i==0) {
                System.err.println(i);
                if (n/i!=i) {
                    /*
                    this condition for not printing the no double times like 
                    if n is 36 then 36/6 = 6 
                    also in outer loop 6 is include sqrt(36)=6
                     */
                    System.out.println(n/i);
                }
            }
        }
    }
    public static void main(String[] args) {
        PrintDivisor(5);
        System.out.println("*** FOR O(SQRT(N)) TIME COMPLEXITY ***");
        //PrintDivision1(5);
        PrintDivision1(15);
    }
}
