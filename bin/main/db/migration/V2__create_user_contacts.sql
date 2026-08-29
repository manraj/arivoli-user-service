CREATE TABLE user_contacts (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    user_profile_id VARCHAR(36) NOT NULL,
    email VARCHAR(255) NULL,
    mobile_number VARCHAR(20) NULL,
    alternate_mobile_number VARCHAR(20) NULL,
    whatsapp_number VARCHAR(20) NULL,
    preferred_contact_method VARCHAR(20) NULL,
    created_by VARCHAR(100) NOT NULL,
    created_date TIMESTAMP(6) NOT NULL,
    updated_by VARCHAR(100) NULL,
    updated_date TIMESTAMP(6) NULL,
    version BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT uk_user_contacts_user_profile_id UNIQUE (user_profile_id),
    CONSTRAINT fk_user_contacts_profile FOREIGN KEY (user_profile_id) REFERENCES user_profiles (id)
);

CREATE INDEX idx_user_contacts_user_profile_id ON user_contacts (user_profile_id);
