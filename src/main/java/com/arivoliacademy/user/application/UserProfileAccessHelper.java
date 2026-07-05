package com.arivoliacademy.user.application;

import com.arivoliacademy.user.domain.entity.UserProfileEntity;
import com.arivoliacademy.user.domain.repository.UserProfileRepository;
import com.arivoliacademy.maan.core.exception.ResourceNotFoundException;
import com.arivoliacademy.maan.security.context.CurrentUserContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserProfileAccessHelper {

    private final UserProfileRepository userProfileRepository;

    public String currentAuthUserId() {
        return CurrentUserContext.getRequiredUser().userId();
    }

    public UserProfileEntity requireProfileForCurrentUser() {
        return userProfileRepository.findByAuthUserId(currentAuthUserId())
                .orElseThrow(() -> new ResourceNotFoundException("UserProfile", currentAuthUserId()));
    }

    public UserProfileEntity requireProfileByAuthUserId(String authUserId) {
        return userProfileRepository.findByAuthUserId(authUserId)
                .orElseThrow(() -> new ResourceNotFoundException("UserProfile", authUserId));
    }
}
