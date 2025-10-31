/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrix;



/**
 *
 * @author ADMIN
 */
public class Display {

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
                System.out.println("[" + matrix[i][j] +"]");
            }
        }
    }
}
