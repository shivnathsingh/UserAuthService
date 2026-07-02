package UserAuthService.demo.dtos;

import UserAuthService.demo.models.User;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequestDto {

    @NotNull(message = "Email Id can not be blanked ")
    private String email;
    @NotNull(message = "Password can not be blanked")
    private  String password;

    public static User toUser(LoginRequestDto requestDto)
    {
       User user=new User();
       user.setEmail(requestDto.getEmail());
       user.setPassword(requestDto.getPassword());
       return user;
    }
}
