package UserAuthService.demo.controllers;

import UserAuthService.demo.Service.UserAuthService;
import UserAuthService.demo.dtos.LoginRequestDto;
import UserAuthService.demo.dtos.LoginResponseDto;
import UserAuthService.demo.dtos.SignUpRequestDto;
import UserAuthService.demo.dtos.SignUpResponseDto;
import UserAuthService.demo.exceptions.PasswordMismatchException;
import UserAuthService.demo.exceptions.UserAlredyExistExecption;
import UserAuthService.demo.exceptions.UserNotFoundException;
import UserAuthService.demo.models.User;
import jakarta.validation.Valid;
import lombok.extern.java.Log;
import org.antlr.v4.runtime.misc.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserAuthService userAuthService;


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto requestDto)
    {
        Pair<User, String> user= null;
        try {
            user = userAuthService.login(requestDto.getEmail(),requestDto.getPassword());
        } catch (Exception e) {
         throw e;
//            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
//        return ResponseEntity.status(HttpStatus.OK).body(LoginResponseDto.toResponseDto(user));
        HttpHeaders headers=new HttpHeaders();
        headers.add(HttpHeaders.SET_COOKIE, user.b);
        headers.add("User_name",user.a.getName());

        return new ResponseEntity<>(LoginResponseDto.toResponseDto(user),headers,HttpStatus.CREATED);

    }

    @PostMapping("/signup")
    public ResponseEntity<SignUpResponseDto> signup(@Valid @RequestBody SignUpRequestDto requestDto)
    {
        User user= null;
        try {
            user = userAuthService.signUp(requestDto.getName(),requestDto.getEmail(),requestDto.getPassword());
        } catch (Exception e) {
            throw e;
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(SignUpResponseDto.toResponseDto(user));
    }


    // exception handler
/*
    @ExceptionHandler({Exception.class})
    public ResponseEntity<String> exceptionHandler(Exception exception)
    {
        System.out.println("custom exception");
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.BAD_REQUEST);
    }

    ================= added in global controller

 */

    // ============================= Token validation

    @GetMapping("/validate-token")
    public ResponseEntity<String > validateToken(@RequestHeader("Authorization") String token)
    {
       // LoginResponseDto loginResponseDto=new LoginResponseDto();

        System.out.println("Start of  controller");
        try {
            String message = userAuthService.validateToken(token);
            return new ResponseEntity<>(message,HttpStatus.OK);

        }
        catch (Exception e)
        {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }


    }

}
