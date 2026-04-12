package Controllers;

import Enumerables.YesNoPair;

import java.util.*;

public class ScreenController {

    private Scanner scanner = new Scanner(System.in);
    private String userName;
    private String password;
    public void mainScreen(){
        boolean repeat = true;
        do{
            // Select type of account
            System.out.println("Enter type of client:");
            System.out.println("[1] Admin");
            System.out.println("[2] Client");

            switch(scanner.nextInt()){
                case 1:
                    clientScreen();
                    break;
                case 2:
                    adminScreen();
                    break;
                default:
                    // Invalid choice clear screen
                    System.out.println("Invalid choice press enter");
                    scanner.nextLine();
                    System.out.flush();
                    break;
            }
            // Confirm if user wants to perform a new transaction
            // If user selects n it exits
            System.out.println("Any other transaction? Y/N");
            if(String.valueOf(scanner.nextLine().charAt(0)).equalsIgnoreCase("n")){
                repeat = false;
            }
            System.out.flush();
        }while(repeat);
    }

    public void loginScreen(){
        System.out.println("Enter Username: ");
        userName = scanner.nextLine();
        System.out.println("Enter Password: ");
        password = scanner.nextLine();
    }

    public void clientScreen(){
        System.out.println("Welcome!!");
        loginScreen();
    }

    public void adminScreen(){
        System.out.println("Enter type of client:");
        loginScreen();
    }

    public void clearValues(){
        userName = "";
        password = "";
    }
}
