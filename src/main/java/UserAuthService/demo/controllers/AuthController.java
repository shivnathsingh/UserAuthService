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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserAuthService userAuthService;


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto requestDto)
    {
        User user= null;
        try {
            user = userAuthService.login(requestDto.getEmail(),requestDto.getPassword());
        } catch (Exception e) {
         throw e;
//            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(LoginResponseDto.toResponseDto(user));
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
}
