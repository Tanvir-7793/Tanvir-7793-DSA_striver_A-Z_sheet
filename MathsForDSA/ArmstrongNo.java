package MathsForDSA;
/*
An Armstrong number (also called a narcissistic number) is
equal to the sum of its own digits each raised to the power of 
the total number of digits (for example, 153 = 1³ + 5³ + 3³).

Logic

1. Count how many digits (k) are in the number.
2. Extract each digit using num % 10.
3. Raise each digit to the power of k and add it to a running sum.
4. Remove the last digit using integer division (num // 10 or num / 10).
5. Compare the final sum to the original number.

*/

import static java.lang.Math.log10;

public class ArmstrongNo {
    static boolean checkArmstrongNo(int n){

        if (n < 0) return false;
        
       int  OriginalNo = n;
       int sum =0;
       int count =(int) (Math.log10(n) +1);
       
       while (n>0) {
        int last_digit = n%10;

        sum += Math.pow(last_digit, count); // ✅ Base is last_digit, exponent is count

        n = n/10;
       }
        return sum == OriginalNo;
    }
    public static void main(String[] args) {
        System.out.println(checkArmstrongNo(1634));
        System.out.println(checkArmstrongNo(134));
        System.out.println(checkArmstrongNo(371));
    }
}
