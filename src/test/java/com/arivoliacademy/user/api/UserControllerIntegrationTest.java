package com.arivoliacademy.user.api;

import com.arivoliacademy.user.domain.repository.UserAddressRepository;
import com.arivoliacademy.user.domain.repository.UserProfileRepository;
import com.arivoliacademy.user.support.UserTestJwtSupport;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private UserAddressRepository userAddressRepository;

    @Test
    void createProfileSuccess() throws Exception {
        String authUserId = UserTestJwtSupport.randomAuthUserId();
        String token = UserTestJwtSupport.userToken(authUserId);

        mockMvc.perform(post("/v1/users/me/profile")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "displayName": "Demo User",
                                  "firstName": "Demo",
                                  "lastName": "User"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.authUserId").value(authUserId));

        assertThat(userProfileRepository.findByAuthUserId(authUserId)).isPresent();
    }

    @Test
    void duplicateProfileBlocked() throws Exception {
        String authUserId = UserTestJwtSupport.randomAuthUserId();
        String token = UserTestJwtSupport.userToken(authUserId);
        createProfile(token);

        mockMvc.perform(post("/v1/users/me/profile")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"displayName":"Another Profile"}
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    void getMyProfileSuccess() throws Exception {
        String authUserId = UserTestJwtSupport.randomAuthUserId();
        String token = UserTestJwtSupport.userToken(authUserId);
        createProfile(token);

        mockMvc.perform(get("/v1/users/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.profile.authUserId").value(authUserId));
    }

    @Test
    void updateMyProfileSuccess() throws Exception {
        String authUserId = UserTestJwtSupport.randomAuthUserId();
        String token = UserTestJwtSupport.userToken(authUserId);
        createProfile(token);

        mockMvc.perform(put("/v1/users/me/profile")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "displayName": "Updated User",
                                  "firstName": "Updated"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.displayName").value("Updated User"));
    }

    @Test
    void updateContactSuccess() throws Exception {
        String token = UserTestJwtSupport.userToken(UserTestJwtSupport.randomAuthUserId());
        createProfile(token);

        mockMvc.perform(put("/v1/users/me/contact")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "email": "demo@example.com",
                                  "mobileNumber": "9876543210",
                                  "preferredContactMethod": "EMAIL"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.email").value("demo@example.com"));
    }

    @Test
    void addAddressSuccess() throws Exception {
        String token = UserTestJwtSupport.userToken(UserTestJwtSupport.randomAuthUserId());
        createProfile(token);

        mockMvc.perform(post("/v1/users/me/addresses")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "addressType": "HOME",
                                  "addressLine1": "123 Main Street",
                                  "city": "Chennai",
                                  "state": "Tamil Nadu",
                                  "country": "India",
                                  "postalCode": "600001",
                                  "primaryAddress": true
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.primaryAddress").value(true));
    }

    @Test
    void setPrimaryAddressSuccess() throws Exception {
        String authUserId = UserTestJwtSupport.randomAuthUserId();
        String token = UserTestJwtSupport.userToken(authUserId);
        createProfile(token);
        String firstAddressId = addAddress(token, "First Street", false);
        String secondAddressId = addAddress(token, "Second Street", false);

        mockMvc.perform(put("/v1/users/me/addresses/" + secondAddressId + "/primary")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.primaryAddress").value(true));

        var profile = userProfileRepository.findByAuthUserId(authUserId).orElseThrow();
        long primaryCount = userAddressRepository.findByUserProfileId(profile.getId()).stream()
                .filter(address -> address.isPrimaryAddress())
                .count();
        assertThat(primaryCount).isEqualTo(1);
        assertThat(userAddressRepository.findById(firstAddressId).orElseThrow().isPrimaryAddress()).isFalse();
    }

    @Test
    void onlyOnePrimaryAddressAllowed() throws Exception {
        String authUserId = UserTestJwtSupport.randomAuthUserId();
        String token = UserTestJwtSupport.userToken(authUserId);
        createProfile(token);
        addAddress(token, "First Street", true);
        addAddress(token, "Second Street", true);

        var profile = userProfileRepository.findByAuthUserId(authUserId).orElseThrow();
        long primaryCount = userAddressRepository.findByUserProfileId(profile.getId()).stream()
                .filter(address -> address.isPrimaryAddress())
                .count();
        assertThat(primaryCount).isEqualTo(1);
    }

    @Test
    void updatePreferencesSuccess() throws Exception {
        String token = UserTestJwtSupport.userToken(UserTestJwtSupport.randomAuthUserId());
        createProfile(token);

        mockMvc.perform(put("/v1/users/me/preferences")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "language": "en",
                                  "timezone": "Asia/Kolkata",
                                  "notificationEnabled": true,
                                  "emailNotificationEnabled": true,
                                  "smsNotificationEnabled": false,
                                  "whatsappNotificationEnabled": true
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.timezone").value("Asia/Kolkata"));
    }

    @Test
    void adminGetProfileSuccess() throws Exception {
        String authUserId = UserTestJwtSupport.randomAuthUserId();
        String userToken = UserTestJwtSupport.userToken(authUserId);
        createProfile(userToken);

        String adminToken = UserTestJwtSupport.adminToken(UserTestJwtSupport.randomAuthUserId());
        mockMvc.perform(get("/v1/users/" + authUserId)
                        .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.profile.authUserId").value(authUserId));
    }

    @Test
    void unauthorizedAccessBlocked() throws Exception {
        String authUserId = UserTestJwtSupport.randomAuthUserId();
        String token = UserTestJwtSupport.tokenWithoutPermissions(authUserId);

        mockMvc.perform(get("/v1/users/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    private void createProfile(String token) throws Exception {
        mockMvc.perform(post("/v1/users/me/profile")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"displayName":"Demo User"}
                                """))
                .andExpect(status().isCreated());
    }

    private String addAddress(String token, String line1, boolean primary) throws Exception {
        var result = mockMvc.perform(post("/v1/users/me/addresses")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "addressType": "HOME",
                                  "addressLine1": "%s",
                                  "city": "Chennai",
                                  "state": "Tamil Nadu",
                                  "country": "India",
                                  "postalCode": "600001",
                                  "primaryAddress": %s
                                }
                                """.formatted(line1, primary)))
                .andExpect(status().isCreated())
                .andReturn();

        JsonNode data = objectMapper.readTree(result.getResponse().getContentAsString()).path("data");
        return data.path("id").asText();
    }
}
