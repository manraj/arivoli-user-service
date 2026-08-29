CREATE TABLE user_addresses (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    user_profile_id VARCHAR(36) NOT NULL,
    address_type VARCHAR(20) NOT NULL,
    address_line1 VARCHAR(255) NOT NULL,
    address_line2 VARCHAR(255) NULL,
    city VARCHAR(100) NOT NULL,
    district VARCHAR(100) NULL,
    state VARCHAR(100) NOT NULL,
    country VARCHAR(100) NOT NULL,
    postal_code VARCHAR(20) NOT NULL,
    primary_address BOOLEAN NOT NULL DEFAULT FALSE,
    created_by VARCHAR(100) NOT NULL,
    created_date TIMESTAMP(6) NOT NULL,
    updated_by VARCHAR(100) NULL,
    updated_date TIMESTAMP(6) NULL,
    version BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT fk_user_addresses_profile FOREIGN KEY (user_profile_id) REFERENCES user_profiles (id)
);

CREATE INDEX idx_user_addresses_user_profile_id ON user_addresses (user_profile_id);
CREATE INDEX idx_user_addresses_primary ON user_addresses (user_profile_id, primary_address);
