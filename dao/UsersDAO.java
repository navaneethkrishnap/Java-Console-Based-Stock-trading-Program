package dao;

import model.Users;
import util.DBConnection;
import util.PasswordHasher;

import java.sql.*;

import static util.ModeConfig.DEVELOPER_MODE;


public class UsersDAO {


    public static Users getUserInfo(int userId) throws SQLException {

        String query = "SELECT * FROM users WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String username = rs.getString("username");
                    String firstname = rs.getString("firstname");
                    String lastname = rs.getString("lastname");
                    int age = rs.getInt("age");
                    String email = rs.getString("email");
                    double balance = rs.getDouble("balance");


                    return new Users.UserBuilder(userId)
                            .setBalance(balance)
                            .setUserName(username)
                            .setAge(age)
                            .setEmailId(email)
                            .setFirstName(firstname)
                            .setLastName(lastname)
                            .userBuild();
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database error while fetching the info:" + e.getMessage());
                throw e;
            }
            throw new SQLException("Error getting your info. please try again.");
        }
    }


    public static int changeFirstName(int userId, String firstName) throws SQLException{
        String query = "UPDATE users SET firstname = ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, firstName);
            ps.setInt(2, userId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return 1;
            } else {
                return 0;
            }
        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database Error updating your first name: " + e.getMessage());
                throw e;
            }
            throw new SQLException("Error changing your first name. please try again.");
        }
    }

    public static int changeLastName(int userId, String lastname) throws SQLException{

        String query = "UPDATE users SET lastname = ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, lastname);
            ps.setInt(2, userId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return 1;
            } else {
                return 0;
            }
        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database Error updating your last name: " + e.getMessage());
                throw e;
            }
            throw new SQLException("Error changing your last name. please try again.");
        }
    }


    public static Users getBalance(int userId) throws SQLException {
        String query = "SELECT balance FROM users WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double bal = rs.getDouble("balance");
                    return new Users.UserBuilder(userId).setBalance(bal).userBuild();
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database Error getting balance." + e.getMessage());
                throw e;
            }
            throw new SQLException("Error showing your balance. please try again later.");
        }

    }

    public static int updateAge(int userId, int newAge) throws SQLException {
        String query = "UPDATE users SET age = ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, newAge);
            ps.setInt(2, userId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return 1;
            } else {
                return 0;
            }
        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database Error updating age:  " + e.getMessage());
                throw e;
            }
            throw new SQLException("Error updating your age. please try again later,");
        }
    }


    public static int updateEmailId(int userId, String newEmailId) throws SQLException {
        String query = "UPDATE users SET email = ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, newEmailId);
            ps.setInt(2, userId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return 1;
            } else {
                return 0;
            }
        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database Error while updating Email ID: " + e.getMessage());
                throw e;
            }
            throw new SQLException("Error updating your email, please try again later.");
        }
    }

    public static int updateUsername(int userId, String newUserName) throws SQLException {
        String query = "UPDATE users SET username = ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, newUserName);
            ps.setInt(2, userId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return 1;
            } else {
                return 0;
            }
        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database Error while updating username: " + e.getMessage());
                throw e;
            }
            throw new SQLException("Error updating your username, please try again later.");
        }
    }

    public static int updatePassword(int userId, String newPassword) throws SQLException {
        String query = "UPDATE users SET userPassword = ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, newPassword);
            ps.setInt(2, userId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return 1;
            } else {
                return 0;
            }
        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database Error while updating password: " + e.getMessage());
                throw e;
            }
            throw new SQLException("Error updating your password, please try again later.");
        }

    }

    public static int deductBalance(Connection con, int userId, int orderId,double totalAmount) throws SQLException{
        try{
            String balanceSQL  = "SELECT balance FROM users WHERE user_id = ?";
            double oldBalance = 0;

            try(PreparedStatement ps = con.prepareStatement(balanceSQL)){
                ps.setInt(1, userId);
                try(ResultSet rs = ps.executeQuery()){
                    if(!rs.next()){
                        OrdersDAO.updateOrderStatus(con, orderId, "CANCELLED");
                        throw new SQLException("Error deducting balance. please try again.");
                    }
                    oldBalance = rs.getDouble("balance");
                }

            }
            if(oldBalance < totalAmount){
                OrdersDAO.updateOrderStatus(con, orderId, "CANCELLED");
                return -1;
            }


            // subtracting balance
            String deductBalanceSQL = "UPDATE users SET balance = balance - ? WHERE user_id = ?";
            try(PreparedStatement ps = con.prepareStatement(deductBalanceSQL)){
                ps.setDouble(1, totalAmount);
                ps.setInt(2, userId);

                int updatedRows = ps.executeUpdate();
                if(updatedRows > 0){
                    return 1;
                }
                else {
                    return -1;
                }
            }


        } catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database Error while deducting balance: " + e.getMessage());
                throw e;
            }
            throw new SQLException("Error occured during deducting your balance. please try again later.");
        }
    }


    public static void addBalance(Connection con, int userId, double sellAmount) throws SQLException {

        String query = "UPDATE users SET balance = balance + ? WHERE user_id = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setDouble(1, sellAmount);
            ps.setInt(2, userId);
            ps.executeUpdate();

        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database error. Failed to add balance: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error while updating balance.");
        }
    }



    public static int logIn(String username, String password) throws SQLException{


        String authQuery = "SELECT user_id, userpassword FROM users WHERE username = ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(authQuery)){

            ps.setString(1, username);


            try(ResultSet rs = ps.executeQuery() ){
                if(rs.next()){
                    int userId = rs.getInt("user_id");
                    String storedHashPassword = rs.getString("userpassword");
                    /*
                     if storedHashPassword is not hashed
                     then the password wont starts with '$2'
                     so if it is not, then hash it by calling updatePassword.
                     */
                    if(!storedHashPassword.startsWith("$2")){
                        if(password.equals(storedHashPassword)){
                            String newHashPwd = PasswordHasher.hashPassword(password);
                            updatePassword(userId, newHashPwd);
                            return userId;
                        } else{
                            return -1;
                        }
                    }

                    if(PasswordHasher.checkPassword(password, storedHashPassword)){
                        return userId;
                    } else{
                        return -1;
                    }

                }else {
                    return -1;
                }
            }
        } catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Error occured in login method: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error occured during login. please try again.");
        }
    }

    public static Users createNewId(String fname, String lname, int age, String email, String username, String password) throws SQLException {

        String insertSQL = "INSERT INTO users (firstname, lastname, age, email, username, userpassword) VALUES (?,?,?,?,?,?)";

        String hashedPassword = PasswordHasher.hashPassword(password); // password is hashed

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, fname);
            ps.setString(2, lname);
            ps.setInt(3, age);
            ps.setString(4, email);
            ps.setString(5, username);
            ps.setString(6, hashedPassword); // added hashed password

            ps.executeUpdate();

            // use getGeneratedKeys() to get SERIAL keys from postgres
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int newId = rs.getInt(1);

                    return new Users.UserBuilder(newId).setUserName(username).userBuild();

                }
                else{
                    return null;
                }
            }

        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Database error while creating new account: " + e.getMessage());
                throw e;
            }
            throw new SQLException("Error creating new account. please try again later.");
        }
    }


    public static boolean checkUsernameExists(String username) throws SQLException{

        String query = "SELECT user_id FROM users WHERE username = ?";
        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query)){
            ps.setString(1, username);
            try(ResultSet rs = ps.executeQuery()){
               return rs.next();
            }
        }
        catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while checking username: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error occured interally during username check. please try again later.");
        }
    }

}