import java.util.Scanner;

public class PrintNto1 {
    public static void Print(int i,int n){
        if (i>n) {
            return;
        } 
        System.out.println(n);
        Print( 1,n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        Print(1, n);
    }
}
