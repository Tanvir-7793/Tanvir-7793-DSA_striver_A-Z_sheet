package MathsForDSA;

public class ReverseNumber {
    public static long reverseNumber(long n) {
		// Write your code here
		 long reverseNumber =0;
		while(n>0){
			int last_digit =(int) n%10;
			reverseNumber = (reverseNumber *10) + last_digit;
			n = n/10;
		}
		return reverseNumber;
	}
    public static void main(String[] args) {
        System.out.println(reverseNumber(445411000));
    }
}
