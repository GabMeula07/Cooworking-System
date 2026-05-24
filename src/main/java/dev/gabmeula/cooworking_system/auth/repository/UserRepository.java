package dev.gabmeula.cooworking_system.auth.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.gabmeula.cooworking_system.auth.entity.User;

public interface UserRepository extends JpaRepository<User, UUID> {
    
}
