
-- 1. USERS
CREATE TABLE users (
                       id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(255) NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       timezone VARCHAR(60) NOT NULL DEFAULT 'Asia/Kolkata',
                       created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE UNIQUE INDEX uk_users_email_lower
    ON users (LOWER(email));


-- 2. CATEGORIES
CREATE TABLE categories (
                            id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                            user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                            name VARCHAR(100) NOT NULL,
                            slug VARCHAR(100) NOT NULL,
                            description VARCHAR(500),
                            is_system BOOLEAN NOT NULL DEFAULT FALSE,
                            created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                            CONSTRAINT uk_categories_user_slug UNIQUE (user_id, slug)
);


-- 3. ENTRIES
CREATE TABLE entries (
                         id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                         user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                         category_id UUID REFERENCES categories(id) ON DELETE SET NULL,

                         title VARCHAR(255),
                         original_text TEXT NOT NULL,

                         entry_type VARCHAR(30),
                         status VARCHAR(30) NOT NULL DEFAULT 'INBOX',
                         task_status VARCHAR(30) NOT NULL DEFAULT 'OPEN',
                         priority VARCHAR(20) NOT NULL DEFAULT 'MEDIUM',
                         privacy_level VARCHAR(20) NOT NULL DEFAULT 'NORMAL',

                         due_date TIMESTAMPTZ,
                         is_pinned BOOLEAN NOT NULL DEFAULT FALSE,

                         created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);


-- 4. INDEXES
CREATE INDEX idx_categories_user_id
    ON categories(user_id);

CREATE INDEX idx_entries_user_id
    ON entries(user_id);

CREATE INDEX idx_entries_category_id
    ON entries(category_id);

CREATE INDEX idx_entries_status
    ON entries(user_id, status);

CREATE INDEX idx_entries_created_at
    ON entries(user_id, created_at DESC);

CREATE INDEX idx_entries_due_date
    ON entries(user_id, due_date);
