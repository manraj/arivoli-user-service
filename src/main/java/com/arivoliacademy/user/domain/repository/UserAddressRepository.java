package com.arivoliacademy.user.domain.repository;

import com.arivoliacademy.user.domain.entity.UserAddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserAddressRepository extends JpaRepository<UserAddressEntity, String> {

    List<UserAddressEntity> findByUserProfileId(String userProfileId);

    Optional<UserAddressEntity> findByUserProfileIdAndPrimaryAddressTrue(String userProfileId);

    long countByUserProfileIdAndPrimaryAddressTrue(String userProfileId);
}
