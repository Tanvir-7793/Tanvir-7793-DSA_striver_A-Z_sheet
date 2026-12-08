import java.util.Scanner;

public class Print1toN {
    public static void Print(int i, int n){
        if (n<i) {
            return;
        }
        System.out.println(i);
        Print(i+1,n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Print(1, n);
    }
}
