package vn.iotstar.springboot1_8.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import vn.iotstar.springboot1_8.entity.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByNameIgnoreCase(String name);
}
