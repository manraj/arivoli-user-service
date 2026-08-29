CREATE TABLE user_preferences (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    user_profile_id VARCHAR(36) NOT NULL,
    language VARCHAR(10) NULL,
    timezone VARCHAR(50) NULL,
    notification_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    email_notification_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    sms_notification_enabled BOOLEAN NOT NULL DEFAULT FALSE,
    whatsapp_notification_enabled BOOLEAN NOT NULL DEFAULT FALSE,
    created_by VARCHAR(100) NOT NULL,
    created_date TIMESTAMP(6) NOT NULL,
    updated_by VARCHAR(100) NULL,
    updated_date TIMESTAMP(6) NULL,
    version BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT uk_user_preferences_user_profile_id UNIQUE (user_profile_id),
    CONSTRAINT fk_user_preferences_profile FOREIGN KEY (user_profile_id) REFERENCES user_profiles (id)
);

CREATE INDEX idx_user_preferences_user_profile_id ON user_preferences (user_profile_id);
