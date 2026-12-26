package Arrays.Advance.Pascal_Traingle;
/*
FOR PASCAL TRINGLE THEORY PLEASE READ NOTES.
Que - Find the element in Pascal Tringle by using ROw and column index

*/
public class Find_Element_In_Pascal_Triangle {
    public static int NcR(int n,int r){
        int ans =1;
        for (int i = 0; i < r; i++) {
            ans = ans * (n-i);
            ans = ans / (i+1);
        }
        return ans;
    }
    public static void main(String[] args) {
        int rowIndex = 5;
        int colIndex = 3;
        //ans =6
        int ans =NcR(rowIndex-1,colIndex-1);
        System.out.println(ans);
    }
}
