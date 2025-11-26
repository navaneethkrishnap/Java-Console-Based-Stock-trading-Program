package model;

public class Users {
    private final int userId;
    private final String firstName;
    private final String lastName;
    private final int age;
    private final String userName;
    private final String userPassword;
    private final String emailId;
    private final double balance;

    private Users(UserBuilder builder){
        this.userId = builder.userId;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.userName = builder.userName;
        this.userPassword = builder.userPassword;
        this.emailId = builder.emailId;
        this.balance = builder.balance;
    }

    public static class UserBuilder{
        private int userId;
        private String firstName;
        private String lastName;
        private int age;
        private String userName;
        private String userPassword;
        private String emailId;
        private double balance;

        public UserBuilder(int userId){
            this.userId = userId;
        }

        // setter methods

        public UserBuilder setUserId(int uid){
            this.userId = uid;
            return this;
        }

        public UserBuilder setUserName(String uname){
            this.userName = uname;
            return this;
        }

        public UserBuilder setUserPassword(String upass){
            this.userPassword = upass;
            return this;
        }

        public UserBuilder setBalance(double balance) {
            this.balance = balance;
            return this;
        }

        public UserBuilder setEmailId(String emailId) {
            this.emailId = emailId;
            return this;
        }

        public UserBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public UserBuilder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public UserBuilder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        // build method
        public Users userBuild(){
            return new Users(this);
        }

    }

    // getter methods
    public int getUserId(){return userId;}
    public String getUserName(){return userName;}
    public String getUserPassword(){return userPassword;}
    public String getEmailId(){return emailId;}
    public double getBalance(){return  balance;}
    public String getFirstName(){return firstName;}
    public String getLastName(){return  lastName;}
    public int getAge(){return age;}


    @Override
    public String toString(){
        return "User{" +
                "userID="+ userId +
                ", firstname=" + firstName +
                ", lastname=" + lastName +
                ", age=" + age +
                ", userName=" + userName +
                ", email_ID=" + emailId +
                ", balance=" + balance + "}";
    }
}



