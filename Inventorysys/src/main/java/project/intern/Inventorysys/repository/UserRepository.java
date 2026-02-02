package project.intern.Inventorysys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.intern.Inventorysys.models.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
