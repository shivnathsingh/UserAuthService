package UserAuthService.demo.models;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity(name="role")
@Data
public class Role extends BaseModel{

    private String value;

}
