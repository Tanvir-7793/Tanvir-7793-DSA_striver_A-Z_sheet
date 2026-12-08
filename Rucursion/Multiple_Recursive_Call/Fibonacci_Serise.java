package Multiple_Recursive_Call;

import java.util.Scanner;

public class Fibonacci_Serise {
    static int Fibonacci(int n){
        if (n<=1) {
            return n;
        }
        int last = Fibonacci(n-1);
        int sec_last = Fibonacci(n-2);
        return last + sec_last;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = Fibonacci(n);
        System.out.println(result);
    }
}
