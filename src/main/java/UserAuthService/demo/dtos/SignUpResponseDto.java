package UserAuthService.demo.dtos;

import UserAuthService.demo.models.Role;
import UserAuthService.demo.models.State;
import UserAuthService.demo.models.User;
import lombok.Data;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
public class SignUpResponseDto {

    private String name;
    private String email;
    private UUID id;
    private Date createOn;
    private Date lastModifiedOn;
    private State state;
    private List<Role> roleList;

    public static SignUpResponseDto toResponseDto(User user)
    {
        SignUpResponseDto responseDto=new SignUpResponseDto();
        responseDto.setId(user.getId());
        responseDto.setName(user.getName());
        responseDto.setState(user.getState());
        responseDto.setEmail(user.getEmail());
        responseDto.setCreateOn(user.getCreateOn());
        responseDto.setLastModifiedOn(user.getLastModifiedOn());
        responseDto.setRoleList(user.getRoles());
        return responseDto;
    }


}
