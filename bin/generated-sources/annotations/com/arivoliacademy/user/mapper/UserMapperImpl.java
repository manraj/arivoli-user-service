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
import com.arivoliacademy.user.dto.response.UserPreferenceResponse;
import com.arivoliacademy.user.dto.response.UserProfileResponse;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-18T20:33:11+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserProfileResponse toProfileResponse(UserProfileEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserProfileResponse.UserProfileResponseBuilder userProfileResponse = UserProfileResponse.builder();

        userProfileResponse.authUserId( entity.getAuthUserId() );
        userProfileResponse.createdDate( entity.getCreatedDate() );
        userProfileResponse.dateOfBirth( entity.getDateOfBirth() );
        userProfileResponse.displayName( entity.getDisplayName() );
        userProfileResponse.firstName( entity.getFirstName() );
        userProfileResponse.gender( entity.getGender() );
        userProfileResponse.id( entity.getId() );
        userProfileResponse.lastName( entity.getLastName() );
        userProfileResponse.profileImageUrl( entity.getProfileImageUrl() );
        userProfileResponse.status( entity.getStatus() );
        userProfileResponse.updatedDate( entity.getUpdatedDate() );

        return userProfileResponse.build();
    }

    @Override
    public UserContactResponse toContactResponse(UserContactEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserContactResponse.UserContactResponseBuilder userContactResponse = UserContactResponse.builder();

        userContactResponse.alternateMobileNumber( entity.getAlternateMobileNumber() );
        userContactResponse.createdDate( entity.getCreatedDate() );
        userContactResponse.email( entity.getEmail() );
        userContactResponse.id( entity.getId() );
        userContactResponse.mobileNumber( entity.getMobileNumber() );
        userContactResponse.preferredContactMethod( entity.getPreferredContactMethod() );
        userContactResponse.updatedDate( entity.getUpdatedDate() );
        userContactResponse.userProfileId( entity.getUserProfileId() );
        userContactResponse.whatsappNumber( entity.getWhatsappNumber() );

        return userContactResponse.build();
    }

    @Override
    public UserAddressResponse toAddressResponse(UserAddressEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserAddressResponse.UserAddressResponseBuilder userAddressResponse = UserAddressResponse.builder();

        userAddressResponse.addressLine1( entity.getAddressLine1() );
        userAddressResponse.addressLine2( entity.getAddressLine2() );
        userAddressResponse.addressType( entity.getAddressType() );
        userAddressResponse.city( entity.getCity() );
        userAddressResponse.country( entity.getCountry() );
        userAddressResponse.createdDate( entity.getCreatedDate() );
        userAddressResponse.district( entity.getDistrict() );
        userAddressResponse.id( entity.getId() );
        userAddressResponse.postalCode( entity.getPostalCode() );
        userAddressResponse.primaryAddress( entity.isPrimaryAddress() );
        userAddressResponse.state( entity.getState() );
        userAddressResponse.updatedDate( entity.getUpdatedDate() );
        userAddressResponse.userProfileId( entity.getUserProfileId() );

        return userAddressResponse.build();
    }

    @Override
    public List<UserAddressResponse> toAddressResponses(List<UserAddressEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<UserAddressResponse> list = new ArrayList<UserAddressResponse>( entities.size() );
        for ( UserAddressEntity userAddressEntity : entities ) {
            list.add( toAddressResponse( userAddressEntity ) );
        }

        return list;
    }

    @Override
    public UserPreferenceResponse toPreferenceResponse(UserPreferenceEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserPreferenceResponse.UserPreferenceResponseBuilder userPreferenceResponse = UserPreferenceResponse.builder();

        userPreferenceResponse.createdDate( entity.getCreatedDate() );
        userPreferenceResponse.emailNotificationEnabled( entity.isEmailNotificationEnabled() );
        userPreferenceResponse.id( entity.getId() );
        userPreferenceResponse.language( entity.getLanguage() );
        userPreferenceResponse.notificationEnabled( entity.isNotificationEnabled() );
        userPreferenceResponse.smsNotificationEnabled( entity.isSmsNotificationEnabled() );
        userPreferenceResponse.timezone( entity.getTimezone() );
        userPreferenceResponse.updatedDate( entity.getUpdatedDate() );
        userPreferenceResponse.userProfileId( entity.getUserProfileId() );
        userPreferenceResponse.whatsappNotificationEnabled( entity.isWhatsappNotificationEnabled() );

        return userPreferenceResponse.build();
    }

    @Override
    public UserProfileEntity toProfileEntity(CreateUserProfileRequest request) {
        if ( request == null ) {
            return null;
        }

        UserProfileEntity.UserProfileEntityBuilder userProfileEntity = UserProfileEntity.builder();

        userProfileEntity.dateOfBirth( request.dateOfBirth() );
        userProfileEntity.displayName( request.displayName() );
        userProfileEntity.firstName( request.firstName() );
        userProfileEntity.gender( request.gender() );
        userProfileEntity.lastName( request.lastName() );
        userProfileEntity.profileImageUrl( request.profileImageUrl() );

        return userProfileEntity.build();
    }

    @Override
    public void updateProfileEntity(UpdateUserProfileRequest request, UserProfileEntity entity) {
        if ( request == null ) {
            return;
        }

        entity.setDateOfBirth( request.dateOfBirth() );
        entity.setDisplayName( request.displayName() );
        entity.setFirstName( request.firstName() );
        entity.setGender( request.gender() );
        entity.setLastName( request.lastName() );
        entity.setProfileImageUrl( request.profileImageUrl() );
    }

    @Override
    public void updateContactEntity(UpdateUserContactRequest request, UserContactEntity entity) {
        if ( request == null ) {
            return;
        }

        entity.setAlternateMobileNumber( request.alternateMobileNumber() );
        entity.setEmail( request.email() );
        entity.setMobileNumber( request.mobileNumber() );
        entity.setPreferredContactMethod( request.preferredContactMethod() );
        entity.setWhatsappNumber( request.whatsappNumber() );
    }

    @Override
    public UserAddressEntity toAddressEntity(CreateUserAddressRequest request) {
        if ( request == null ) {
            return null;
        }

        UserAddressEntity.UserAddressEntityBuilder userAddressEntity = UserAddressEntity.builder();

        userAddressEntity.primaryAddress( request.primaryAddress() );
        userAddressEntity.addressLine1( request.addressLine1() );
        userAddressEntity.addressLine2( request.addressLine2() );
        userAddressEntity.addressType( request.addressType() );
        userAddressEntity.city( request.city() );
        userAddressEntity.country( request.country() );
        userAddressEntity.district( request.district() );
        userAddressEntity.postalCode( request.postalCode() );
        userAddressEntity.state( request.state() );

        return userAddressEntity.build();
    }

    @Override
    public void updateAddressEntity(UpdateUserAddressRequest request, UserAddressEntity entity) {
        if ( request == null ) {
            return;
        }

        entity.setAddressLine1( request.addressLine1() );
        entity.setAddressLine2( request.addressLine2() );
        entity.setAddressType( request.addressType() );
        entity.setCity( request.city() );
        entity.setCountry( request.country() );
        entity.setDistrict( request.district() );
        entity.setPostalCode( request.postalCode() );
        entity.setState( request.state() );
    }

    @Override
    public void updatePreferenceEntity(UpdateUserPreferenceRequest request, UserPreferenceEntity entity) {
        if ( request == null ) {
            return;
        }

        if ( request.emailNotificationEnabled() != null ) {
            entity.setEmailNotificationEnabled( request.emailNotificationEnabled() );
        }
        entity.setLanguage( request.language() );
        if ( request.notificationEnabled() != null ) {
            entity.setNotificationEnabled( request.notificationEnabled() );
        }
        if ( request.smsNotificationEnabled() != null ) {
            entity.setSmsNotificationEnabled( request.smsNotificationEnabled() );
        }
        entity.setTimezone( request.timezone() );
        if ( request.whatsappNotificationEnabled() != null ) {
            entity.setWhatsappNotificationEnabled( request.whatsappNotificationEnabled() );
        }
    }
}
