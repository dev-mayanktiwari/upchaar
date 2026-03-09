CREATE TABLE doctors
(
    id             VARCHAR(255) NOT NULL,
    created_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    full_name      VARCHAR(255) NOT NULL,
    specialisation VARCHAR(255) NOT NULL,
    gender         VARCHAR(255) NOT NULL,
    license_number VARCHAR(255),
    is_approved    BOOLEAN      NOT NULL,
    fk_user_id     VARCHAR(255) NOT NULL,
    fk_hospital_id VARCHAR(255) NOT NULL,
    CONSTRAINT pk_doctors PRIMARY KEY (id)
);

CREATE TABLE hospital_admins
(
    id             VARCHAR(255) NOT NULL,
    created_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    admin_name     VARCHAR(255) NOT NULL,
    fk_user_id     VARCHAR(255) NOT NULL,
    fk_hospital_id VARCHAR(255) NOT NULL,
    CONSTRAINT pk_hospital_admins PRIMARY KEY (id)
);

CREATE TABLE hospitals
(
    id                           VARCHAR(255) NOT NULL,
    created_at                   TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at                   TIMESTAMP WITHOUT TIME ZONE,
    hospital_name                VARCHAR(255) NOT NULL,
    address                      VARCHAR(255) NOT NULL,
    city                         VARCHAR(255) NOT NULL,
    phone                        VARCHAR(255) NOT NULL,
    email                        VARCHAR(255) NOT NULL,
    is_active                    BOOLEAN      NOT NULL,
    hospital_registration_number VARCHAR(255),
    CONSTRAINT pk_hospitals PRIMARY KEY (id)
);

CREATE TABLE patients
(
    id            VARCHAR(255) NOT NULL,
    created_at    TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    full_name     VARCHAR(255) NOT NULL,
    date_of_birth date         NOT NULL,
    phone         VARCHAR(255) NOT NULL,
    blood_group   VARCHAR(255) NOT NULL,
    gender        VARCHAR(255) NOT NULL,
    fk_user_id    VARCHAR(255) NOT NULL,
    CONSTRAINT pk_patients PRIMARY KEY (id)
);

CREATE TABLE users
(
    id            VARCHAR(255) NOT NULL,
    created_at    TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    email         VARCHAR(255) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role          VARCHAR(255) NOT NULL,
    is_active     BOOLEAN      NOT NULL,
    CONSTRAINT pk_users PRIMARY KEY (id)
);

ALTER TABLE doctors
    ADD CONSTRAINT uc_doctors_fk_user UNIQUE (fk_user_id);

ALTER TABLE hospital_admins
    ADD CONSTRAINT uc_hospital_admins_fk_hospital UNIQUE (fk_hospital_id);

ALTER TABLE hospital_admins
    ADD CONSTRAINT uc_hospital_admins_fk_user UNIQUE (fk_user_id);

ALTER TABLE patients
    ADD CONSTRAINT uc_patients_fk_user UNIQUE (fk_user_id);

ALTER TABLE users
    ADD CONSTRAINT uc_users_email UNIQUE (email);

ALTER TABLE hospital_admins
    ADD CONSTRAINT uk_hospital_admin_user_id UNIQUE (fk_user_id, fk_hospital_id);

CREATE INDEX idx_doctors_approved ON doctors (is_approved);

CREATE INDEX idx_user_email ON users (email);

ALTER TABLE doctors
    ADD CONSTRAINT FK_DOCTORS_ON_FK_HOSPITAL FOREIGN KEY (fk_hospital_id) REFERENCES hospitals (id);

CREATE INDEX idx_doctors_hospital_id ON doctors (fk_hospital_id);

ALTER TABLE doctors
    ADD CONSTRAINT FK_DOCTORS_ON_FK_USER FOREIGN KEY (fk_user_id) REFERENCES users (id);

CREATE INDEX idx_doctors_user_id ON doctors (fk_user_id);

ALTER TABLE hospital_admins
    ADD CONSTRAINT FK_HOSPITAL_ADMINS_ON_FK_HOSPITAL FOREIGN KEY (fk_hospital_id) REFERENCES hospitals (id);

ALTER TABLE hospital_admins
    ADD CONSTRAINT FK_HOSPITAL_ADMINS_ON_FK_USER FOREIGN KEY (fk_user_id) REFERENCES users (id);

CREATE INDEX idx_hospital_admin_user_id ON hospital_admins (fk_user_id);

ALTER TABLE patients
    ADD CONSTRAINT FK_PATIENTS_ON_FK_USER FOREIGN KEY (fk_user_id) REFERENCES users (id);

CREATE INDEX idx_patient_user_id ON patients (fk_user_id);