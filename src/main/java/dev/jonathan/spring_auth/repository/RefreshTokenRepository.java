package dev.jonathan.spring_auth.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.jonathan.spring_auth.domain.entity.RefreshTokenEntity;
import dev.jonathan.spring_auth.domain.entity.UserEntity;
import dev.jonathan.spring_auth.domain.id.RefreshTokenId;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, RefreshTokenId> {
    Optional<RefreshTokenEntity> findByToken(String token);
    List<RefreshTokenEntity> findAllByUser(UserEntity user);
}

