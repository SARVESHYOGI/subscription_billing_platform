-- =========================
-- TENANT (Company)
-- =========================
CREATE TABLE tenant (
    id           UUID PRIMARY KEY,
    name         VARCHAR(255) NOT NULL UNIQUE,
    api_key      VARCHAR(255) NOT NULL UNIQUE,
    status       VARCHAR(50)  NOT NULL,
    created_at   TIMESTAMP    NOT NULL,
    updated_at   TIMESTAMP    NOT NULL
);

-- =========================
-- USER (Normal End User)
-- =========================
CREATE TABLE users (
    id           UUID PRIMARY KEY,
    tenant_id    UUID NOT NULL,
    email        VARCHAR(255) NOT NULL,
    created_at   TIMESTAMP    NOT NULL,
    updated_at   TIMESTAMP    NOT NULL,

    CONSTRAINT fk_user_tenant
        FOREIGN KEY (tenant_id)
        REFERENCES tenant(id)
        ON DELETE CASCADE
);

-- =========================
-- PLAN (Created by Tenant)
-- =========================
CREATE TABLE plan (
    id             UUID PRIMARY KEY,
    tenant_id      UUID NOT NULL,
    name           VARCHAR(255) NOT NULL,
    price          DECIMAL(10,2) NOT NULL,
    duration_days  INT NOT NULL,
    active         BOOLEAN NOT NULL,
    created_at     TIMESTAMP NOT NULL,
    updated_at     TIMESTAMP NOT NULL,

    CONSTRAINT fk_plan_tenant
        FOREIGN KEY (tenant_id)
        REFERENCES tenant(id)
        ON DELETE CASCADE
);

-- =========================
-- SUBSCRIPTION (User ↔ Plan)
-- =========================
CREATE TABLE subscription (
    id           UUID PRIMARY KEY,
    tenant_id    UUID NOT NULL,
    user_id      UUID NOT NULL,
    plan_id      UUID NOT NULL,
    status       VARCHAR(50) NOT NULL,
    start_date   TIMESTAMP,
    end_date     TIMESTAMP,
    created_at   TIMESTAMP NOT NULL,
    updated_at   TIMESTAMP NOT NULL,

    CONSTRAINT fk_subscription_tenant
        FOREIGN KEY (tenant_id)
        REFERENCES tenant(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_subscription_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_subscription_plan
        FOREIGN KEY (plan_id)
        REFERENCES plan(id)
        ON DELETE CASCADE
);

-- =========================
-- PAYMENT (User → Tenant OR Tenant → Platform)
-- =========================
CREATE TABLE payment (
    id               UUID PRIMARY KEY,
    tenant_id        UUID NOT NULL,
    subscription_id  UUID,
    amount           DECIMAL(10,2) NOT NULL,
    payer_type       VARCHAR(50) NOT NULL, -- USER / TENANT
    status           VARCHAR(50) NOT NULL, -- SUCCESS / FAILED
    created_at       TIMESTAMP NOT NULL,
    updated_at       TIMESTAMP NOT NULL,

    CONSTRAINT fk_payment_tenant
        FOREIGN KEY (tenant_id)
        REFERENCES tenant(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_payment_subscription
        FOREIGN KEY (subscription_id)
        REFERENCES subscription(id)
        ON DELETE SET NULL
);


CREATE INDEX idx_user_tenant_id ON users(tenant_id);
CREATE INDEX idx_plan_tenant_id ON plan(tenant_id);
CREATE INDEX idx_subscription_tenant_id ON subscription(tenant_id);
CREATE INDEX idx_subscription_user_id ON subscription(user_id);
CREATE INDEX idx_payment_tenant_id ON payment(tenant_id);
