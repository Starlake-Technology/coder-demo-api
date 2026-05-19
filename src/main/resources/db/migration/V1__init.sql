CREATE TABLE clients (
    id        BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name  VARCHAR(100) NOT NULL,
    email      VARCHAR(255) NOT NULL UNIQUE,
    phone      VARCHAR(50),
    address    TEXT
);

CREATE TABLE cases (
    id          BIGSERIAL PRIMARY KEY,
    case_number VARCHAR(50)  NOT NULL UNIQUE,
    title       VARCHAR(255) NOT NULL,
    description TEXT,
    status      VARCHAR(50)  NOT NULL DEFAULT 'OPEN',
    case_type   VARCHAR(50)  NOT NULL,
    opened_date DATE         NOT NULL DEFAULT CURRENT_DATE,
    closed_date DATE,
    client_id   BIGINT REFERENCES clients (id)
);

CREATE INDEX idx_cases_status    ON cases (status);
CREATE INDEX idx_cases_case_type ON cases (case_type);
CREATE INDEX idx_cases_client_id ON cases (client_id);

-- Seed data
INSERT INTO clients (first_name, last_name, email, phone, address)
VALUES ('James',  'Mitchell', 'james.mitchell@example.com', '555-0101', '123 Oak Street, Springfield'),
       ('Sarah',  'Chen',     'sarah.chen@example.com',     '555-0102', '456 Maple Avenue, Riverside'),
       ('Robert', 'Okafor',   'robert.okafor@example.com',  '555-0103', '789 Pine Road, Lakewood');

INSERT INTO cases (case_number, title, description, status, case_type, opened_date, client_id)
VALUES ('CASE-2024-001', 'Mitchell v. Riverside Corp',  'Employment discrimination claim filed against employer.', 'IN_PROGRESS', 'EMPLOYMENT', '2024-01-15', 1),
       ('CASE-2024-002', 'Chen Estate Planning',        'Trust and estate planning for family assets.',            'OPEN',        'CIVIL',       '2024-02-20', 2),
       ('CASE-2024-003', 'Okafor Corporate Formation',  'Incorporation of new technology startup.',                'CLOSED',      'CORPORATE',   '2024-03-01', 3);

UPDATE cases SET closed_date = '2024-04-15' WHERE case_number = 'CASE-2024-003';
