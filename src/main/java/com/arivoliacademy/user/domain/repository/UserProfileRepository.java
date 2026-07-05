package com.arivoliacademy.user.domain.repository;

import com.arivoliacademy.user.domain.entity.UserProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfileEntity, String> {

    Optional<UserProfileEntity> findByAuthUserId(String authUserId);

    boolean existsByAuthUserId(String authUserId);
}
