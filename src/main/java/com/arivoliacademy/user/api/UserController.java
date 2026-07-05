package com.arivoliacademy.user.api;

import com.arivoliacademy.user.application.UserAddressService;
import com.arivoliacademy.user.application.UserContactService;
import com.arivoliacademy.user.application.UserPreferenceService;
import com.arivoliacademy.user.application.UserProfileService;
import com.arivoliacademy.user.config.UserPermissions;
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
import com.arivoliacademy.maan.core.api.ApiResponse;
import com.arivoliacademy.maan.web.helper.ApiResponseHelper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserProfileService userProfileService;
    private final UserContactService userContactService;
    private final UserAddressService userAddressService;
    private final UserPreferenceService userPreferenceService;

    @GetMapping("/me")
    @PreAuthorize("hasAuthority('" + UserPermissions.VIEW + "')")
    public ApiResponse<UserDetailsResponse> getMyProfile() {
        return ApiResponse.success(userProfileService.getMyProfile());
    }

    @PostMapping("/me/profile")
    @PreAuthorize("hasAuthority('" + UserPermissions.CREATE + "')")
    public ResponseEntity<ApiResponse<UserProfileResponse>> createMyProfile(
            @Valid @RequestBody CreateUserProfileRequest request
    ) {
        return ApiResponseHelper.created(userProfileService.createProfile(request));
    }

    @PutMapping("/me/profile")
    @PreAuthorize("hasAuthority('" + UserPermissions.UPDATE + "')")
    public ApiResponse<UserProfileResponse> updateMyProfile(@Valid @RequestBody UpdateUserProfileRequest request) {
        return ApiResponse.success(userProfileService.updateMyProfile(request));
    }

    @GetMapping("/me/contact")
    @PreAuthorize("hasAuthority('" + UserPermissions.VIEW + "')")
    public ApiResponse<UserContactResponse> getMyContact() {
        return ApiResponse.success(userContactService.getMyContact());
    }

    @PutMapping("/me/contact")
    @PreAuthorize("hasAuthority('" + UserPermissions.UPDATE + "')")
    public ApiResponse<UserContactResponse> updateMyContact(@Valid @RequestBody UpdateUserContactRequest request) {
        return ApiResponse.success(userContactService.updateMyContact(request));
    }

    @GetMapping("/me/addresses")
    @PreAuthorize("hasAuthority('" + UserPermissions.VIEW + "')")
    public ApiResponse<List<UserAddressResponse>> getMyAddresses() {
        return ApiResponse.success(userAddressService.getMyAddresses());
    }

    @PostMapping("/me/addresses")
    @PreAuthorize("hasAuthority('" + UserPermissions.UPDATE + "')")
    public ResponseEntity<ApiResponse<UserAddressResponse>> addAddress(
            @Valid @RequestBody CreateUserAddressRequest request
    ) {
        return ApiResponseHelper.created(userAddressService.addAddress(request));
    }

    @PutMapping("/me/addresses/{addressId}")
    @PreAuthorize("hasAuthority('" + UserPermissions.UPDATE + "')")
    public ApiResponse<UserAddressResponse> updateAddress(
            @PathVariable String addressId,
            @Valid @RequestBody UpdateUserAddressRequest request
    ) {
        return ApiResponse.success(userAddressService.updateAddress(addressId, request));
    }

    @DeleteMapping("/me/addresses/{addressId}")
    @PreAuthorize("hasAuthority('" + UserPermissions.UPDATE + "')")
    public ApiResponse<Void> deleteAddress(@PathVariable String addressId) {
        userAddressService.deleteAddress(addressId);
        return ApiResponse.success("Address deleted successfully", null);
    }

    @PutMapping("/me/addresses/{addressId}/primary")
    @PreAuthorize("hasAuthority('" + UserPermissions.UPDATE + "')")
    public ApiResponse<UserAddressResponse> setPrimaryAddress(@PathVariable String addressId) {
        return ApiResponse.success(userAddressService.setPrimaryAddress(addressId));
    }

    @GetMapping("/me/preferences")
    @PreAuthorize("hasAuthority('" + UserPermissions.VIEW + "')")
    public ApiResponse<UserPreferenceResponse> getMyPreference() {
        return ApiResponse.success(userPreferenceService.getMyPreference());
    }

    @PutMapping("/me/preferences")
    @PreAuthorize("hasAuthority('" + UserPermissions.UPDATE + "')")
    public ApiResponse<UserPreferenceResponse> updateMyPreference(
            @Valid @RequestBody UpdateUserPreferenceRequest request
    ) {
        return ApiResponse.success(userPreferenceService.updateMyPreference(request));
    }

    @GetMapping("/{authUserId}")
    @PreAuthorize("hasAuthority('" + UserPermissions.ADMIN_VIEW + "')")
    public ApiResponse<UserDetailsResponse> getProfileByAuthUserId(@PathVariable String authUserId) {
        return ApiResponse.success(userProfileService.getProfileByAuthUserId(authUserId));
    }

    @PutMapping("/{authUserId}/activate")
    @PreAuthorize("hasAuthority('" + UserPermissions.ADMIN_UPDATE + "')")
    public ApiResponse<UserProfileResponse> activateProfile(@PathVariable String authUserId) {
        return ApiResponse.success(userProfileService.activateProfile(authUserId));
    }

    @PutMapping("/{authUserId}/deactivate")
    @PreAuthorize("hasAuthority('" + UserPermissions.ADMIN_UPDATE + "')")
    public ApiResponse<UserProfileResponse> deactivateProfile(@PathVariable String authUserId) {
        return ApiResponse.success(userProfileService.deactivateProfile(authUserId));
    }
}
