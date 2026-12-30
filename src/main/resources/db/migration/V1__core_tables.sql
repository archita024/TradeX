
-- 1. Users table
CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       full_name VARCHAR(100) NOT NULL,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password_hash VARCHAR(255) NOT NULL,
                       created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 2. Wallets table
CREATE TABLE wallets (
                         user_id BIGINT PRIMARY KEY,
                         balance NUMERIC(19, 2) NOT NULL DEFAULT 0.00,
                         created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                         CONSTRAINT fk_wallet_user
                             FOREIGN KEY (user_id) REFERENCES users(id),

                         CONSTRAINT chk_wallet_balance
                             CHECK (balance >= 0)
);

-- 3. Instruments table
CREATE TABLE instruments (
                             id BIGSERIAL PRIMARY KEY,
                             symbol VARCHAR(20) NOT NULL UNIQUE,
                             name VARCHAR(150) NOT NULL,
                             exchange VARCHAR(20) NOT NULL,
                             current_price NUMERIC(19, 2) NOT NULL,
                             previous_close NUMERIC(19, 2) NOT NULL,
                             day_open NUMERIC(19, 2) NOT NULL,
                             deleted BOOLEAN NOT NULL DEFAULT FALSE,
                             created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                             CONSTRAINT chk_instrument_price
                                 CHECK (
                                     current_price > 0
                                         AND previous_close > 0
                                         AND day_open > 0
                                     )
);
