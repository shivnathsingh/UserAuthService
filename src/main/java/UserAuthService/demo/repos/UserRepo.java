package UserAuthService.demo.repos;

import UserAuthService.demo.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepo extends JpaRepository<User, UUID> {

   User save(User user);
   Optional<User>  findByEmail(String  email);


}
