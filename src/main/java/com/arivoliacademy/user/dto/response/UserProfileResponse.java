package com.arivoliacademy.user.dto.response;

import com.arivoliacademy.user.domain.enums.Gender;
import com.arivoliacademy.user.domain.enums.UserProfileStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileResponse {

    private String id;
    private String authUserId;
    private String displayName;
    private String firstName;
    private String lastName;
    private Gender gender;
    private LocalDate dateOfBirth;
    private String profileImageUrl;
    private UserProfileStatus status;
    private Instant createdDate;
    private Instant updatedDate;
}
