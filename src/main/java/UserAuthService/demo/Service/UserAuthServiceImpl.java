package UserAuthService.demo.Service;

import UserAuthService.demo.exceptions.PasswordMismatchException;
import UserAuthService.demo.exceptions.UserAlredyExistExecption;
import UserAuthService.demo.exceptions.UserNotFoundException;
import UserAuthService.demo.models.Role;
import UserAuthService.demo.models.Session;
import UserAuthService.demo.models.State;
import UserAuthService.demo.models.User;
import UserAuthService.demo.repos.RoleRepo;
import UserAuthService.demo.repos.SessionRepo;
import UserAuthService.demo.repos.UserRepo;

import io.jsonwebtoken.Claims;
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
    @Autowired
    private SessionRepo sessionRepo;
    @Autowired
    private SecretKey secreteKey;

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
        payloadClaims.put("expTime",currentTime+240000);
// 3 mins

        // Algorithm, Payload and Secrete ready so now we can generate token
        String token=Jwts.builder().claims(payloadClaims).signWith(secreteKey).compact();
        Session session=new Session();
        session.setUser(user.get());
        session.setToken(token);
        session.setState(State.ACTIVE);
        sessionRepo.save(session);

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

    public String validateToken(String token)
    {
        System.out.println("Start of  Validation service ");

        System.out.println("passed token "+token);
        Session session=sessionRepo.findSessionByToken(token).orElseThrow(()->new RuntimeException("Invalid Token passed"));

        System.out.println("Fetched Token "+session.getToken());
        Claims claims=Jwts.parser()
                .verifyWith(secreteKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        Long currentTime=System.currentTimeMillis();
        Long expTime=claims.get("expTime",Long.class);
        System.out.println("currentTime "+currentTime);
        System.out.println("expTime "+expTime);
        if(expTime<currentTime)
        {
            session.setState(State.DELETED);
            sessionRepo.save(session);
            throw new RuntimeException("token is expired");
        }
        System.out.println("At end of Service call");

        return "Token Validation Success";

    }

}
