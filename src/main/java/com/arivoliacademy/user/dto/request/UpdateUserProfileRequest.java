package com.arivoliacademy.user.dto.request;

import com.arivoliacademy.user.domain.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UpdateUserProfileRequest(
        @NotBlank @Size(max = 150) String displayName,
        @Size(max = 100) String firstName,
        @Size(max = 100) String lastName,
        Gender gender,
        LocalDate dateOfBirth,
        @Size(max = 500) String profileImageUrl
) {
}
