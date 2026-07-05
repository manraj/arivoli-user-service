CREATE TABLE user_profiles (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    auth_user_id VARCHAR(36) NOT NULL,
    display_name VARCHAR(150) NOT NULL,
    first_name VARCHAR(100) NULL,
    last_name VARCHAR(100) NULL,
    gender VARCHAR(30) NULL,
    date_of_birth DATE NULL,
    profile_image_url VARCHAR(500) NULL,
    status VARCHAR(20) NOT NULL,
    created_by VARCHAR(100) NOT NULL,
    created_date TIMESTAMP(6) NOT NULL,
    updated_by VARCHAR(100) NULL,
    updated_date TIMESTAMP(6) NULL,
    version BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT uk_user_profiles_auth_user_id UNIQUE (auth_user_id)
);

CREATE INDEX idx_user_profiles_status ON user_profiles (status);
CREATE INDEX idx_user_profiles_created_date ON user_profiles (created_date);
