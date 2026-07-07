package UserAuthService.demo.Service;

import UserAuthService.demo.exceptions.PasswordMismatchException;
import UserAuthService.demo.exceptions.UserAlredyExistExecption;
import UserAuthService.demo.exceptions.UserNotFoundException;
import UserAuthService.demo.models.Role;
import UserAuthService.demo.models.State;
import UserAuthService.demo.models.User;
import UserAuthService.demo.repos.RoleRepo;
import UserAuthService.demo.repos.UserRepo;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.MacAlgorithm;
import org.antlr.v4.runtime.misc.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.*;

@Service
public class UserAuthServiceImpl implements UserAuthService{

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RoleRepo roleRepo;

/*
Adding BcryptPassword Encoder
 */

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public Pair<User, String> login(String email, String password) throws UserNotFoundException, PasswordMismatchException {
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
//        if(!(password.equals(user.get().getPassword())))
//        {
//            throw new PasswordMismatchException("Please Enter Correct Password");
//        }
        if(!passwordEncoder.matches(password,user.get().getPassword()))
        {
            throw new PasswordMismatchException("Please Enter Correct Password");
        }


        /*
        Token generation code
        1.dependency we required (3)
        2.algorithm we required (MacAlgorithm)-> HS256
        3.claims we required
        4.secret key we required

         */

        MacAlgorithm algorithm= Jwts.SIG.HS256;
        Map<String,Object> payloadClaims=new HashMap<>();
        payloadClaims.put("userId",user.get().getId());
        List<String> permissions=new ArrayList<>();
        for(Role role:user.get().getRoles())
        {
            permissions.add(role.getValue());
        }
        Long currentTime=System.currentTimeMillis();
        payloadClaims.put("permission",permissions);
        payloadClaims.put("creationTime",currentTime);
        payloadClaims.put("expTime",currentTime+10000);
        SecretKey secretKey=algorithm.key().build();

        // Algorithm, Payload and Secrete ready so now we can generate token
        String token=Jwts.builder().claims(payloadClaims).signWith(secretKey).compact();

        return new Pair<>(user.get(),token);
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
        newUser.setPassword(passwordEncoder.encode(password));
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
