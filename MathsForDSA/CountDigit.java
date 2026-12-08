package MathsForDSA;
import java.util.* ;
import java.io.*; 
import static java.lang.Math.log10;

public class CountDigit {
    static int countDigit(long x) {
        // Write your code here.
    //Method 1
    //
    // int count =0;
    // int Last_digit;
    // while(x>0){
    //     Last_digit = x%10;
    //     count++;
    //      x = x / 10;
    // }

    //Method 2
    int count =(int) (Math.log10(x) +1);
    return count;
        
    }
    public static void main(String[] args) {
        
        System.out.println(countDigit(89));
    }
}