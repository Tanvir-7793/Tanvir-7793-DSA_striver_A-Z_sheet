public class Sum_Of_N_Numbers_by_Functional_way {
    static int  PrintSum(int n){
        if (n<1) {
            return 0;
        }

        return  (n + PrintSum(n-1));
    }

    public static void main(String[] args) {
        int n = 3;
        int sum = PrintSum(n);
        System.out.println(sum);
    }
}