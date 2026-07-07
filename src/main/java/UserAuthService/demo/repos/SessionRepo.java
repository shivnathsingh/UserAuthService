package UserAuthService.demo.repos;

import UserAuthService.demo.models.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SessionRepo extends JpaRepository<Session,Long> {

    Optional<Session> findSessionByToken(String token);


    @Query("""
            select s from Session s
            where s.user.id=:userId
            and s.state='ACTIVE'
            
            """)
    Optional<List<Session>> findActiveSessionByUserId(UUID userId);
}
