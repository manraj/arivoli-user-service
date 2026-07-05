package com.arivoliacademy.user.application;

import com.arivoliacademy.user.domain.entity.UserPreferenceEntity;
import com.arivoliacademy.user.domain.entity.UserProfileEntity;
import com.arivoliacademy.user.domain.repository.UserPreferenceRepository;
import com.arivoliacademy.user.dto.request.UpdateUserPreferenceRequest;
import com.arivoliacademy.user.dto.response.UserPreferenceResponse;
import com.arivoliacademy.user.mapper.UserMapper;
import com.arivoliacademy.maan.core.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserPreferenceService {

    private final UserPreferenceRepository userPreferenceRepository;
    private final UserProfileAccessHelper profileAccessHelper;
    private final UserMapper userMapper;

    @Transactional(readOnly = true)
    public UserPreferenceResponse getMyPreference() {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        UserPreferenceEntity preference = userPreferenceRepository.findByUserProfileId(profile.getId())
                .orElseThrow(() -> new ResourceNotFoundException("UserPreference", profile.getId()));
        return userMapper.toPreferenceResponse(preference);
    }

    @Transactional
    public UserPreferenceResponse updateMyPreference(UpdateUserPreferenceRequest request) {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        UserPreferenceEntity preference = userPreferenceRepository.findByUserProfileId(profile.getId())
                .orElseThrow(() -> new ResourceNotFoundException("UserPreference", profile.getId()));
        userMapper.updatePreferenceEntity(request, preference);
        return userMapper.toPreferenceResponse(userPreferenceRepository.save(preference));
    }
}
