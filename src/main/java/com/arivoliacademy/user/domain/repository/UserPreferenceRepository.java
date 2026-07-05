package com.arivoliacademy.user.domain.repository;

import com.arivoliacademy.user.domain.entity.UserPreferenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserPreferenceRepository extends JpaRepository<UserPreferenceEntity, String> {

    Optional<UserPreferenceEntity> findByUserProfileId(String userProfileId);
}
