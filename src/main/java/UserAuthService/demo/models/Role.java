package UserAuthService.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="users")
@Data
public class Role extends BaseModel{

    private String value;

}
