import java.util.Scanner;

public class Print1toN_By_Backtracking {
    static void Print(int i,int n){
        if (i<1) {
            return ;
        }
        Print(i-1,n);
        System.out.println(i);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        Print(n, n);
    }
}
