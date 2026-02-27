CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    description VARCHAR(255),
    amount NUMERIC(15,2) NOT NULL,
    date DATE NOT NULL,
    type VARCHAR(20) NOT NULL,
    income_category VARCHAR(100),
    expense_label VARCHAR(100),
    user_id UUID NOT NULL,

    CONSTRAINT fk_transactions_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

-- Índices para melhorar performance
CREATE INDEX idx_transactions_user_id ON transactions(user_id);
CREATE INDEX idx_transactions_date ON transactions(date DESC);

