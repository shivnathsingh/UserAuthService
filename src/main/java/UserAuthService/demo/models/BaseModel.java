package UserAuthService.demo.models;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.UUID;

@Data
@MappedSuperclass
public class BaseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @CreationTimestamp
    private Date createOn;
    @UpdateTimestamp
    private Date lastModifiedOn;
    @Enumerated(EnumType.STRING)
    private State state;

    public BaseModel()
    {
        this.state=State.ACTIVE;
        this.createOn=new Date();
        this.lastModifiedOn=new Date();
    }


}
