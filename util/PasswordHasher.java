package util;
import org.mindrot.jbcrypt.BCrypt;


public class PasswordHasher {

    public static String hashPassword(String normalTextPass){
        return BCrypt.hashpw(normalTextPass, BCrypt.gensalt(12));
    }

    public static boolean checkPassword(String normalTextPass, String hashedPassword){
        return BCrypt.checkpw(normalTextPass, hashedPassword);
    }
}
