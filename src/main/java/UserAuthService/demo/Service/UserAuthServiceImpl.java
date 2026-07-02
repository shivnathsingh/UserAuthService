package UserAuthService.demo.Service;

import UserAuthService.demo.exceptions.PasswordMismatchException;
import UserAuthService.demo.exceptions.UserAlredyExistExecption;
import UserAuthService.demo.exceptions.UserNotFoundException;
import UserAuthService.demo.models.Role;
import UserAuthService.demo.models.State;
import UserAuthService.demo.models.User;
import UserAuthService.demo.repos.RoleRepo;
import UserAuthService.demo.repos.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserAuthServiceImpl implements UserAuthService{

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RoleRepo roleRepo;



    @Override
    public User login(String email, String password) throws UserNotFoundException, PasswordMismatchException {
        /*

        1.check if request parameters are valid
        2.check if user exist in DB or not
        3.if user exist check password is correct or not
        4.if all validation passes return session to user

         */
        if(email==null || password==null)
        {
            throw new IllegalArgumentException(" Please pass emailID and Password for Login");
        }

        Optional<User> user=userRepo.findByEmail(email);
        if(user.isEmpty()) {
           throw new UserNotFoundException("User with emailId "+email+" does not exist please signup first");
        }
        if(!(password.equals(user.get().getPassword())))
        {
            throw new PasswordMismatchException("Please Enter Correct Password");
        }
        return user.get();
    }

    @Override
    public User signUp(String name, String email, String password) throws UserAlredyExistExecption {
        /*
        1.check if request parameters are valid
        2.check if user exist in DB or not if exist return account is already created
        3.if user not exist create new user
        4.save user in DB and return saved user

         */
        if(name==null||name.isBlank()||
            email==null||email.isBlank()||
            password==null || password.isBlank())
        {
            throw new RuntimeException("Please enter all mandatory details");
        }
        Optional<User> user=userRepo.findByEmail(email);
        if(user.isPresent())
        {
            throw  new UserAlredyExistExecption("User already exist with this Id "+email+" you can login");
        }
        User newUser= new  User();
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(password);
        newUser.setState(State.ACTIVE);

        Role role=null;
        Optional<Role> optionalRole =roleRepo.findByValue("NON_ADMIN");
        if(optionalRole.isPresent())
            role=optionalRole.get();
        else{
            role=new Role();
            role.setValue("NON_ADMIN");
            roleRepo.save(role);
        }
        List<Role> roles=new ArrayList<>();
        roles.add(role);
        newUser.setRoles(roles);



        return userRepo.save(newUser);
    }
}
