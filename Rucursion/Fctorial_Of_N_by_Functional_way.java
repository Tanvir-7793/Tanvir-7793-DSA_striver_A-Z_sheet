public class Fctorial_Of_N_by_Functional_way {
    static int PrintFactorial(int n){
        if (n==1) {
            return 1;
        }

        return n*PrintFactorial(n-1);
    }
    public static void main(String[] args) {
        int n =3;
        int Factorial = PrintFactorial(n);
        System.out.println(Factorial);
    }
}
