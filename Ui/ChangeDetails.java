package Ui;

import dao.UsersDAO;
import model.Users;
import util.PasswordHasher;

import java.sql.SQLException;

import static dao.UsersDAO.*;
import static Ui.UserInterface.askWannaGoBackToMainMenuOrNot;
import static util.ConsoleScanner.scanner;

public class ChangeDetails {

    public static void changePersonalDetails(int userId) throws SQLException {

        while (true) {

            System.out.println("1. Change your first or last name");
            System.out.println("2. Update age");
            System.out.println("3. Update email id");
            System.out.println("4. Update Username");
            System.out.println("5. Update password");
            System.out.println("6. Get your info");
            System.out.println("7. Main menu or Exit");
            System.out.println();
            System.out.print("Enter a number of your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a correct number");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice < 1 || choice > 7) {
                System.out.println("Please enter a number in between 1 - 7");
                continue;
            }

            switch (choice) {

                case 1: // First or Last name
                    while (true) {

                        System.out.println();
                        System.out.println("1. Change first name");
                        System.out.println("2. Change last name");
                        System.out.println("3. Main menu or exit");
                        System.out.println();
                        System.out.print("Select a number of your choice: ");

                        if (!scanner.hasNextInt()) {
                            System.out.println("Please enter valid number");
                            scanner.next();
                            continue;
                        }

                        int pickNo = scanner.nextInt();
                        scanner.nextLine();

                        if (pickNo < 1 || pickNo > 3) {
                            System.out.println("Please enter number between 1-3");
                            continue;
                        }

                        switch (pickNo) {
                            case 1:
                                String newFirstName = newName();
                                int firstNameRes = changeFirstName(userId, newFirstName);

                                if (firstNameRes == 1) {
                                    System.out.println("Your first name has been updated successfully.");
                                } else {
                                    System.out.println("Unable to update your first name.");
                                }
                                askWannaGoBackToMainMenuOrNot(userId);
                                break;

                            case 2:
                                String newLastName = newName();
                                int lastNameRes = changeLastName(userId, newLastName);

                                if (lastNameRes == 1) {
                                    System.out.println("Your last name has been updated successfully.");
                                } else {
                                    System.out.println("Unable to update your last name.");
                                }
                                askWannaGoBackToMainMenuOrNot(userId);
                                break;

                            case 3:
                                askWannaGoBackToMainMenuOrNot(userId);
                                break;
                        }

                        return;
                    }

                case 2:
                    int newAge;
                    while (true) {
                        System.out.print("Enter your new age: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("Please enter a number");
                            scanner.next();
                            continue;
                        }
                        newAge = scanner.nextInt();
                        scanner.nextLine();

                        if (newAge < 1 || newAge > 99) {
                            System.out.println("Please enter a valid number.");
                            continue;
                        }
                        break;
                    }

                    int rows = updateAge(userId, newAge);

                    if (rows == 1) {
                        System.out.println("Your age has been updated successfully.");
                    } else {
                        System.out.println("Unable to update your age.");
                    }

                    askWannaGoBackToMainMenuOrNot(userId);
                    return;

                case 3:
                    String newMailId;

                    while (true) {
                        System.out.print("Enter your new mail Id: ");
                        newMailId = scanner.next();

                        if (!newMailId.contains("@")) {
                            System.out.println("Please enter a valid email address");
                            continue;
                        }

                        if (!(newMailId.endsWith("@gmail.com") || newMailId.endsWith("@icloud.com"))) {
                            System.out.println("Please use only gmail or icloud account");
                            continue;
                        }
                        break;
                    }

                    int emailResult = updateEmailId(userId, newMailId);

                    if (emailResult == 1) {
                        System.out.println("Email ID has been updated successfully.");
                    } else {
                        System.out.println("Unable to update your email ID");
                    }

                    askWannaGoBackToMainMenuOrNot(userId);
                    return;

                case 4:
                    String newUsername;

                    while (true) {
                        System.out.print("Set your username: ");
                        newUsername = scanner.next();

                        if (!checkUsernameExists(newUsername)) {
                            break;
                        }
                        System.out.println("Username already taken.");
                    }

                    int userName = updateUsername(userId, newUsername);

                    if (userName == 1) {
                        System.out.println("Your username has been updated successfully.");
                    } else {
                        System.out.println("Unable to update your username.");
                    }

                    askWannaGoBackToMainMenuOrNot(userId);
                    return;

                case 5:
                    String newPassword;

                    while (true) {
                        System.out.print("Set your new password: ");
                        newPassword = scanner.next();

                        if (newPassword.length() > 7) {
                            break;
                        }
                        System.out.println("Password should contain minimum 8 characters.");
                    }

                    // plain text password is converted into hashed ones and that hashed ones will be updated in
                    String hashedPassword = PasswordHasher.hashPassword(newPassword);
                    int updatePwd = updatePassword(userId, hashedPassword);

                    if (updatePwd == 1) {
                        System.out.println("Your password has been changed successfully.");
                    } else {
                        System.out.println("Unable to update password.");
                    }

                    askWannaGoBackToMainMenuOrNot(userId);
                    return;

                case 6: // Get Info
                    Users user = UsersDAO.getUserInfo(userId);

                    if (user == null) {
                        System.out.println("No such details found.");
                    } else {
                        System.out.println("User ID: " + user.getUserId());
                        System.out.println("Name: " + user.getFirstName() + " " + user.getLastName());
                        System.out.println("Age: " + user.getAge());
                        System.out.println("Username: " + user.getUserName());
                        System.out.println("Email: " + user.getEmailId());
                        System.out.println("Balance: " + String.format("%.2f", user.getBalance()));
                    }

                    askWannaGoBackToMainMenuOrNot(userId);
                    return;

                case 7:
                    askWannaGoBackToMainMenuOrNot(userId);
                    return;
            }
        }
    }

    public static String newName() {
        while (true) {
            System.out.print("Enter your new name: ");
            String newName = scanner.next();

            if (newName.chars().anyMatch(Character::isDigit)) {
                System.out.println("Numbers are not allowed.");
                continue;
            }
            return newName;
        }
    }
}
