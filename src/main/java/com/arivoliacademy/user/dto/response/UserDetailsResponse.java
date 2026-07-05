package com.arivoliacademy.user.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDetailsResponse {

    private UserProfileResponse profile;
    private UserContactResponse contact;
    private List<UserAddressResponse> addresses;
    private UserPreferenceResponse preference;
}
