package Ui;

import model.Users;

import java.sql.SQLException;

import static Ui.UserInterface.askWannaGoBackToMainMenuOrNot;
import static dao.UsersDAO.getBalance;
import static util.ConsoleScanner.scanner;
import static util.ModeConfig.DEVELOPER_MODE;

public class Funds {

    public static void showUserBal(int userId) throws SQLException{
        try{
            Users balance = getBalance(userId);
            if(balance != null){
                System.out.println("------------------------");
                System.out.println("Available balance: "+ String.format("%.2f",balance.getBalance()));
                System.out.println("------------------------");
            }
            else{
                System.out.println("Error getting balance details.");
            }
        } catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Error showing user balance: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error showing your balance");
        }
    }

    // ask user whether want to add or deduct funds
    public static void ask2addOrDeductFunds(int userId) throws SQLException {

        try{
            while(true){
                System.out.println("Select a number for fund transfer");
                System.out.println("1. Add funds to your account");
                System.out.println("2. Deduct funds from your account");
                System.out.println("3. Main menu or exit");
                System.out.print("Please select a number: ");

                if(!scanner.hasNextInt()){
                    System.out.println("Please enter a correct number");
                    scanner.next();
                    continue;
                }

                int choice = scanner.nextInt();
                scanner.nextLine();

                if(choice < 1 || choice > 3 ){
                    System.out.println("Please enter number between 1 and 3.");
                    continue;
                }
                switch (choice){

                    case 1:
                        chose2AddBal(userId);
                        askWannaGoBackToMainMenuOrNot(userId);
                        return;

                    case 2:
                        chose2DeductBal(userId);
                        askWannaGoBackToMainMenuOrNot(userId);
                        return;

                    case 3:
                        askWannaGoBackToMainMenuOrNot(userId);
                        return;

                }

            }
        } catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Error in adding or deducting funds method: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error deducting or adding funds to your account. Please try again later.");
        }
    }

    // evokes when user choose to add funds
    public static void chose2AddBal(int userId){
        System.out.println("Soon updating..");
    }

    // evokes when user chooses to deduct balances
    public static void chose2DeductBal(int userId){
        System.out.println("Soon updating..");
    }

}
