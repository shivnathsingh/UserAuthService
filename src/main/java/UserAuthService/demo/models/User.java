package UserAuthService.demo.models;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Fetch;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name="users")
public class User extends BaseModel{

    private String name;
    private String  email;
    private  String password;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name="users_roles",
            joinColumns = @JoinColumn(name="userId"),
            inverseJoinColumns = @JoinColumn(name="roleId")

    )
    private List<Role> roles =new ArrayList<>();
}
