package com.arivoliacademy.user.application;

import com.arivoliacademy.user.domain.entity.UserAddressEntity;
import com.arivoliacademy.user.domain.entity.UserProfileEntity;
import com.arivoliacademy.user.domain.repository.UserAddressRepository;
import com.arivoliacademy.user.dto.request.CreateUserAddressRequest;
import com.arivoliacademy.user.dto.request.UpdateUserAddressRequest;
import com.arivoliacademy.user.dto.response.UserAddressResponse;
import com.arivoliacademy.user.mapper.UserMapper;
import com.arivoliacademy.maan.core.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserAddressService {

    private final UserAddressRepository userAddressRepository;
    private final UserProfileAccessHelper profileAccessHelper;
    private final UserMapper userMapper;

    @Transactional(readOnly = true)
    public List<UserAddressResponse> getMyAddresses() {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        return userMapper.toAddressResponses(userAddressRepository.findByUserProfileId(profile.getId()));
    }

    @Transactional
    public UserAddressResponse addAddress(CreateUserAddressRequest request) {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        boolean hasAddresses = !userAddressRepository.findByUserProfileId(profile.getId()).isEmpty();

        if (!hasAddresses) {
            UserAddressEntity address = userMapper.toAddressEntity(request);
            address.setUserProfileId(profile.getId());
            address.setPrimaryAddress(true);
            return userMapper.toAddressResponse(userAddressRepository.save(address));
        }

        if (request.primaryAddress()) {
            clearPrimaryAddress(profile.getId());
        }

        UserAddressEntity address = userMapper.toAddressEntity(request);
        address.setUserProfileId(profile.getId());
        return userMapper.toAddressResponse(userAddressRepository.save(address));
    }

    @Transactional
    public UserAddressResponse updateAddress(String addressId, UpdateUserAddressRequest request) {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        UserAddressEntity address = requireOwnedAddress(profile.getId(), addressId);
        userMapper.updateAddressEntity(request, address);
        return userMapper.toAddressResponse(userAddressRepository.save(address));
    }

    @Transactional
    public void deleteAddress(String addressId) {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        UserAddressEntity address = requireOwnedAddress(profile.getId(), addressId);
        boolean wasPrimary = address.isPrimaryAddress();
        userAddressRepository.delete(address);

        if (wasPrimary) {
            List<UserAddressEntity> remaining = userAddressRepository.findByUserProfileId(profile.getId());
            if (!remaining.isEmpty()) {
                UserAddressEntity nextPrimary = remaining.getFirst();
                nextPrimary.setPrimaryAddress(true);
                userAddressRepository.save(nextPrimary);
            }
        }
    }

    @Transactional
    public UserAddressResponse setPrimaryAddress(String addressId) {
        UserProfileEntity profile = profileAccessHelper.requireProfileForCurrentUser();
        UserAddressEntity address = requireOwnedAddress(profile.getId(), addressId);
        clearPrimaryAddress(profile.getId());
        address.setPrimaryAddress(true);
        return userMapper.toAddressResponse(userAddressRepository.save(address));
    }

    private UserAddressEntity requireOwnedAddress(String profileId, String addressId) {
        UserAddressEntity address = userAddressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("UserAddress", addressId));
        if (!profileId.equals(address.getUserProfileId())) {
            throw new ResourceNotFoundException("UserAddress", addressId);
        }
        return address;
    }

    private void clearPrimaryAddress(String profileId) {
        userAddressRepository.findByUserProfileIdAndPrimaryAddressTrue(profileId)
                .ifPresent(existing -> {
                    existing.setPrimaryAddress(false);
                    userAddressRepository.save(existing);
                });
    }
}
