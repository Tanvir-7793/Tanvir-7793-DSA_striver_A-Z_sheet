import java.util.*;

public class ProblemsOnRecursion {
    void printNumbers(int i, int n){
        if(i>n) {
            return;
        }
        System.out.println(i);
        printNumbers(i+1, n); 
    }



    public static void main(String[] args) {
        ProblemsOnRecursion obj = new ProblemsOnRecursion();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        obj.printNumbers(1, n);
    }
}
