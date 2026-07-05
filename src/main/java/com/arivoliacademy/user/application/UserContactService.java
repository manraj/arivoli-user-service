package com.arivoliacademy.user.application;

import com.arivoliacademy.user.domain.entity.UserContactEntity;
import com.arivoliacademy.user.domain.entity.UserProfileEntity;
import com.arivoliacademy.user.domain.repository.UserContactRepository;
import com.arivoliacademy.user.dto.request.UpdateUserContactRequest;
import com.arivoliacademy.user.dto.response.UserContactResponse;
import com.arivoliacademy.user.mapper.UserMapper;
import com.arivoliacademy.maan.core.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserContactService {

    private final UserContactRepository userContactRepository;
    private final UserProfileAccessHelper profileAccessHelper;
    private final UserMapper userMapper;

    @Transactional(readOnly = true)
    public UserContactResponse getMyContact() {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        UserContactEntity contact = userContactRepository.findByUserProfileId(profile.getId())
                .orElseThrow(() -> new ResourceNotFoundException("UserContact", profile.getId()));
        return userMapper.toContactResponse(contact);
    }

    @Transactional
    public UserContactResponse updateMyContact(UpdateUserContactRequest request) {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        UserContactEntity contact = userContactRepository.findByUserProfileId(profile.getId())
                .orElseThrow(() -> new ResourceNotFoundException("UserContact", profile.getId()));
        userMapper.updateContactEntity(request, contact);
        return userMapper.toContactResponse(userContactRepository.save(contact));
    }
}
