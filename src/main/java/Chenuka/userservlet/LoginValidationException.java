package Chenuka.userservlet;

@SuppressWarnings("serial")
public class LoginValidationException extends Exception {
    public LoginValidationException(String message) {
        super(message);
    }
    //exception
    public LoginValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}