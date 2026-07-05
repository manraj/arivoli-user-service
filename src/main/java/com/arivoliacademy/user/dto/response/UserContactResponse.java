package com.arivoliacademy.user.dto.response;

import com.arivoliacademy.user.domain.enums.PreferredContactMethod;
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
public class UserContactResponse {

    private String id;
    private String userProfileId;
    private String email;
    private String mobileNumber;
    private String alternateMobileNumber;
    private String whatsappNumber;
    private PreferredContactMethod preferredContactMethod;
    private Instant createdDate;
    private Instant updatedDate;
}
