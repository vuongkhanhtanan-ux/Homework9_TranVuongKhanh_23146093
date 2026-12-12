package vn.iotstar.springboot1_8.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import vn.iotstar.springboot1_8.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByUsernameOrEmail(String username, String email);
}
