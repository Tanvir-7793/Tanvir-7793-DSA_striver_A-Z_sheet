import java.util.Scanner;

public class Sum_Of_N_Numbers_by_Parametrise_way {
    static void Print(int i, int sum){
        if (i<1) {
            System.out.println(sum);
            return ;
        }
        Print(i-1, sum+i);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Print(n, 0);
    }
}
