package UserAuthService.demo.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name="sessions")
@Getter
@Setter
public class Session extends BaseModel{

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;
    private String token;
    @Enumerated(EnumType.STRING)
    private State state;

}
