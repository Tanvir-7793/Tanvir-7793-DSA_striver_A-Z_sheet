package MathsForDSA;
/*
A palindrome number reads the same forward and backward (like 121 or 2002).
 Here is how to check for one using math without converting to a string.
*/

public class PlandromNumberCheck {
    static boolean checkPalandrom(int n){
        if (n<0) {
            return  false;
        }

        int reverseNumber =0;
        int OrignalNo= n;
        while (n>0) {
           int  last_digit = n%10;
            reverseNumber = (reverseNumber*10) + last_digit;
            n = n/10;

        }
        return reverseNumber== OrignalNo;
    }

    public static void main(String[] args) {
        System.out.println(checkPalandrom(121));
        System.out.println(checkPalandrom(123));
    }
}
