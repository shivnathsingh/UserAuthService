package UserAuthService.demo.Service;


import UserAuthService.demo.exceptions.PasswordMismatchException;
import UserAuthService.demo.exceptions.UserAlredyExistExecption;
import UserAuthService.demo.exceptions.UserNotFoundException;
import UserAuthService.demo.models.User;

public interface UserAuthService {

    User login(String email, String password) throws UserNotFoundException, PasswordMismatchException;
    User signUp(String name, String email,String password) throws UserAlredyExistExecption;

}
