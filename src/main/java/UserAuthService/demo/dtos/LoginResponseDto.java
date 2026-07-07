package UserAuthService.demo.dtos;

import UserAuthService.demo.models.Role;
import UserAuthService.demo.models.State;
import UserAuthService.demo.models.User;
import jakarta.persistence.*;
import lombok.Data;
import org.antlr.v4.runtime.misc.Pair;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
public class LoginResponseDto {

    private String name;
    private String email;
    private UUID id;
    private Date createOn;
    private Date lastModifiedOn;
    private State state;
    private List<Role> roles;
    private String token;

    public static LoginResponseDto toResponseDto(Pair<User,String> pair)
    {
        User user=pair.a;
        String token=pair.b;
        LoginResponseDto responseDto=new LoginResponseDto();
        responseDto.setId(user.getId());
        responseDto.setName(user.getName());
        responseDto.setState(user.getState());
        responseDto.setEmail(user.getEmail());
        responseDto.setCreateOn(user.getCreateOn());
        responseDto.setLastModifiedOn(user.getLastModifiedOn());
        responseDto.setRoles(user.getRoles());
        responseDto.setToken(token);
        return responseDto;
    }





}
