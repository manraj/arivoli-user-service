package com.arivoliacademy.user.dto.request;

import com.arivoliacademy.user.domain.enums.PreferredContactMethod;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UpdateUserContactRequest(
        @Email @Size(max = 255) String email,
        @Size(max = 20) String mobileNumber,
        @Size(max = 20) String alternateMobileNumber,
        @Size(max = 20) String whatsappNumber,
        PreferredContactMethod preferredContactMethod
) {
}
