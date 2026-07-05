package com.arivoliacademy.user.application;

import com.arivoliacademy.user.domain.entity.UserContactEntity;
import com.arivoliacademy.user.domain.entity.UserPreferenceEntity;
import com.arivoliacademy.user.domain.entity.UserProfileEntity;
import com.arivoliacademy.user.domain.enums.UserProfileStatus;
import com.arivoliacademy.user.domain.repository.UserAddressRepository;
import com.arivoliacademy.user.domain.repository.UserContactRepository;
import com.arivoliacademy.user.domain.repository.UserPreferenceRepository;
import com.arivoliacademy.user.domain.repository.UserProfileRepository;
import com.arivoliacademy.user.dto.request.CreateUserProfileRequest;
import com.arivoliacademy.user.dto.request.UpdateUserProfileRequest;
import com.arivoliacademy.user.dto.response.UserDetailsResponse;
import com.arivoliacademy.user.dto.response.UserProfileResponse;
import com.arivoliacademy.user.mapper.UserMapper;
import com.arivoliacademy.maan.core.exception.ConflictException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UserContactRepository userContactRepository;
    private final UserPreferenceRepository userPreferenceRepository;
    private final UserAddressRepository userAddressRepository;
    private final UserProfileAccessHelper profileAccessHelper;
    private final UserMapper userMapper;

    @Transactional
    public UserProfileResponse createProfile(CreateUserProfileRequest request) {
        String authUserId = profileAccessHelper.currentAuthUserId();
        if (userProfileRepository.existsByAuthUserId(authUserId)) {
            throw new ConflictException("User profile already exists for this account");
        }

        UserProfileEntity profile = userMapper.toProfileEntity(request);
        profile.setAuthUserId(authUserId);
        profile.setStatus(UserProfileStatus.ACTIVE);
        profile = userProfileRepository.save(profile);

        userContactRepository.save(UserContactEntity.builder()
                .userProfileId(profile.getId())
                .build());

        userPreferenceRepository.save(UserPreferenceEntity.builder()
                .userProfileId(profile.getId())
                .language("en")
                .timezone("UTC")
                .notificationEnabled(true)
                .emailNotificationEnabled(true)
                .smsNotificationEnabled(false)
                .whatsappNotificationEnabled(false)
                .build());

        return userMapper.toProfileResponse(profile);
    }

    @Transactional(readOnly = true)
    public UserDetailsResponse getMyProfile() {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        return buildDetails(profile);
    }

    @Transactional(readOnly = true)
    public UserDetailsResponse getProfileByAuthUserId(String authUserId) {
        UserProfileEntity profile = profileAccessHelper.requireProfileByAuthUserId(authUserId);
        return buildDetails(profile);
    }

    @Transactional
    public UserProfileResponse updateMyProfile(UpdateUserProfileRequest request) {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        userMapper.updateProfileEntity(request, profile);
        return userMapper.toProfileResponse(userProfileRepository.save(profile));
    }

    @Transactional
    public UserProfileResponse activateProfile(String authUserId) {
        UserProfileEntity profile = profileAccessHelper.requireProfileByAuthUserId(authUserId);
        profile.setStatus(UserProfileStatus.ACTIVE);
        return userMapper.toProfileResponse(userProfileRepository.save(profile));
    }

    @Transactional
    public UserProfileResponse deactivateProfile(String authUserId) {
        UserProfileEntity profile = profileAccessHelper.requireProfileByAuthUserId(authUserId);
        profile.setStatus(UserProfileStatus.INACTIVE);
        return userMapper.toProfileResponse(userProfileRepository.save(profile));
    }

    private UserDetailsResponse buildDetails(UserProfileEntity profile) {
        UserContactEntity contact = userContactRepository.findByUserProfileId(profile.getId()).orElse(null);
        UserPreferenceEntity preference = userPreferenceRepository.findByUserProfileId(profile.getId()).orElse(null);
        return userMapper.toDetailsResponse(
                profile,
                contact,
                userAddressRepository.findByUserProfileId(profile.getId()),
                preference
        );
    }
}
