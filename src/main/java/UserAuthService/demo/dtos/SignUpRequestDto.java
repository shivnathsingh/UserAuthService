package UserAuthService.demo.dtos;

import UserAuthService.demo.models.User;
import lombok.Data;

@Data
public class SignUpRequestDto {

    private String name;
    private  String email;
    private  String password;

    public static User toUser(SignUpRequestDto requestDto)
    {
        User user = new User();
        user.setName(requestDto.getName());
        user.setEmail(requestDto.getEmail());
        user.setPassword(requestDto.getPassword());
        return user;
    }

}
