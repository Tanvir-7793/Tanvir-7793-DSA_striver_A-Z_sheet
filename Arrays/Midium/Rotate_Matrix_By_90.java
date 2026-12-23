package Arrays.Midium;
/**
 * Rotate_Matrix_By_90 / Rotate an image
     You are given an n x n(square matrix) 2D matrix representing an image, rotate the image by 90 degrees (clockwise).
    You have to rotate the image in-place, which means you have to modify
    the input 2D matrix directly. DO NOT allocate another 2D matrix and do the rotation.
 * 
 */
public class Rotate_Matrix_By_90 {
public static int [][] bruteforce(int [][] matrix){
    int n = matrix.length;
    int [][] ans = new int[n][n]; // extra space to store new matrix  Space complexity = O(n^2)

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            ans[j][n-1-i] = matrix[i][j];
        }
    }
    return ans;
    // Time complexity = O(n^2)
    // space complexity = O(n^2)
}

public static int [][] optimal(int [][] matrix){
    //in-place, Not using the extra space

    // transpose of matrix 
     int n = matrix.length;

    // Step 1: Transpose the matrix
    for (int i = 0; i < n; i++) {
        for (int j = i + 1; j < n; j++) {

            int temp = matrix[i][j];
            matrix[i][j] = matrix[j][i];
            matrix[j][i] = temp;
        }
    }

    // Step 2: Reverse each row
    for (int i = 0; i < n; i++) {

        int left = 0;
        int right = n - 1;

        while (left < right) {

            int temp = matrix[i][left];
            matrix[i][left] = matrix[i][right];
            matrix[i][right] = temp;

            left++;
            right--;
        }
    }

    return matrix;
}

public static void main(String[] args) {
    int[][] matrix = new int[][]{
        {1, 2, 3}, 
        {4, 5, 6}, 
        {7, 8, 9}};
        // int [][] ans = bruteforce(matrix);
        int [][] ans = optimal(matrix);
        for (int i = 0; i < ans.length; i++) {
            for (int j = 0; j < ans.length; j++) {
                System.out.print(ans[i][j]);
            }
            System.out.println();
        }
}   
}