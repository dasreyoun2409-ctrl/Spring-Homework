package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // Derived Query Method - DQM
    // SELECT EXISTS (SELECT 1 FROM users WHERE username = ?)
    boolean existsByUsernameAndIsActive(String username, Boolean isActive);

    Optional<User> findByUsernameAndIsActiveTrue(String username);

    // Prefix
    List<User> findByFullNameStartsWithIgnoreCase(String fullName);

    // Infix
    List<User> findByFullNameContainsIgnoreCase(String fullName);
}
