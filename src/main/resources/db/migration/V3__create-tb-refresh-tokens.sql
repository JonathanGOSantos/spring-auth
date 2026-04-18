CREATE TABLE tb_refresh_tokens(
    user_id UUID NOT NULL REFERENCES tb_users(id) ON DELETE CASCADE,
    device_id VARCHAR(255) NOT NULL,
    token VARCHAR(255) UNIQUE NOT NULL,
    CONSTRAINT tb_refresh_tokens_pkey PRIMARY KEY (user_id, device_id)
);