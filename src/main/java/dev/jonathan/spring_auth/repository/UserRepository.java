package dev.jonathan.spring_auth.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.jonathan.spring_auth.domain.entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID>{
  Optional<UserEntity> findByEmail(String email);

  boolean existsByEmail(String email);
}
