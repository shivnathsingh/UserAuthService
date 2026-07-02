package UserAuthService.demo.exceptions;

public class PasswordMismatchException extends RuntimeException{

    public PasswordMismatchException(String msg)
    {
        super(msg);
    }
}
