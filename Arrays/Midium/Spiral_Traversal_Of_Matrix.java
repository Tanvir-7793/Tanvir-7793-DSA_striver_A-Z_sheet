package Arrays.Midium;
//Oue - Print an matrix in spiral order...
// it has only optimal sol
// for more explanation about que ckeck notes...
public class Spiral_Traversal_Of_Matrix {
    public static void main(String[] args) {
        // int[][] matrix = {
        //     {1,2,3,4,5},
        //     {17,18,19,20,6},
        //     {16,25,26,21,7},
        //     {15,24,23,22,8},
        //     {14,13,11,10,9}
        // };

        int[][] matrix = new int[][]{
            {1, 2, 3, 4},
            {5, 6, 7, 8}, 
            {9, 10, 11, 12}};

            int n = matrix.length;
            int m = matrix[0].length;

        int top = 0;
        int botttom = n-1;
        int left =0;
        int right = m-1;
while (top <= botttom && left <= right) {
    

        for (int i = left; i <= right; i++) {
            System.out.println(matrix[top][i]);
        }
        top++;
       

        for (int j = top; j <= botttom; j++) {
            System.out.println(matrix[j][right]);
        }
        right--;
       

        for (int i = right; i >= left; i--) {
            System.out.println(matrix[botttom][i]);
        }
        botttom--;
        

        for (int i = botttom; i >=top; i--) {
            System.out.println(matrix[i][left]);
        }
        left++;
        
    }
    }
}
