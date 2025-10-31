/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrix;

/**
 *
 * @author ADMIN
 */
public class Manage {
    Caculate calulator = new Caculate();
            
    Validate input = new Validate();
    void displayMenu() {
        System.out.println("=======Caculator program=======");
        System.out.println("1. Addition Matrix");
        System.out.println("2. Subtraction Matrix");
        System.out.println("3. Multiplication Matrix");
        System.out.println("4. Quit");
    }
    
    void displayMatrix(int [][] matrix){
        // traverse thought row in matrix 
        for (int i = 0; i < matrix.length; i++) {
            // traverse thought column in matrix 
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print("[" + matrix[i][j] +"]");
            }
            System.out.println("");
        }
    }
    void additionMatrixes() {
        System.out.println("------- Addition ------");
        int [][] matrix1 = input.getMatrix1();
        int [][] matrix2 = input.getMatrix2(matrix1,"+");
        System.out.println("------- Result --------");
        displayMatrix(matrix1);
        System.out.println("+");
        displayMatrix(matrix2);
        System.out.println("=");
        calulator.addMatrix(matrix1, matrix2);
        
        
    }

    void subtractionMatrixes() {
         System.out.println("------- Subtraction ------");
        int [][] matrix1 = input.getMatrix1();
        int [][] matrix2 = input.getMatrix2(matrix1,"-");
       System.out.println("------- Result --------");
        displayMatrix(matrix1);
        System.out.println("-");
        displayMatrix(matrix2);
        System.out.println("=");
        calulator.subMatrix(matrix1, matrix2);
    }

    void multiplicationMatrixes() {
         System.out.println("------- Multiplication ------");
        int [][] matrix1 = input.getMatrix1();
        int [][] matrix2 = input.getMatrix2(matrix1,"*");
        System.out.println("------- Result --------");
        displayMatrix(matrix1);
        System.out.println("*");
        displayMatrix(matrix2);
        System.out.println("=");
        calulator.mulMatrix(matrix1, matrix2);
    }
    
}
