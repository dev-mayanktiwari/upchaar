CREATE TABLE patient_allergies
(
    id            VARCHAR(255) NOT NULL,
    created_at    TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    allergen_name VARCHAR(255) NOT NULL,
    severity      VARCHAR(255),
    notes         VARCHAR(255),
    fk_patient_id VARCHAR(255) NOT NULL,
    CONSTRAINT pk_patient_allergies PRIMARY KEY (id)
);

CREATE TABLE patient_chronic_conditions
(
    id             VARCHAR(255) NOT NULL,
    created_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    condition_name VARCHAR(255) NOT NULL,
    source         VARCHAR(255) NOT NULL,
    severity       VARCHAR(255) NOT NULL,
    fk_patient_id  VARCHAR(255) NOT NULL,
    CONSTRAINT pk_patient_chronic_conditions PRIMARY KEY (id)
);

CREATE TABLE patient_life_styles
(
    id              VARCHAR(255) NOT NULL,
    created_at      TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at      TIMESTAMP WITHOUT TIME ZONE,
    alcohol_status  VARCHAR(255) NOT NULL,
    smoking_status  VARCHAR(255) NOT NULL,
    activity_status VARCHAR(255),
    fk_patient_id   VARCHAR(255) NOT NULL,
    CONSTRAINT pk_patient_life_styles PRIMARY KEY (id)
);

CREATE TABLE patient_medications
(
    id            VARCHAR(255) NOT NULL,
    created_at    TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    medicine_name VARCHAR(255) NOT NULL,
    dosage        VARCHAR(255),
    frequency     VARCHAR(255),
    is_active     BOOLEAN      NOT NULL,
    source        VARCHAR(255) NOT NULL,
    fk_patient_id VARCHAR(255) NOT NULL,
    CONSTRAINT pk_patient_medications PRIMARY KEY (id)
);

CREATE TABLE patient_surgeries
(
    id             VARCHAR(255) NOT NULL,
    created_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    procedure_name VARCHAR(255) NOT NULL,
    year           INTEGER      NOT NULL,
    source         VARCHAR(255) NOT NULL,
    notes          VARCHAR(255),
    fk_patient_id  VARCHAR(255) NOT NULL,
    CONSTRAINT pk_patient_surgeries PRIMARY KEY (id)
);

ALTER TABLE patients
    ADD city VARCHAR(255);

ALTER TABLE patients
    ADD state VARCHAR(255);

ALTER TABLE patients
    ALTER COLUMN city SET NOT NULL;

ALTER TABLE users
    ADD profile_complete BOOLEAN;

ALTER TABLE patients
    ALTER COLUMN state SET NOT NULL;

ALTER TABLE patient_life_styles
    ADD CONSTRAINT uc_patient_life_styles_fk_patient UNIQUE (fk_patient_id);

CREATE INDEX idx_patient_medications_active ON patient_medications (is_active);

ALTER TABLE patient_allergies
    ADD CONSTRAINT FK_PATIENT_ALLERGIES_ON_FK_PATIENT FOREIGN KEY (fk_patient_id) REFERENCES patients (id);

CREATE INDEX idx_patient_allergies_patient_id ON patient_allergies (fk_patient_id);

ALTER TABLE patient_chronic_conditions
    ADD CONSTRAINT FK_PATIENT_CHRONIC_CONDITIONS_ON_FK_PATIENT FOREIGN KEY (fk_patient_id) REFERENCES patients (id);

ALTER TABLE patient_life_styles
    ADD CONSTRAINT FK_PATIENT_LIFE_STYLES_ON_FK_PATIENT FOREIGN KEY (fk_patient_id) REFERENCES patients (id);

ALTER TABLE patient_medications
    ADD CONSTRAINT FK_PATIENT_MEDICATIONS_ON_FK_PATIENT FOREIGN KEY (fk_patient_id) REFERENCES patients (id);

CREATE INDEX idx_patient_medications_patient_id ON patient_medications (fk_patient_id);

ALTER TABLE patient_surgeries
    ADD CONSTRAINT FK_PATIENT_SURGERIES_ON_FK_PATIENT FOREIGN KEY (fk_patient_id) REFERENCES patients (id);

ALTER TABLE doctors
DROP
COLUMN udpated_at;

ALTER TABLE hospital_admins
DROP
COLUMN udpated_at;

ALTER TABLE hospitals
DROP
COLUMN udpated_at;

ALTER TABLE patients
DROP
COLUMN udpated_at;

ALTER TABLE users
DROP
COLUMN udpated_at;

CREATE INDEX idx_doctor_user_id ON doctors (fk_user_id);
