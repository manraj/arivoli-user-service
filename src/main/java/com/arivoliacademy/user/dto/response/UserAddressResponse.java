package com.arivoliacademy.user.dto.response;

import com.arivoliacademy.user.domain.enums.AddressType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAddressResponse {

    private String id;
    private String userProfileId;
    private AddressType addressType;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String district;
    private String state;
    private String country;
    private String postalCode;
    private boolean primaryAddress;
    private Instant createdDate;
    private Instant updatedDate;
}
