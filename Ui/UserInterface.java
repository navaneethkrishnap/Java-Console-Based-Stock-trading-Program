package Ui;

import dao.UsersDAO;
import model.Users;
import java.sql.SQLException;
import static Ui.ChangeDetails.changePersonalDetails;
import static Ui.Funds.ask2addOrDeductFunds;
import static Ui.Funds.showUserBal;
import static Ui.PortfolioUi.viewPortfolio;
import static Ui.TradeServices.*;
import static Ui.Transactions.viewTransactions;
import static util.ConsoleScanner.scanner;
import static dao.UsersDAO.*;


public class UserInterface {

    public static void register() throws SQLException{

        String fname ;
        String lname;
        int age ;
        String email ;
        String username ;
        String password ;

        while(true){
            System.out.print("Enter your email ID: ");
            email = scanner.next();
            if(!(email.endsWith("@gmail.com") || email.endsWith("@icloud.com"))){
                System.out.println("Please use only gmail or icloud account to login");
            }
            else break;
        }

        while(true){
            System.out.print("Enter your First Name: ");
            fname = scanner.next();
            if(fname.chars().anyMatch(Character::isDigit)){
                System.out.println("Numbers are not allowed.");
            }
            else break;
        }

        while(true){
            System.out.print("Enter your Last Name: ");
            lname = scanner.next();
            if(lname.chars().anyMatch(Character::isDigit)){
                System.out.println("Numbers are not allowed.");
            }
            else break;
        }

        while(true){
            System.out.print("Enter your age: ");// only age > 1 are allowed, checked constraints in postgres is used
            if(!scanner.hasNextInt()){
                scanner.next();
                System.out.println("Please enter a number");
                continue;
            }
            age = scanner.nextInt();
            if(age > 1){
                break;
            }
            System.out.println("Age must be greater than 1");
        }

        while(true){
            System.out.print("Set your username: "); // check whether the username exists in db
            username = scanner.next();
            if(!checkUsernameExists(username)){
                break;
            }
            System.out.println("Username already taken. please try another");

        }
        scanner.nextLine(); // clear the buffer inputs for clean password reading

        while(true){
            System.out.print("Set your password: "); // check whether the password condition
            password = scanner.nextLine();
            if(password.length() > 7){
                break;
            }
            else {
                System.out.println("Password should contains atleast 8 characters.");
            }
        }


        // create new user id
        Users newUser = createNewId(fname,lname,age,email,username,password);

        if(newUser != null){
            System.out.println("----------------------------------");
            System.out.println("Registration successfully");
            System.out.println("Your username: "+ newUser.getUserName());
            System.out.println("Your User Id: "+ newUser.getUserId());
            System.out.println("----------------------------------");

        }
        else{
            System.out.println("Error creating account. Please try again");
            return;
        }
        System.out.println("Please login using username and password.");

        oldUserLogin();

    }


    public static void oldUserLogin() throws SQLException{

        int userId;

        while(true){
           System.out.println("--------------------------------");
           System.out.println("Enter login details");
           System.out.println();

           System.out.print("Enter your username: ");
           String username = scanner.next();

           System.out.print("Enter your password: ");
           String password = scanner.next();

           userId = UsersDAO.logIn(username, password);

           System.out.println("--------------------------------");

           if(userId == -1){
               System.out.println("Login failed. Please enter correct login details.");
               continue;
           }
            System.out.println("Login successful.");
           break;
       }

        mainMenu(userId);
    }


    // ENTRY TO PROGRAM
    public static void openApp() throws SQLException{


        while(true){

            System.out.println("----------------------------");
            System.out.println("1. Create new account");
            System.out.println("2. Login to your account");
            System.out.println("----------------------------");
            System.out.print("Please enter your choice: ");

            if(!scanner.hasNextInt()){
                    System.out.println("Please enter a proper number");
                    scanner.next();
                    continue;
            }
            int choice = scanner.nextInt();

            if(choice == 1){
                register();
                break;
            } else if (choice == 2) {
                oldUserLogin();
                break;
            }else {
                System.out.println("please enter either 1 or 2");
            }
        }
    }

    public static void home(){
        System.out.println("--------------------------------------");
        System.out.println("STOCK TRADING");
        System.out.println("--------------------------------------");
        System.out.println("1. View all stocks");
        System.out.println("2. TRADE stocks");
        System.out.println("3. View my portfolio");
        System.out.println("4. View transaction history");
        System.out.println("5. Balance/Funds available.");
        System.out.println("6. Change personal details.");
        System.out.println("7. Exit");
        System.out.println("--------------------------------------");
    }

    public static void mainMenu(int userId) throws SQLException{


        while (true) {
            UserInterface.home();
            System.out.println();
            System.out.print("Please select a number of your choice (1-7): ");


            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number between 1 and 7.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            if (choice < 1 || choice > 7) {
                System.out.println("Please enter a number between 1 and 7.");
                continue;
            }

            switch (choice) {
                case 1:
                    StocksUI.showAllStocks();
                    askWannaGoBackToMainMenuOrNot(userId);
                    break;
                case 2:
                    trade(userId);
                    break;
                case 3:
                    viewPortfolio(userId);
                    askWannaGoBackToMainMenuOrNot(userId);
                    break;
                case 4:
                    viewTransactions(userId);
                    break;
                case 5:
                   showUserBal(userId);
                   ask2addOrDeductFunds(userId);
                   break;
                case 6:
                    changePersonalDetails(userId);
                    break;
                case 7:
                    exit();
                    return;
            }
        }
    }


    public static void askWannaGoBackToMainMenuOrNot(int userId) throws SQLException{

        System.out.println("--------------------------------------");
        System.out.println("Select a number to go back to ");
        System.out.println("1. Main Menu");
        System.out.println("2. Exit");
        System.out.println("--------------------------------------");

        while(true){
            System.out.print("Please enter the number: ");


            if(!scanner.hasNextInt()){
                System.out.println("invalid input. Enter 1 or 2");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            if(choice == 1){
                System.out.println("Returning to main menu");
                mainMenu(userId);
                return;
            } else if (choice == 2) {
                exit();
                return;
            } else{
                System.out.println("Enter either 1 or 2");
            }
        }
    }


    public static void exit(){
        System.out.println("--------------------------------------");
        System.out.println("Thank you for trading with us.");
        System.out.println("--------------------------------------");
        System.exit(0);
    }

}
