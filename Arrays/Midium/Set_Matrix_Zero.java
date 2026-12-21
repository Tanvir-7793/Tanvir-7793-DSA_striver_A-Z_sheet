package Arrays.Midium;
/*


Set Matrix Zeroes==
Given an m x n integer matrix matrix, if an element is 0, set its entire row and column to 0's.
You must do it in place.

Example 1:
Input:
int[][] matrix = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
Output: [[1,0,1],[0,0,0],[1,0,1]]

Example 2:
Input:
int[][] matrix = new int[][]{{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
Output: [[0,0,0,0],[0,4,5,0],[0,3,1,0]]

*/
public class Set_Matrix_Zero {

    

    public static void bruteforce(int[][] matrix) {
        boolean flag =false;
        for (int i = 0; i < matrix.length; i++) {
         for (int j = 0; j < matrix[i].length; j++) {
            if (matrix[i][j]==-1) {
                flag =true;
            }
              else if (matrix[i][j]==0) {
                   makeRow(matrix,i);
                   makeCol(matrix,j);
               }
           }
        }
        makeZero(matrix,flag);

        
        // for (int i = 0; i < matrix.length; i++) {

        //     for (int j = 0; j < matrix.length; j++) {
        //         //System.out.print(matrix[i][j]);
        //         matrix[i][j];
        //     }
        //     //System.out.println();

        }

        static void makeRow(int [][]matrix,int i){
        for (int k = 0; k < matrix[i].length; k++) {
            if (matrix[i][k]==0) {
                continue;
            }
            matrix[i][k]=Integer.MIN_VALUE;
        }
    }

    static  void makeCol(int [][] matrix, int j){
        for (int k = 0; k < matrix.length;k++) {
            if (matrix[k][j]==0) {
                continue;
            }
            matrix[k][j]=Integer.MIN_VALUE;
        }
    }

    static void makeZero(int [][] matrix,boolean flag){
        
        
        for (int i = 0; i < matrix.length; i++) {
            
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j]==Integer.MIN_VALUE && flag ) {
                    matrix[i][j]=0;
                }
            }
        }
    }

    
    
    // OPTIMAL SOL=
    public static void better_sol(int[][]matrix,int n,int m){
        int column[] = new int[m];
        int row[] = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j]==0) {
                    row[i]=1;
                    column[j]=1;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (row[i]==1 || column[j]==1) {
                    matrix[i][j]=0;
                }
            }
        }

    }
    public static void main(String[] args) {
        
        int[][] matrix = {     
        //{-1},{2},{3}
    {0, 1, 2, 0},
    {3, 4, 5, 2},
    {1, 3, 1, 5}
 };
 
int n = matrix.length;
int m = matrix[0].length;
// bruteforce(matrix);
better_sol(matrix, n, m);

 //print new matrix
 for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        System.out.print(matrix[i][j]);
    }
    System.out.println();
 }
    }
}