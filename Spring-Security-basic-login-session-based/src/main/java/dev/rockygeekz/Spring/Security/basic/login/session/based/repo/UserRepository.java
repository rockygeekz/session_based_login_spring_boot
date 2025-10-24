package dev.rockygeekz.Spring.Security.basic.login.session.based.repo;

import dev.rockygeekz.Spring.Security.basic.login.session.based.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}
