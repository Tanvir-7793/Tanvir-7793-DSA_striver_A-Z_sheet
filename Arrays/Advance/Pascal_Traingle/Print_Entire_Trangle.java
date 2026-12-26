package Arrays.Advance.Pascal_Traingle;

import java.util.ArrayList;
import java.util.List;

/*

Que - Print pascal traingle , no of row is given
*/
public class Print_Entire_Trangle {
    public static List<Integer> Print_Row(int row){
         long ans =1;
         List <Integer> ansRow = new ArrayList<>();
         ansRow.add(1);

         for (int col = 1; col < row ; col++) {
            ans = ans * (row-col);
            ans = ans/col;
            ansRow.add((int)ans);

         }
         return ansRow;
    }
    public static void main(String[] args) {
        int N = 6;// how many row we want to print
        List< List <Integer> > ans = new ArrayList<>();
        for (int i = 1; i <= N; i++) {
            ans.add(Print_Row(i));
        }
        System.out.println(ans);

    }
}
