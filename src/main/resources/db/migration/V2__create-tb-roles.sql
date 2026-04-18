CREATE TABLE tb_roles(
  id SERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE tb_user_roles(
  user_id UUID REFERENCES tb_users(id) ON DELETE CASCADE,
  role_id SERIAL REFERENCES tb_roles(id) ON DELETE CASCADE,
  PRIMARY KEY (user_id, role_id)
);

INSERT INTO tb_roles(name) VALUES ('ADMIN'), ('USER');