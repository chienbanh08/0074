/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrix;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Validate {

    String enterYourChoice(String mesaage) {
        Scanner sc = new Scanner(System.in);
        String input;
        // loop runs endlessly 
        while (true) {
            System.out.println(mesaage);
            input = sc.nextLine().trim();
            // check input is empty 
            if (input.isEmpty()) {
                System.out.println("input empty");
                continue;
            } // check input matches oftion 1 to 4 
            else if (input.matches("[1-4]")) {
                return input;
            } else {
                System.out.println("Input invalid");
            }

        }
    }

    int getNumber(String message, int min , int max) {
        Scanner sc = new Scanner(System.in);

        String input;
        int number;
        // loop runs endlessly 
        while (true) {
            System.out.print(message);
            input = sc.nextLine().trim();
            // check input is empty 
            if (input.isEmpty()) {
                System.out.println("input empty");
                continue;
            }
            try {
                number = Integer.parseInt(input);
                // check if input in range 
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println("Input out range ");
                }
            } catch (NumberFormatException e) {
                System.out.println("Value of matrix is digit");
            }
        }
    }

    int[][] getMatrix1() {
        int row = getNumber("Enter Row Matrix 1:", 1, Integer.MAX_VALUE);
        int col = getNumber("Enter Column Matrix 1:", 1, Integer.MAX_VALUE);
        int[][] matrix = new int[row][col];
        // traveser thought row of matrix 
        for (int i = 0; i < row; i++) {
            // traveser thought column of matrix
            for (int j = 0; j < col; j++) {
                matrix[i][j] = getNumber("Enter Matrix1[" + (1 + i) + "][" + (j + 1) + "]:", 1, Integer.MAX_VALUE);
            }
        }
        return matrix;
    }

    int[][] getMatrix2(int[][] matrix1, String operator) {
        int row;
        int col;
        // check if operator euqal "+" or "-"
        if (operator.equals("+") || operator.equals("-")) {
            // loop runs endlessly 
            while (true) {
                row = getNumber("Enter Row Matrix 2:", 1, Integer.MAX_VALUE);
                // check row of matrix 2 not euqal row of matrix 1 
                if (row != matrix1.length) {
                    System.out.println("Row of matrix 2 must euqal matrix 1");
                    continue;
                }
                break;
            }
            // loop runs endlessly 
            while (true) {
                col = getNumber("Enter Column Matrix 2:", 1, Integer.MAX_VALUE);
                // check column of matrix 2 not euqal col of matrix 1 
                if (col != matrix1[0].length) {
                    System.out.println("Column of matrix 2 must euqal matrix 1");
                    continue;
                }
                break;
            }
        } else {
            // loop runs endlessly 
            while (true) {
                row = getNumber("Enter Row Matrix 2:", 1, Integer.MAX_VALUE);
                // check row of matrix 2 not euqal column of matrix 1 
                if (row != matrix1[0].length) {
                    System.out.println("Row of matrix 2 must euqal matrix 1");
                    continue;
                }
                col = col = getNumber("Enter Column Matrix 2:", 1, Integer.MAX_VALUE);
                break;
            }
        }
        int[][] matrix = new int[row][col];
        // traveser thought row of matrix 
        for (int i = 0; i < row; i++) {
            // traveser thought column of matrix
            for (int j = 0; j < col; j++) {
                matrix[i][j] = getNumber("Enter Matrix1[" + (1 + i) + "][" + (j + 1) + "]:", 1, Integer.MAX_VALUE);
            }
        }
        return matrix;

    }

}
