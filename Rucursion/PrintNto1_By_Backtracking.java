import java.util.Scanner;

public class PrintNto1_By_Backtracking {
    static void Print(int i,int n){
        if (i>n) {
            return;
        }
        Print(i+1, n); 
        System.out.println(i);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Print(1, n);
    }
}
