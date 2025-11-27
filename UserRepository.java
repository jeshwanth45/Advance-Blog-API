package com.example.advancedblog.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.advancedblog.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
