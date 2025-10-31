/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrix;

/**
 *
 * @author ADMIN
 */
public class Caculate {

    void addMatrix(int[][] matrix1, int[][] matrix2) {
        int row = matrix1.length;
        int col = matrix1[0].length;
        int[][] matrixResult = new int[row][col];

        // traveser to all row in matrix 
        for (int i = 0; i < row; i++) {

            // traverser to all column in matrix 
            for (int j = 0; j < col; j++) {
                matrixResult[i][j] = matrix1[i][j] + matrix2[i][j];

                System.out.print("[" + matrixResult[i][j] + "]");
            }

            System.out.println("");

        }
    }

    void subMatrix(int[][] matrix1, int[][] matrix2) {
        int row = matrix1.length;
        int col = matrix1[0].length;
        int[][] matrixResult = new int[row][col];

        // traveser to all row in matrix 
        for (int i = 0; i < row; i++) {

            // traverser to all column in matrix 
            for (int j = 0; j < col; j++) {
                matrixResult[i][j] = matrix1[i][j] - matrix2[i][j];
                System.out.print("[" + matrixResult[i][j] + "]");
            }
            System.out.println("");

        }

    }

    void mulMatrix(int[][] matrix1, int[][] matrix2) {
        int row1 = matrix1.length;
        int col1 = matrix1[0].length;
        int col2 = matrix2[0].length;
        int[][] matrixResult = new int[row1][col2];
        // traveser to all row  in matrix 1
        for (int i = 0; i < row1; i++) {
            // traverser to all column in matrix 2
            for (int j = 0; j < col2; j++) {
                // traveser to all column 1 
                for (int k = 0; k < col1; k++) {
                    matrixResult[i][j] += matrix1[i][k] * matrix2[k][j];

                }
                System.out.print("[" + matrixResult[i][j] + "]");
            }
        }
        System.out.println("");

    }

}
