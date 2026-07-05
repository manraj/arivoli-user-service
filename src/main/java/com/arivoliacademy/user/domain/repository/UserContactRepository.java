package com.arivoliacademy.user.domain.repository;

import com.arivoliacademy.user.domain.entity.UserContactEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserContactRepository extends JpaRepository<UserContactEntity, String> {

    Optional<UserContactEntity> findByUserProfileId(String userProfileId);
}
