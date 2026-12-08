public class Fctorial_Of_N_by_Parameterise_way  {

    static void PrintFactorial(int n, int fact) {

        if (n == 0) {
            System.out.println(fact);
            return;
        }

        PrintFactorial(n - 1, fact * n);
    }

    public static void main(String[] args) {

        int n = 5;

        PrintFactorial(n, 1);
    }
}