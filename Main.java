/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matrix;

/**
 *
 * @author ADMIN
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Validate input = new Validate();
        
        Manage manage = new Manage();

        // loop run endlessly 
        while (true) {
            // step 1 : display menu 
            manage.displayMenu();
            // step 2 : user enter your choice 
            String choice = input.enterYourChoice("Your choice: ");
            // step 3 : caculator program 
            switch (choice) {
                case "1":
                    manage.additionMatrixes();
                    break;
                case "2":
                    manage.subtractionMatrixes();
                    break;

                case "3":
                    manage.multiplicationMatrixes();
                    break;

                case "4":
                    
                    return;

                
            }
        }

    }

}
