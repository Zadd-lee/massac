-- 사용자. 로그인 정보(아이디, 비밀번호)는 여기에 두지 않고 basic_auth에 따로 둔다 (docs/erd.md 2.1)
CREATE TABLE users (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    name        VARCHAR(50)  NOT NULL,
    phone       VARCHAR(20)  NOT NULL,
    email       VARCHAR(255) NOT NULL,
    status      VARCHAR(20)  NOT NULL,
    created_at  DATETIME(6),
    modified_at DATETIME(6),
    created_by  VARCHAR(255),
    modified_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT uk_users_email UNIQUE (email)
);
