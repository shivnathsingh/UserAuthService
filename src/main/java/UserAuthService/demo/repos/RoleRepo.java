package UserAuthService.demo.repos;

import UserAuthService.demo.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RoleRepo extends JpaRepository<Role, UUID> {




    Optional<Role> findByValue(String value);

}
