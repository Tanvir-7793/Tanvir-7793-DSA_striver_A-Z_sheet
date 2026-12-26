package Arrays.Advance.Pascal_Traingle;
/*
Que - Print the row of the Pascal Traingle 
*/
public class Print_Row {
    public static void main(String[] args) {
        int n = 6; //6th row
        int ans =1;
        System.out.println(ans);

        for (int i = 1; i < n; i++) {
            ans = ans * (n-i);
            ans = ans / i;
            System.out.println(ans);
        }
    }
}
