package com.arivoliacademy.user.mapper;

import com.arivoliacademy.user.domain.entity.UserAddressEntity;
import com.arivoliacademy.user.domain.entity.UserContactEntity;
import com.arivoliacademy.user.domain.entity.UserPreferenceEntity;
import com.arivoliacademy.user.domain.entity.UserProfileEntity;
import com.arivoliacademy.user.dto.request.CreateUserAddressRequest;
import com.arivoliacademy.user.dto.request.CreateUserProfileRequest;
import com.arivoliacademy.user.dto.request.UpdateUserAddressRequest;
import com.arivoliacademy.user.dto.request.UpdateUserContactRequest;
import com.arivoliacademy.user.dto.request.UpdateUserPreferenceRequest;
import com.arivoliacademy.user.dto.request.UpdateUserProfileRequest;
import com.arivoliacademy.user.dto.response.UserAddressResponse;
import com.arivoliacademy.user.dto.response.UserContactResponse;
import com.arivoliacademy.user.dto.response.UserDetailsResponse;
import com.arivoliacademy.user.dto.response.UserPreferenceResponse;
import com.arivoliacademy.user.dto.response.UserProfileResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserProfileResponse toProfileResponse(UserProfileEntity entity);

    UserContactResponse toContactResponse(UserContactEntity entity);

    UserAddressResponse toAddressResponse(UserAddressEntity entity);

    List<UserAddressResponse> toAddressResponses(List<UserAddressEntity> entities);

    UserPreferenceResponse toPreferenceResponse(UserPreferenceEntity entity);

    default UserDetailsResponse toDetailsResponse(
            UserProfileEntity profile,
            UserContactEntity contact,
            List<UserAddressEntity> addresses,
            UserPreferenceEntity preference
    ) {
        return UserDetailsResponse.builder()
                .profile(toProfileResponse(profile))
                .contact(contact != null ? toContactResponse(contact) : null)
                .addresses(toAddressResponses(addresses))
                .preference(preference != null ? toPreferenceResponse(preference) : null)
                .build();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "authUserId", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    UserProfileEntity toProfileEntity(CreateUserProfileRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "authUserId", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateProfileEntity(UpdateUserProfileRequest request, @MappingTarget UserProfileEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "userProfileId", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateContactEntity(UpdateUserContactRequest request, @MappingTarget UserContactEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "userProfileId", ignore = true)
    @Mapping(target = "primaryAddress", source = "primaryAddress")
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    UserAddressEntity toAddressEntity(CreateUserAddressRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "userProfileId", ignore = true)
    @Mapping(target = "primaryAddress", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateAddressEntity(UpdateUserAddressRequest request, @MappingTarget UserAddressEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "userProfileId", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updatePreferenceEntity(UpdateUserPreferenceRequest request, @MappingTarget UserPreferenceEntity entity);
}
